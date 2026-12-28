/**
 * Copyright ( C ) 2026 by Nomura Research Institute, Ltd. All rights reserved.
 *
 * Project     : Kronos Messagehandler
 * File Name   : UnionHmacValueConverter.java
 * Design      : H.Wakamatsu 2026/11/20
 * Coding      : H.Wakamatsu 2026/11/20
 * Modified    :
 */
package com.nri.star.kronos.messagehandler.converter.logic;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.apache.log4j.Logger;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * 値を区切り符号で結合し、HMAC-SHA256でハッシュした値を返す。<br>
 * <br>
 * ARGUMENT の先頭2件は区切り符号（空文字可）とシークレットキー。<br>
 * 2件のみの場合は従来どおり全項目を計算対象とする。<br>
 * 3件目以降がある場合は「条件値|HMAC」を列挙し、末尾に「*|EMPTY」を指定する。<br>
 * この場合、入力の第3項目を条件とし、第1・第2項目のみを計算対象とする。
 */
public class UnionHmacValueConverter implements IMessageConverter {
    /** ロガー */
    private static final Logger _logger = Logger.getLogger(UnionHmacValueConverter.class);
    /** ハッシュアルゴリズム */
    private static final String ALGORITHM = "HmacSHA256";
    /** 文字コード */
    private static final Charset CHARSET = Charset.forName("UTF-8");
    /** 16進文字 */
    private static final char[] HEX = "0123456789abcdef".toCharArray();

    /** 設定更新時に区切り符号・鍵・ルールが混在しないよう、タグ単位で登録する。 */
    private static final class Settings {
        final String delimiter;
        final byte[] secretKey;
        final MultipleMappingRefValueConverter selector;

        Settings(String delimiter, String secretKey, MultipleMappingRefValueConverter selector) {
            this.delimiter = delimiter;
            this.secretKey = secretKey.getBytes(CHARSET);
            this.selector = selector;
        }
    }

    private final Map<Integer, Settings> _settings =
            Collections.synchronizedMap(new HashMap<Integer, Settings>());

    /**
     * 設定元データを区切り符号で結合し、HMAC-SHA256でハッシュした値（16進小文字）を返す。<br>
     * <br>
     * 設定元データの値がnullになる場合、空の文字列をセット。<br>
     * 設定元データが全部nullになる場合、空の文字列を返す。<br>
     * ハッシュの計算に失敗した場合、nullを返す。<br>
     * @see com.nri.star.kronos.messagehandler.converter.logic.IMessageConverter
     * @param key 引数を取得するためのキー
     * @param values 変換元データ
     * @return 変換元データを結合しハッシュした値
     */
    @Override
    public String doConvert(Integer key, String[] values) {
        Settings settings = _settings.get(key);
        if (settings != null && settings.selector != null) {
            // 判定用の項目が欠落した場合に無条件で計算しない。
            if (values == null || values.length != 3) {
                return null;
            }
            String action = settings.selector.doConvert(key, new String[] { values[2] });
            if (ConverterDefine.EMPTY.equals(action)) {
                return ConverterDefine.EMPTY;
            }
            if (!"HMAC".equals(action)) {
                return null;
            }
            // 配列を変更せず、計算対象の2項目のみを既存処理に渡す。
            values = Arrays.copyOf(values, 2);
        }

        // 設定元データが全部nullかどうか判定する
        boolean isAllNull = true;
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                isAllNull = false;
            }
        }
        if (isAllNull) {
            return ConverterDefine.EMPTY;
        }

        String delimitor = settings == null ? null : settings.delimiter;
        byte[] secretKey = settings == null ? null : settings.secretKey;
        if (delimitor == null || secretKey == null) {
            _logger.error("UnionHmacValueConverter is not configured. Tag[" + key + "]");
            return null;
        }

        StringBuilder sb = new StringBuilder();
        int count = values.length;
        for (int i = 0; i < count; i++) {
            // 値が存在しない場合は空文字を設定する
            if (values[i] != null) {
                sb.append(values[i]);
            }
            if (i != count - 1) {
                sb.append(delimitor);
            }
        }

        try {
            return hmac(sb.toString(), secretKey);
        } catch (GeneralSecurityException e) {
            // 値は出力しない(ログに口座番号を残さない)
            _logger.error("HMAC calculation failed. Tag[" + key + "]", e);
            return null;
        }
    }

    /**
     * 区切り符号、シークレットキー、および任意の判定ルールを設定する。<br>
     * 引数が不足している場合や、シークレットキーが空の場合は、起動時に気付けるよう例外を投げる。
     * @see com.nri.star.kronos.messagehandler.converter.logic.IMessageConverter
     * @param key 引数を格納するためのキー
     * @param argument 引数(0:区切り符号、1:シークレットキー、2以降:判定ルール)
     * @param map Objectマップ
     * @throws IllegalArgumentException 引数不足、キーが空、または判定ルールが不正な場合
     */
    @Override
    public void setArgument(Integer key, String[] argument, HashMap<String, Object> map) {
        if (argument == null || argument.length < 2) {
            throw new IllegalArgumentException("UnionHmacValueConverter needs 2 arguments (delimiter, secret key). Tag[" + key + "]");
        }
        if (argument[1] == null || argument[1].length() == 0) {
            throw new IllegalArgumentException("secret key is empty. Tag[" + key + "]");
        }
        MultipleMappingRefValueConverter selector = null;
        if (argument.length > 2) {
            String[] rules = Arrays.copyOfRange(argument, 2, argument.length);
            validateRules(key, rules);
            selector = new MultipleMappingRefValueConverter();
            selector.setArgument(key, rules, map);
        }
        _settings.put(key, new Settings(argument[0], argument[1], selector));
    }

    /** 対象を明示するルールと末尾の既定ルールのみを許可する。 */
    private static void validateRules(Integer key, String[] rules) {
        if (!"*|EMPTY".equals(rules[rules.length - 1])) {
            throw new IllegalArgumentException("最後の判定ルールは *|EMPTY を指定してください。Tag[" + key + "]");
        }
        Set<String> conditions = new HashSet<String>();
        for (int i = 0; i < rules.length - 1; i++) {
            String row = rules[i];
            int pos = row == null ? -1 : row.indexOf('|');
            String condition = pos > 0 ? row.substring(0, pos) : "";
            if (pos <= 0 || !"HMAC".equals(row.substring(pos + 1))
                    || !condition.equals(condition.trim()) || condition.indexOf(',') >= 0
                    || "*".equals(condition) || !conditions.add(condition)) {
                throw new IllegalArgumentException("判定ルールが不正または重複しています。Tag["
                        + key + "] ARGUMENT[" + (i + 3) + "]");
            }
        }
    }

    /**
     * HMAC-SHA256を計算し、16進小文字の文字列で返す。
     * @param target ハッシュ対象
     * @param secretKey シークレットキー
     * @return ハッシュ値(64桁の16進小文字)
     * @throws GeneralSecurityException アルゴリズムが無い、またはキーが不正な場合
     */
    private static String hmac(String target, byte[] secretKey) throws GeneralSecurityException {
        Mac mac = Mac.getInstance(ALGORITHM);
        mac.init(new SecretKeySpec(secretKey, ALGORITHM));
        byte[] bytes = mac.doFinal(target.getBytes(CHARSET));

        char[] chars = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            chars[i * 2] = HEX[(bytes[i] >> 4) & 0x0F];
            chars[i * 2 + 1] = HEX[bytes[i] & 0x0F];
        }
        return new String(chars);
    }
}
