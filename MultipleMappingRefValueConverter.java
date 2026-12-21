package com.nri.star.kronos.messagehandler.converter.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * 複数項目の一致条件により、固定値、参照値またはその連結結果を返す。
 * ARGUMENT の書式は「条件1,条件2,...|出力式」。定義順に最初の一致を採用する。
 * 条件は先頭の COLUMN_NAME から順に判定し、出力式の $n は第 n 項目を参照する。
 * 例: 「6|$2-$3」は第 1 項目が 6 の場合、第 2、3 項目をハイフンで連結する。
 * 「*|EMPTY」はそれまでに一致しなかった場合に空文字列を返す。
 */
public class MultipleMappingRefValueConverter implements IMessageConverter {

    private static final Pattern REFERENCE = Pattern.compile("\\$([0-9]+)");

    // 同一インスタンスを複数のタグで共有する。登録後のルールは変更しない。
    private final ConcurrentMap<Integer, Rule[]> rulesByTag =
            new ConcurrentHashMap<Integer, Rule[]>();

    /**
     * タグごとに全 ARGUMENT を解析する。map は本クラスでは使用しない。
     *
     * @throws IllegalArgumentException 設定の書式が不正な場合
     */
    @Override
    public void setArgument(Integer key, String[] argument, HashMap<String, Object> map) {
        if (key == null || argument == null || argument.length == 0) {
            throw new IllegalArgumentException("fixtag=" + key + ": ARGUMENT が未定義です。");
        }

        Rule[] rules = new Rule[argument.length];
        for (int i = 0; i < argument.length; i++) {
            String row = argument[i];
            if (row == null) {
                throw invalid(key, i, "ARGUMENT が null です。");
            }
            String[] parts = row.split(ConverterDefine.RE_VERTICAL_BAR, 2);
            if (parts.length != 2) {
                throw invalid(key, i, "条件と出力式を | で区切ってください。");
            }
            String[] conditions = parts[0].split(",", -1);
            for (String condition : conditions) {
                if (condition.trim().isEmpty()) {
                    throw invalid(key, i, "空の条件は指定できません。");
                }
            }
            if (i > 0 && conditions.length != rules[0].conditions.length) {
                throw invalid(key, i, "条件の項目数が一致しません。");
            }
            rules[i] = new Rule(conditions, parts[1], key, i);
        }
        // 全行の解析に成功した場合だけタグ単位で差し替える。
        rulesByTag.put(key, rules);
    }

    /**
     * 一致する条件がない場合は空文字列を返す。
     * 未登録のキー、入力配列の不足、出力式 NULL の場合は null を返す。
     */
    @Override
    public String doConvert(Integer key, String[] values) {
        Rule[] rules = key == null ? null : rulesByTag.get(key);
        // 配列の不足と、項目が存在して値が null である場合を区別する。
        if (rules == null || values == null || values.length < rules[0].conditions.length) {
            return null;
        }
        for (Rule rule : rules) {
            if (rule.matches(values)) {
                return rule.expand(values);
            }
        }
        // QA 回答により、該当する条件がない場合は空文字列を返す。
        return ConverterDefine.EMPTY;
    }

    private static IllegalArgumentException invalid(Integer key, int row, String reason) {
        return new IllegalArgumentException(
                "fixtag=" + key + ", ARGUMENT[" + (row + 1) + "]: " + reason);
    }

    private static final class Rule {
        private final String[] conditions;
        // 例: $2-$3 は定数部分 ["", "-", ""] と参照先 [1, 2] に分解する。
        private final List<String> literals = new ArrayList<String>();
        private final List<Integer> references = new ArrayList<Integer>();

        private Rule(String[] conditions, String expression, Integer key, int row) {
            this.conditions = conditions;
            Matcher matcher = REFERENCE.matcher(expression);
            int start = 0;
            while (matcher.find()) {
                int number;
                try {
                    number = Integer.parseInt(matcher.group(1));
                } catch (NumberFormatException e) {
                    throw invalid(key, row, "参照番号が大きすぎます。");
                }
                if (number < 1) {
                    throw invalid(key, row, "参照番号は 1 以上で指定してください。");
                }
                literals.add(expression.substring(start, matcher.start()));
                references.add(number - 1);
                start = matcher.end();
            }
            literals.add(expression.substring(start));
        }

        private boolean matches(String[] values) {
            for (int i = 0; i < conditions.length; i++) {
                String condition = conditions[i];
                // ワイルドカードのみ null にも一致する。
                if (!"*".equals(condition) && !condition.equals(values[i])) {
                    return false;
                }
            }
            return true;
        }

        private String expand(String[] values) {
            if (references.isEmpty()) {
                String literal = literals.get(0);
                if ("NULL".equals(literal)) {
                    return null;
                }
                return literal.isEmpty() || "EMPTY".equals(literal) ? ConverterDefine.EMPTY : literal;
            }
            StringBuilder result = new StringBuilder(literals.get(0));
            for (int i = 0; i < references.size(); i++) {
                int index = references.get(i);
                if (index >= values.length) {
                    return null;
                }
                // 参照値は再解釈せず、そのまま連結する。null は空文字列として扱う。
                if (values[index] != null) {
                    result.append(values[index]);
                }
                result.append(literals.get(i + 1));
            }
            return result.length() == 0 ? ConverterDefine.EMPTY : result.toString();
        }
    }
}
