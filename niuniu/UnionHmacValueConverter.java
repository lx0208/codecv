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
import java.util.HashMap;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.apache.log4j.Logger;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * 値を区切り符号で結合し、HMAC-SHA256でハッシュした値を返す。<br>
 * <br>
 * 引数(XMLの&lt;ARGUMENT&gt;)は次の2件または3件。<br>
 * 1つめ：結合時の区切り符号（空文字可）<br>
 * 2つめ：シークレットキー<br>
 * 3つめ（任意）：処理対象ユーザコード。未指定時は従来どおり全項目を結合する。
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

    /** 区切り符号のマップ */
    private final HashMap<Integer, String> _delimiters = new HashMap<Integer, String>();
    /** シークレットキーのマップ */
    private final HashMap<Integer, byte[]> _secretKeys = new HashMap<Integer, byte[]>();
    /** 処理対象ユーザコードのマップ（第3引数を指定したタグのみ） */
    private final HashMap<Integer, String> _targetUsers = new HashMap<Integer, String>();

    /**
     * 設定元データを区切り符号で結合し、HMAC-SHA256でハッシュした値（16進小文字）を返す。<br>
     * <br>
     * 対象ユーザ指定時は第3項目を完全一致で判定し、第1・第2項目のみを結合する。<br>
     * 対象外は空文字、対象ユーザ指定時の配列欠落または項目数不正はnullを返す。<br>
     * 計算対象の各項目がnullの場合は空文字として連結する。全項目がnullの場合は空文字を返す。<br>
     * 対象ユーザ未指定時は従来どおり、配列自体がnullの場合にNullPointerExceptionが発生する。<br>
     * ハッシュの計算に失敗した場合、nullを返す。<br>
     * @see com.nri.star.kronos.messagehandler.converter.logic.IMessageConverter
     * @param key 引数を取得するためのキー
     * @param values 変換元データ
     * @return HMAC値、対象外または全項目がnullの場合は空文字、変換できない場合はnull
     */
    @Override
    public String doConvert(Integer key, String[] values) {
        // 再設定中に異なる世代の設定値を混在させない。
        String delimiter;
        byte[] secretKey;
        String targetUser;
        synchronized (this) {
            delimiter = _delimiters.get(key);
            secretKey = _secretKeys.get(key);
            targetUser = _targetUsers.get(key);
        }

        int count;
        if (targetUser != null) {
            // 第3項目が存在しない場合と、値がnullの場合を区別する。
            if (values == null || values.length != 3) {
                return null;
            }
            if (!targetUser.equals(values[2])) {
                return ConverterDefine.EMPTY;
            }
            count = 2; // 判定用のユーザコードは結合しない。
        } else {
            // 既存の2引数設定では入力項目数によらず全項目を結合する。
            count = values.length;
        }

        // 計算対象の項目が全部nullかどうか判定する
        boolean isAllNull = true;
        for (int i = 0; i < count; i++) {
            if (values[i] != null) {
                isAllNull = false;
                break;
            }
        }
        if (isAllNull) {
            return ConverterDefine.EMPTY;
        }

        if (delimiter == null || secretKey == null) {
            _logger.error("UnionHmacValueConverter is not configured. Tag[" + key + "]");
            return null;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            // 値が存在しない場合は空文字を設定する
            if (values[i] != null) {
                sb.append(values[i]);
            }
            if (i != count - 1) {
                sb.append(delimiter);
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
     * 区切り符号、シークレットキー、任意の処理対象ユーザコードを設定する。<br>
     * 検証に失敗した場合は登録済みの設定を維持する。
     * @see com.nri.star.kronos.messagehandler.converter.logic.IMessageConverter
     * @param key 引数を格納するためのキー
     * @param argument 引数(0:区切り符号、1:シークレットキー、2:処理対象ユーザコード（任意）)
     * @param map Objectマップ
     * @throws IllegalArgumentException 引数の件数、シークレットキーまたは対象ユーザコードが不正な場合
     */
    @Override
    public void setArgument(Integer key, String[] argument, HashMap<String, Object> map) {
        if (argument == null || argument.length < 2) {
            throw new IllegalArgumentException("UnionHmacValueConverter needs 2 arguments (delimiter, secret key). Tag[" + key + "]");
        }
        if (argument[1] == null || argument[1].length() == 0) {
            throw new IllegalArgumentException("secret key is empty. Tag[" + key + "]");
        }
        if (argument.length > 3) {
            throw new IllegalArgumentException("Too many arguments. Tag[" + key + "]");
        }
        String targetUser = null;
        if (argument.length == 3) {
            targetUser = argument[2];
            // 空値、前後の空白、ワイルドカードおよびマッピング形式は設定誤りとして扱う。
            if (targetUser == null || targetUser.length() == 0
                    || !targetUser.equals(targetUser.trim())
                    || targetUser.indexOf('|') >= 0 || "*".equals(targetUser)) {
                throw new IllegalArgumentException("Invalid target user. Tag[" + key + "]");
            }
        }

        // 全引数の検証後に更新する。2引数で再設定した場合は以前の条件を解除する。
        byte[] secretKey = argument[1].getBytes(CHARSET);
        synchronized (this) {
            _delimiters.put(key, argument[0]);
            _secretKeys.put(key, secretKey);
            if (targetUser == null) {
                _targetUsers.remove(key);
            } else {
                _targetUsers.put(key, targetUser);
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
