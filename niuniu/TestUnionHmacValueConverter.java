package com.nri.star.kronos.messagehandler.converter.logic;

import junit.framework.TestCase;

/**
 * ARGUMENT 2件の既存処理と、第3引数に対象ユーザコードを指定した場合の単体テスト。
 * テスト用の鍵のみ使用する。各メソッドは独立して実行可能。
 */
public class TestUnionHmacValueConverter extends TestCase {

    private Integer _key = Integer.valueOf(6207);
    private String[] _argument;
    private UnionHmacValueConverter _testProcessor;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        _testProcessor = new UnionHmacValueConverter();
    }

    /** CASE 001 引数配列がNULLの場合 */
    public void testSetArgumentCase001() {
        // 投入引数
        _argument = null;
        // テスト実行・例外検証
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
            assertEquals("UnionHmacValueConverter needs 2 arguments (delimiter, secret key). Tag[6207]", e.getMessage());
        }
    }

    /** CASE 002 引数が0件の場合 */
    public void testSetArgumentCase002() {
        // 投入引数
        _argument = new String[0];
        // テスト実行・例外検証
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
            assertEquals("UnionHmacValueConverter needs 2 arguments (delimiter, secret key). Tag[6207]", e.getMessage());
        }
    }

    /** CASE 003 引数が1件の場合 */
    public void testSetArgumentCase003() {
        // 投入引数
        _argument = new String[] { "-" };
        // テスト実行・例外検証
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
            assertEquals("UnionHmacValueConverter needs 2 arguments (delimiter, secret key). Tag[6207]", e.getMessage());
        }
    }

    /** CASE 004 シークレットキーがNULLの場合 */
    public void testSetArgumentCase004() {
        // 投入引数
        _argument = new String[] { "-", null };
        // テスト実行・例外検証
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
            assertEquals("secret key is empty. Tag[6207]", e.getMessage());
        }
    }

    /** CASE 005 シークレットキーが空文字の場合 */
    public void testSetArgumentCase005() {
        // 投入引数
        _argument = new String[] { "-", "" };
        // テスト実行・例外検証
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
            assertEquals("secret key is empty. Tag[6207]", e.getMessage());
        }
    }

    /** CASE 006 引数未設定の場合 */
    public void testDoConvertCase006() {
        // 引数未設定
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** CASE 007 区切り符号がNULLの場合 */
    public void testDoConvertCase007() {
        // 引数設定
        _argument = new String[] { null, "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** CASE 008 設定元データがすべてNULLの場合 */
    public void testDoConvertCase008() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 009 変換元データ配列がNULLの場合（既存動作） */
    public void testDoConvertCase009() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = null;
        // 既存動作：例外発生を確認する
        try {
            _testProcessor.doConvert(_key, testData);
            fail("NullPointerException expected");
        } catch (NullPointerException e) {
            // 想定どおりの例外が発生すること。
        }
    }

    /** CASE 010 設定元データがすべてNULL以外の場合 */
    public void testDoConvertCase010() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 011 部店コードがNULLの場合 */
    public void testDoConvertCase011() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "1a8336378dbb48d1466388cb3100c5ea0f483a17cfe086ef24593e2f3bfbebdf";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 012 口座番号がNULLの場合 */
    public void testDoConvertCase012() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "083743f3320721776de3ed25b32e6e7c044311a5b530c0d8ba390c161a8b7ba3";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 013 設定元データの一部が空文字の場合 */
    public void testDoConvertCase013() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "083743f3320721776de3ed25b32e6e7c044311a5b530c0d8ba390c161a8b7ba3";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 014 設定元データがすべて空文字の場合 */
    public void testDoConvertCase014() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "cbb97f33f6a8b0d9f1dc731188bdc46e59bac2b173c8eba8d3acecc25fc4197a";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 015 区切り符号が空文字の場合 */
    public void testDoConvertCase015() {
        // 引数設定
        _argument = new String[] { "", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "cb01394bdf4d72f67a5f097ed33d0cf46023c2d7f50ff97d13c0439f56ce6309";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 016 区切り符号が複数文字の場合 */
    public void testDoConvertCase016() {
        // 引数設定
        _argument = new String[] { "::", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "8968a528e76c7c498086b3ed7b22d6d848b2080a03715ac8394e258c4e19e5ba";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 017 設定元データが0件の場合 */
    public void testDoConvertCase017() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[0];
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 018 設定元データが1件の場合 */
    public void testDoConvertCase018() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "754374a6ed73f12b4f2196ff6aeb98725e8c98ce22d4dcb6ce07ec630a9484eb";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 019 3件目が1544以外のユーザコード（678）の場合 */
    public void testDoConvertCase019() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "678" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 020 第3項目が対象外で、部店コードがNULLの場合 */
    public void testDoConvertCase020() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", null, "678" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 021 ハッシュの計算に成功した場合 */
    public void testDoConvertCase021() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "345", "012" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "54d1e9e4cc98da9f2e6e9b3a3b9b2519e502a0f4b754f2d5c293e3e17fa21a76";
        // 結果検証
        assertEquals(expected, actual);
        assertEquals(64, actual.length());
        assertTrue(actual.matches("[0-9a-f]{64}"));
    }

    /** CASE 022 引数が正常に設定されている場合 */
    public void testSetArgumentCase022() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 023 区切り符号が空文字の場合 */
    public void testSetArgumentCase023() {
        // 引数設定
        _argument = new String[] { "", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "cb01394bdf4d72f67a5f097ed33d0cf46023c2d7f50ff97d13c0439f56ce6309";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 024 ユーザコードが2072の場合 */
    public void testDoConvertCase024() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 025 2072かつ部店コードがNULLの場合 */
    public void testDoConvertCase025() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", null, "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 026 2072かつ口座番号がNULLの場合 */
    public void testDoConvertCase026() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, "345", "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 027 2072かつ計算対象の2項目がともにNULLの場合 */
    public void testDoConvertCase027() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, null, "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 028 2072かつ計算対象の2項目がともに空文字の場合 */
    public void testDoConvertCase028() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "", "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 029 ユーザコードがNULLの場合 */
    public void testDoConvertCase029() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 030 ユーザコードが空文字の場合 */
    public void testDoConvertCase030() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 031 設定元データが1件（1544）の場合 */
    public void testDoConvertCase031() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "1514f00eed7e39b02b293dd794bc9e99f6e39a5d8c75de8540f86e7bfe37566a";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 032 設定元データが1件（2072）の場合 */
    public void testDoConvertCase032() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "e97eef7e78398ae3793a8e620e270c5e49d072f6ddfa775b916bde362226988c";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 033 正常変換後に変換元データ配列がNULLの場合 */
    public void testDoConvertCase033() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData1 = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual1 = _testProcessor.doConvert(_key, testData1);
        // 想定結果
        String expected1 = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected1, actual1);

        // 投入データ
        String[] testData2 = null;
        // 対象ユーザ指定あり。入力配列がないため計算できない。
        assertNull(_testProcessor.doConvert(_key, testData2));
    }

    /** CASE 034 1544かつ計算対象の2項目がともにNULLの場合 */
    public void testDoConvertCase034() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, null, "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 035 口座番号が2072でユーザコードが1544の場合 */
    public void testDoConvertCase035() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072", "345", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "431328a0990fcb68faa31af5536bc8afb0cfad7dd0a2920a582facd74dda7294";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 036 2072・1544以外のユーザコードの場合 */
    public void testDoConvertCase036() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "2073" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 037 引数未設定・末尾の値が1544の場合 */
    public void testDoConvertCase037() {
        // 引数未設定
        // 投入データ
        String[] testData = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** CASE 038 引数未設定・末尾の値が2072の場合 */
    public void testDoConvertCase038() {
        // 引数未設定
        // 投入データ
        String[] testData = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual); // 引数未登録のため、末尾の値による分岐は行わない。
    }

    /** CASE 039 設定元データが2件で先頭がNULLの場合 */
    public void testDoConvertCase039() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "d18bb6d1769ecf0337f850c41ff89dc3c248d4ca270c630be3eca8601276be7b";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 040 設定元データとシークレットキーにマルチバイト文字を含む場合 */
    public void testDoConvertCase040() {
        // 引数設定
        _argument = new String[] { "-", "鍵", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "日本語", "漢字", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "6bfe878ab90662059b41b7e4424805513be37fd07ef6a896a11b7f26c0730948";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 041 部店コードが2072でユーザコードが1544の場合 */
    public void testDoConvertCase041() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "2072", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "a830a5c84ddfa624340c87689b99d90bb5b8ac115a4cd8b642d69e67915f6894";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 042 ユーザコードが1544の場合 */
    public void testDoConvertCase042() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected, actual);
        assertEquals(64, actual.length());
        assertTrue(actual.matches("[0-9a-f]{64}"));
    }

    /** CASE 043 1544かつ部店コードがNULLの場合 */
    public void testDoConvertCase043() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", null, "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "1a8336378dbb48d1466388cb3100c5ea0f483a17cfe086ef24593e2f3bfbebdf";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 044 1544かつ口座番号がNULLの場合 */
    public void testDoConvertCase044() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, "345", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "083743f3320721776de3ed25b32e6e7c044311a5b530c0d8ba390c161a8b7ba3";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 045 1544かつ計算対象の2項目がともに空文字の場合 */
    public void testDoConvertCase045() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "cbb97f33f6a8b0d9f1dc731188bdc46e59bac2b173c8eba8d3acecc25fc4197a";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 046 2072かつ区切り符号が空文字の場合 */
    public void testDoConvertCase046() {
        // 引数設定
        _argument = new String[] { "", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 047 1544かつ区切り符号が空文字の場合 */
    public void testDoConvertCase047() {
        // 引数設定
        _argument = new String[] { "", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "cb01394bdf4d72f67a5f097ed33d0cf46023c2d7f50ff97d13c0439f56ce6309";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 048 同一インスタンスで2072の後に1544を処理する場合 */
    public void testDoConvertCase048() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);

        // 投入データ
        String[] testData2 = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(_key, testData2);
        // 想定結果
        String expected2 = "";
        // 結果検証
        assertEquals(expected2, actual2);

        // 投入データ
        String[] testData3 = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual3 = _testProcessor.doConvert(_key, testData3);
        // 想定結果
        String expected3 = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected3, actual3);

    }

    /** CASE 049 異なるキーに異なる引数を設定する場合 */
    public void testSetArgumentCase049() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);

        // 引数設定
        _argument = new String[] { ":", "key2" };
        _testProcessor.setArgument(Integer.valueOf(6208), _argument, null);

        // 投入データ
        String[] testData3 = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual3 = _testProcessor.doConvert(_key, testData3);
        // 想定結果
        String expected3 = "";
        // 結果検証
        assertEquals(expected3, actual3);

        // 投入データ
        String[] testData4 = new String[] { "012", "2072" };
        // テスト実行結果
        String actual4 = _testProcessor.doConvert(Integer.valueOf(6208), testData4);
        // 想定結果
        String expected4 = "482cd009239b7be87c8a61b386d87bf7391489c4ae6c424ef25856c9747d825d";
        // 結果検証
        assertEquals(expected4, actual4);

        // 投入データ
        String[] testData5 = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual5 = _testProcessor.doConvert(_key, testData5);
        // 想定結果
        String expected5 = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected5, actual5);

    }

    /** CASE 050 1544以外のユーザコードに末尾空白がある場合（2072＋空白） */
    public void testDoConvertCase050() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "2072 " };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 051 同じタグで1544、2072、第3項目なしの順に変換する場合 */
    public void testDoConvertCase051() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);

        // 投入データ
        String[] testData2 = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(_key, testData2);
        // 想定結果
        String expected2 = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected2, actual2);

        // 投入データ
        String[] testData3 = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual3 = _testProcessor.doConvert(_key, testData3);
        // 想定結果
        String expected3 = "";
        // 結果検証
        assertEquals(expected3, actual3);

        // 投入データ
        String[] testData4 = new String[] { "012", "345" };
        // テスト実行結果
        String actual4 = _testProcessor.doConvert(_key, testData4);
        // 結果検証
        assertNull(actual4); // 対象ユーザ指定あり。第3項目の欠落時は計算しない。

    }

    /** CASE 052 2件の設定元データの末尾が2072の場合 */
    public void testDoConvertCase052() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "a830a5c84ddfa624340c87689b99d90bb5b8ac115a4cd8b642d69e67915f6894";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 053 同一キーの区切り符号・シークレットキーを再設定する場合 */
    public void testSetArgumentCase053() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);

        // 投入データ
        String[] testData2 = new String[] { "012", "345" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(_key, testData2);
        // 想定結果
        String expected2 = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected2, actual2);

        // 引数設定
        _argument = new String[] { ":", "key2" };
        _testProcessor.setArgument(_key, _argument, null);

        // 投入データ
        String[] testData4 = new String[] { "012", "345" };
        // テスト実行結果
        String actual4 = _testProcessor.doConvert(_key, testData4);
        // 想定結果
        String expected4 = "8c982715bbb808adf341dc1e9934b62a4c9c113b7e50b163e331c551692ffe40";
        // 結果検証
        assertEquals(expected4, actual4);

    }

    /** CASE 054 不正なシークレットキーによる再設定の場合 */
    public void testSetArgumentCase054() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);

        // 不正な引数による再設定
        _argument = new String[] { ":", "" };
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
            assertEquals("secret key is empty. Tag[6207]", e.getMessage());
        }

        // 投入データ
        String[] testData3 = new String[] { "012", "345", "2072" };
        // テスト実行結果
        String actual3 = _testProcessor.doConvert(_key, testData3);
        // 想定結果
        String expected3 = "";
        // 結果検証
        assertEquals(expected3, actual3);

        // 投入データ
        String[] testData4 = new String[] { "012", "345", "1544" };
        // テスト実行結果
        String actual4 = _testProcessor.doConvert(_key, testData4);
        // 想定結果
        String expected4 = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected4, actual4);

    }

    /** CASE 055 設定元データが4件の場合 */
    public void testDoConvertCase055() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "678", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "e4c45353a19ad9ac06b0bb449c717df3f3df739a1cc8699f6eec2b0229d5a363";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 056 引数未設定かつ設定元データが0件の場合 */
    public void testDoConvertCase056() {
        // 引数未設定
        // 投入データ
        String[] testData = new String[0];
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 057 2件の設定元データの末尾が1544の場合 */
    public void testDoConvertCase057() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "8ae4bc2286389a2542ee358958071f85211801682aa9392806ce8da96bd216d0";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 058 1544かつ部店コードが空文字の場合 */
    public void testDoConvertCase058() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "", "1544" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "1a8336378dbb48d1466388cb3100c5ea0f483a17cfe086ef24593e2f3bfbebdf";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 059 ユーザコード1544の末尾に空白がある場合 */
    public void testDoConvertCase059() {
        // 引数設定
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "1544 " };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** CASE 060 既存の引数2件では第3項目も計算対象となる。 */
    public void testDoConvertCase060() {
        _testProcessor.setArgument(_key, new String[] { "-", "key" }, null);
        String expected = "12df1ed6b40f15d5c789050afd001dfffde2f64c48f66ecdd76b5a600e54073d";
        assertEquals(expected, _testProcessor.doConvert(_key, new String[] { "012", "345", "2072" }));
    }

    /** CASE 061 設定のみで計算対象を変更できる。 */
    public void testDoConvertCase061() {
        _argument = new String[] { "-", "key", "2072" };
        _testProcessor.setArgument(_key, _argument, null);
        assertEquals("", _testProcessor.doConvert(_key, new String[] { "012", "345", "1544" }));
        assertEquals("042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c",
                _testProcessor.doConvert(_key, new String[] { "012", "345", "2072" }));
    }

    /** CASE 062 第4引数で別のユーザを指定した場合は設定誤りとする。 */
    public void testSetArgumentCase062() {
        _argument = new String[] { "-", "key", "1544", "1016" };
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException expected) {
            assertEquals("Too many arguments. Tag[6207]", expected.getMessage());
        }
    }

    /** CASE 063 対象ユーザ指定時は入力が3項目に満たない場合に null を返す。 */
    public void testDoConvertCase063() {
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        assertNull(_testProcessor.doConvert(_key, new String[] { "012", "345" }));
    }

    /** CASE 064 条件付きで4項目が渡された場合は null を返す。 */
    public void testDoConvertCase064() {
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        assertNull(_testProcessor.doConvert(_key, new String[] { "012", "345", "1544", "extra" }));
    }

    /** CASE 065 2引数で再登録した場合、以前の条件を解除する。 */
    public void testSetArgumentCase065() {
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        String[] data = new String[] { "012", "345", "2072" };
        assertEquals("", _testProcessor.doConvert(_key, data));
        _testProcessor.setArgument(_key, new String[] { "-", "key" }, null);
        String actual = _testProcessor.doConvert(_key, data);
        assertEquals(64, actual.length());
        assertEquals("12df1ed6b40f15d5c789050afd001dfffde2f64c48f66ecdd76b5a600e54073d", actual);
    }

    /** CASE 066 不正な再設定を拒否し、元のユーザ・鍵・区切り符号を保持する。 */
    public void testSetArgumentCase066() {
        _argument = new String[] { "-", "key", "1544" };
        _testProcessor.setArgument(_key, _argument, null);
        String[][] invalid = {
            { ":", "key2", null },
            { ":", "key2", "" },
            { ":", "key2", " " },
            { ":", "key2", " 2072" },
            { ":", "key2", "2072 " },
            { ":", "key2", "*" },
            { ":", "key2", "1544|HMAC" },
            { ":", "key2", "1544|HMAC", "*|EMPTY" }
        };
        for (int i = 0; i < invalid.length; i++) {
            try {
                _testProcessor.setArgument(_key, invalid[i], null);
                fail("IllegalArgumentException expected, index=" + i);
            } catch (IllegalArgumentException expected) {
                String message = invalid[i].length > 3
                        ? "Too many arguments. Tag[6207]" : "Invalid target user. Tag[6207]";
                assertEquals(message, expected.getMessage());
                assertEquals("042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c",
                        _testProcessor.doConvert(_key, new String[] { "012", "345", "1544" }));
                assertEquals("", _testProcessor.doConvert(_key, new String[] { "012", "345", "2072" }));
            }
        }
    }

    /** CASE 067 同一タグで対象を変更した場合、以前のユーザには適用しない。 */
    public void testSetArgumentCase067() {
        String[] before = new String[] { "012", "345", "1544" };
        String[] after = new String[] { "012", "345", "2072" };
        String expected = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        _testProcessor.setArgument(_key, new String[] { "-", "key", "1544" }, null);
        assertEquals(expected, _testProcessor.doConvert(_key, before));
        assertEquals("", _testProcessor.doConvert(_key, after));

        _testProcessor.setArgument(_key, new String[] { "-", "key", "2072" }, null);
        assertEquals("", _testProcessor.doConvert(_key, before));
        assertEquals(expected, _testProcessor.doConvert(_key, after));
    }
}
