package com.nri.star.kronos.messagehandler.converter.logic;

import junit.framework.TestCase;

/**
 * MultipleMappingRefValueConverter 単体テスト仕様書（全70件）。
 * メソッド名の末尾は試験項目番号の大・中・小を表す。
 * 中項目1は正常系、中項目2は異常系。
 *
 * 「NULL」は配列内の null、「""」は空文字、「△」は半角空白1文字。
 * 「設定なし」はその位置に配列要素が存在しない状態で確認する。
 * XMLファイルの読み込みは行わず、ARGUMENT を setArgument で登録する。
 */
public class TestMultipleMappingRefValueConverterSpec extends TestCase {

    private static final String SPACE = " ";

    private Integer _key;
    private String[] _argument;
    private MultipleMappingRefValueConverter _testProcessor;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        _testProcessor = new MultipleMappingRefValueConverter();
    }

    /** Tag126 の条件はユーザIDと指定区分の2項目。 */
    private void setTag126() {
        _key = Integer.valueOf(126);
        // 同一タグ内の条件数を統一するため、仕様書の 2072|EMPTY と *|EMPTY に
        // 第2条件のワイルドカードを補う。日付と時刻は第3、第4項目を参照する。
        _argument = new String[] {
            "1544,6|$3-$4", "1544,0|EMPTY", "2072,*|EMPTY", "*,*|EMPTY"
        };
        _testProcessor.setArgument(_key, _argument, null);
    }

    /** Tag55 の指定項目。 */
    private void setTag55() {
        _key = Integer.valueOf(55);
        _argument = new String[] { "2072|$2", "*|EMPTY" };
        _testProcessor.setArgument(_key, _argument, null);
    }

    /** Tag18 の ExecInst。2072 の場合は第2項目を参照しない。 */
    private void setTag18() {
        _key = Integer.valueOf(18);
        _argument = new String[] { "2072|1", "1544|$2", "*|$2" };
        _testProcessor.setArgument(_key, _argument, null);
    }

    /** Tag75 のオンライン処理日付。 */
    private void setTag75() {
        _key = Integer.valueOf(75);
        _argument = new String[] { "2072|$2", "*|EMPTY" };
        _testProcessor.setArgument(_key, _argument, null);
    }

    // ----- 1-1  Tag126  正常系 -----

    /** 1-1-01　1544・区分6、日付と時刻がともに null */
    public void testDoConvertTag126_1_1_01() {
        setTag126();
        String[] testData = new String[] { "1544", "6", null, null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "-";
        assertEquals("1-1-01", expected, actual);
    }

    /** 1-1-02　1544・区分6、日付と時刻がともに空文字 */
    public void testDoConvertTag126_1_1_02() {
        setTag126();
        String[] testData = new String[] { "1544", "6", "", "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "-";
        assertEquals("1-1-02", expected, actual);
    }

    /** 1-1-03　1544・区分6、日付が null、時刻あり */
    public void testDoConvertTag126_1_1_03() {
        setTag126();
        String[] testData = new String[] { "1544", "6", null, "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "-15:00:00";
        assertEquals("1-1-03", expected, actual);
    }

    /** 1-1-04　1544・区分6、日付が空文字、時刻あり */
    public void testDoConvertTag126_1_1_04() {
        setTag126();
        String[] testData = new String[] { "1544", "6", "", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "-15:00:00";
        assertEquals("1-1-04", expected, actual);
    }

    /** 1-1-05　1544・区分6、日付あり、時刻が null */
    public void testDoConvertTag126_1_1_05() {
        setTag126();
        String[] testData = new String[] { "1544", "6", "20261218", null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "20261218-";
        assertEquals("1-1-05", expected, actual);
    }

    /** 1-1-06　1544・区分6、日付あり、時刻が空文字 */
    public void testDoConvertTag126_1_1_06() {
        setTag126();
        String[] testData = new String[] { "1544", "6", "20261218", "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "20261218-";
        assertEquals("1-1-06", expected, actual);
    }

    /** 1-1-07　1544・区分6、日付と時刻がともに半角空白 */
    public void testDoConvertTag126_1_1_07() {
        setTag126();
        String[] testData = new String[] { "1544", "6", SPACE, SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = SPACE + "-" + SPACE;
        assertEquals("1-1-07", expected, actual);
    }

    /** 1-1-08　1544・区分6、日付が半角空白、時刻あり */
    public void testDoConvertTag126_1_1_08() {
        setTag126();
        // 仕様書の期待値を使用。現行の連結処理では日付の半角空白が先頭に残る。
        String[] testData = new String[] { "1544", "6", SPACE, "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "-15:00:00";
        assertEquals("1-1-08", expected, actual);
    }

    /** 1-1-09　1544・区分6、日付あり、時刻が半角空白 */
    public void testDoConvertTag126_1_1_09() {
        setTag126();
        // 仕様書の期待値を使用。現行の連結処理では時刻の半角空白が末尾に残る。
        String[] testData = new String[] { "1544", "6", "20261218", SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "20261218-";
        assertEquals("1-1-09", expected, actual);
    }

    /** 1-1-10　1544、指定区分が0 */
    public void testDoConvertTag126_1_1_10() {
        setTag126();
        String[] testData = new String[] { "1544", "0", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-10", expected, actual);
    }

    /** 1-1-11　1544、指定区分が1 */
    public void testDoConvertTag126_1_1_11() {
        setTag126();
        String[] testData = new String[] { "1544", "1", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-11", expected, actual);
    }

    /** 1-1-12　1544、指定区分が5 */
    public void testDoConvertTag126_1_1_12() {
        setTag126();
        String[] testData = new String[] { "1544", "5", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-12", expected, actual);
    }

    /** 1-1-13　1544、指定区分がnull */
    public void testDoConvertTag126_1_1_13() {
        setTag126();
        String[] testData = new String[] { "1544", null, "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-13", expected, actual);
    }

    /** 1-1-14　1544、指定区分が空文字 */
    public void testDoConvertTag126_1_1_14() {
        setTag126();
        String[] testData = new String[] { "1544", "", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-14", expected, actual);
    }

    /** 1-1-15　1544、指定区分が半角空白 */
    public void testDoConvertTag126_1_1_15() {
        setTag126();
        String[] testData = new String[] { "1544", SPACE, "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-15", expected, actual);
    }

    /** 1-1-16　1544、指定区分が6の末尾に半角空白 */
    public void testDoConvertTag126_1_1_16() {
        setTag126();
        String[] testData = new String[] { "1544", "6" + SPACE, "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-16", expected, actual);
    }

    /** 1-1-17　2072・区分6、日付と時刻がともに null */
    public void testDoConvertTag126_1_1_17() {
        setTag126();
        String[] testData = new String[] { "2072", "6", null, null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-17", expected, actual);
    }

    /** 1-1-18　2072・区分6、日付と時刻がともに空文字 */
    public void testDoConvertTag126_1_1_18() {
        setTag126();
        String[] testData = new String[] { "2072", "6", "", "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-18", expected, actual);
    }

    /** 1-1-19　2072・区分6、日付が null、時刻あり */
    public void testDoConvertTag126_1_1_19() {
        setTag126();
        String[] testData = new String[] { "2072", "6", null, "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-19", expected, actual);
    }

    /** 1-1-20　2072・区分6、日付が空文字、時刻あり */
    public void testDoConvertTag126_1_1_20() {
        setTag126();
        String[] testData = new String[] { "2072", "6", "", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-20", expected, actual);
    }

    /** 1-1-21　2072・区分6、日付あり、時刻が null */
    public void testDoConvertTag126_1_1_21() {
        setTag126();
        String[] testData = new String[] { "2072", "6", "20261218", null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-21", expected, actual);
    }

    /** 1-1-22　2072・区分6、日付あり、時刻が空文字 */
    public void testDoConvertTag126_1_1_22() {
        setTag126();
        String[] testData = new String[] { "2072", "6", "20261218", "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-22", expected, actual);
    }

    /** 1-1-23　2072・区分6、日付と時刻がともに半角空白 */
    public void testDoConvertTag126_1_1_23() {
        setTag126();
        String[] testData = new String[] { "2072", "6", SPACE, SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-23", expected, actual);
    }

    /** 1-1-24　2072・区分6、日付が null、時刻が空文字 */
    public void testDoConvertTag126_1_1_24() {
        setTag126();
        String[] testData = new String[] { "2072", "6", null, "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-24", expected, actual);
    }

    /** 1-1-25　2072・区分6、日付が半角空白、時刻あり */
    public void testDoConvertTag126_1_1_25() {
        setTag126();
        String[] testData = new String[] { "2072", "6", SPACE, "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-25", expected, actual);
    }

    /** 1-1-26　2072・区分6、日付あり、時刻が半角空白 */
    public void testDoConvertTag126_1_1_26() {
        setTag126();
        String[] testData = new String[] { "2072", "6", "20261218", SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-26", expected, actual);
    }

    /** 1-1-27　2072、指定区分が0 */
    public void testDoConvertTag126_1_1_27() {
        setTag126();
        String[] testData = new String[] { "2072", "0", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-27", expected, actual);
    }

    /** 1-1-28　2072、指定区分が1 */
    public void testDoConvertTag126_1_1_28() {
        setTag126();
        String[] testData = new String[] { "2072", "1", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-28", expected, actual);
    }

    /** 1-1-29　2072、指定区分が5 */
    public void testDoConvertTag126_1_1_29() {
        setTag126();
        String[] testData = new String[] { "2072", "5", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-29", expected, actual);
    }

    /** 1-1-30　2072、指定区分がnull */
    public void testDoConvertTag126_1_1_30() {
        setTag126();
        String[] testData = new String[] { "2072", null, "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-30", expected, actual);
    }

    /** 1-1-31　2072、指定区分が空文字 */
    public void testDoConvertTag126_1_1_31() {
        setTag126();
        String[] testData = new String[] { "2072", "", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-31", expected, actual);
    }

    /** 1-1-32　2072、指定区分が半角空白 */
    public void testDoConvertTag126_1_1_32() {
        setTag126();
        String[] testData = new String[] { "2072", SPACE, "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-32", expected, actual);
    }

    /** 1-1-33　2072、指定区分が6の末尾に半角空白 */
    public void testDoConvertTag126_1_1_33() {
        setTag126();
        String[] testData = new String[] { "2072", "6" + SPACE, "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-33", expected, actual);
    }

    /** 1-1-34　ユーザIDがnull、区分6 */
    public void testDoConvertTag126_1_1_34() {
        setTag126();
        String[] testData = new String[] { null, "6", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-34", expected, actual);
    }

    /** 1-1-35　ユーザIDが空文字、区分6 */
    public void testDoConvertTag126_1_1_35() {
        setTag126();
        String[] testData = new String[] { "", "6", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-35", expected, actual);
    }

    /** 1-1-36　ユーザIDが半角空白、区分6 */
    public void testDoConvertTag126_1_1_36() {
        setTag126();
        String[] testData = new String[] { SPACE, "6", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-36", expected, actual);
    }

    /** 1-1-37　1544・区分6、注文有効日と現地注文有効時刻を連結 */
    public void testDoConvertTag126_1_1_37() {
        setTag126();
        String[] testData = new String[] { "1544", "6", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "20261218-15:00:00";
        assertEquals("1-1-37", expected, actual);
    }

    /** 1-1-38　2072・区分6、日付と時刻あり */
    public void testDoConvertTag126_1_1_38() {
        setTag126();
        String[] testData = new String[] { "2072", "6", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-38", expected, actual);
    }

    /** 1-1-39　その他のユーザ（1016）、区分6 */
    public void testDoConvertTag126_1_1_39() {
        setTag126();
        String[] testData = new String[] { "1016", "6", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-39", expected, actual);
    }

    /** 1-1-40　その他のユーザ（1016）、区分0 */
    public void testDoConvertTag126_1_1_40() {
        setTag126();
        String[] testData = new String[] { "1016", "0", "20261218", "15:00:00" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("1-1-40", expected, actual);
    }

    // ----- 1-2  Tag126  異常系 -----

    // 配列の途中だけを欠番にはできないため、最初の未設定項目で配列を打ち切る。
    // XML入力ルール欄は「-」。未登録キーによる null と区別するため、Tag126 を登録して確認する。
    /** 1-2-01　第1項目（ユーザID）が設定なし */
    public void testDoConvertTag126_1_2_01() {
        setTag126();
        // 仕様書の入力順：設定なし / 6 / 20261218 / 15:00:00。未設定位置の直前までを渡す。
        String[] testData = new String[0];
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("1-2-01", actual);
    }

    /** 1-2-02　第2項目（指定区分）が設定なし */
    public void testDoConvertTag126_1_2_02() {
        setTag126();
        // 仕様書の入力順：1544 / 設定なし / 20261218 / 15:00:00。未設定位置の直前までを渡す。
        String[] testData = new String[] { "1544" };
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("1-2-02", actual);
    }

    /** 1-2-03　第3項目（注文有効日）が設定なし */
    public void testDoConvertTag126_1_2_03() {
        setTag126();
        // 仕様書の入力順：1544 / 6 / 設定なし / 15:00:00。未設定位置の直前までを渡す。
        String[] testData = new String[] { "1544", "6" };
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("1-2-03", actual);
    }

    /** 1-2-04　第4項目（現地注文有効時刻）が設定なし */
    public void testDoConvertTag126_1_2_04() {
        setTag126();
        // 仕様書の入力順：1544 / 6 / 20261218 / 設定なし。未設定位置の直前までを渡す。
        String[] testData = new String[] { "1544", "6", "20261218" };
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("1-2-04", actual);
    }

    // ----- 2-1  Tag55  正常系 -----

    /** 2-1-01　2072、指定項目をそのまま返す */
    public void testDoConvertTag55_2_1_01() {
        setTag55();
        String[] testData = new String[] { "2072", "1001,1" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "1001,1";
        assertEquals("2-1-01", expected, actual);
    }

    /** 2-1-02　2072、指定項目が null */
    public void testDoConvertTag55_2_1_02() {
        setTag55();
        String[] testData = new String[] { "2072", null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("2-1-02", expected, actual);
    }

    /** 2-1-03　2072、指定項目が空文字 */
    public void testDoConvertTag55_2_1_03() {
        setTag55();
        String[] testData = new String[] { "2072", "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("2-1-03", expected, actual);
    }

    /** 2-1-04　2072、指定項目が半角空白 */
    public void testDoConvertTag55_2_1_04() {
        setTag55();
        String[] testData = new String[] { "2072", SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = SPACE;
        assertEquals("2-1-04", expected, actual);
    }

    /** 2-1-05　ユーザIDが null */
    public void testDoConvertTag55_2_1_05() {
        setTag55();
        String[] testData = new String[] { null, "1001,1" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("2-1-05", expected, actual);
    }

    /** 2-1-06　1544、指定項目あり */
    public void testDoConvertTag55_2_1_06() {
        setTag55();
        String[] testData = new String[] { "1544", "1001,1" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("2-1-06", expected, actual);
    }

    /** 2-1-07　その他のユーザ（1016）、指定項目あり */
    public void testDoConvertTag55_2_1_07() {
        setTag55();
        String[] testData = new String[] { "1016", "1001,1" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("2-1-07", expected, actual);
    }

    // ----- 2-2  Tag55  異常系 -----

    /** 2-2-01　2072、参照先の指定項目が設定なし */
    public void testDoConvertTag55_2_2_01() {
        setTag55();
        String[] testData = new String[] { "2072" };
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("2-2-01", actual);
    }

    // ----- 3-1  Tag18  正常系 -----

    /** 3-1-01　2072、ExecInst が null でも固定値を返す */
    public void testDoConvertTag18_3_1_01() {
        setTag18();
        String[] testData = new String[] { "2072", null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "1";
        assertEquals("3-1-01", expected, actual);
    }

    /** 3-1-02　2072、ExecInst が設定なしでも固定値を返す */
    public void testDoConvertTag18_3_1_02() {
        setTag18();
        String[] testData = new String[] { "2072" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "1";
        assertEquals("3-1-02", expected, actual);
    }

    /** 3-1-03　1544、ExecInst の値を返す */
    public void testDoConvertTag18_3_1_03() {
        setTag18();
        String[] testData = new String[] { "1544", "2" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "2";
        assertEquals("3-1-03", expected, actual);
    }

    /** 3-1-04　ユーザIDが null、ExecInst あり */
    public void testDoConvertTag18_3_1_04() {
        setTag18();
        String[] testData = new String[] { null, "2" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "2";
        assertEquals("3-1-04", expected, actual);
    }

    /** 3-1-05　ユーザIDが空文字、ExecInst あり */
    public void testDoConvertTag18_3_1_05() {
        setTag18();
        String[] testData = new String[] { "", "2" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "2";
        assertEquals("3-1-05", expected, actual);
    }

    /** 3-1-06　ユーザIDが半角空白、ExecInst あり */
    public void testDoConvertTag18_3_1_06() {
        setTag18();
        String[] testData = new String[] { SPACE, "2" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "2";
        assertEquals("3-1-06", expected, actual);
    }

    /** 3-1-07　ユーザIDと ExecInst がともに null */
    public void testDoConvertTag18_3_1_07() {
        setTag18();
        String[] testData = new String[] { null, null };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("3-1-07", expected, actual);
    }

    /** 3-1-08　ユーザIDが null、ExecInst が空文字 */
    public void testDoConvertTag18_3_1_08() {
        setTag18();
        String[] testData = new String[] { null, "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("3-1-08", expected, actual);
    }

    /** 3-1-09　ユーザIDが null、ExecInst が半角空白 */
    public void testDoConvertTag18_3_1_09() {
        setTag18();
        String[] testData = new String[] { null, SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = SPACE;
        assertEquals("3-1-09", expected, actual);
    }

    /** 3-1-10　その他のユーザ（1016）、ExecInst あり */
    public void testDoConvertTag18_3_1_10() {
        setTag18();
        String[] testData = new String[] { "1016", "2" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "2";
        assertEquals("3-1-10", expected, actual);
    }

    // ----- 3-2  Tag18  異常系 -----

    /** 3-2-01　ユーザIDが0、参照先の ExecInst が設定なし */
    public void testDoConvertTag18_3_2_01() {
        setTag18();
        String[] testData = new String[] { "0" };
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("3-2-01", actual);
    }

    // ----- 4-1  Tag75  正常系 -----

    /** 4-1-01　2072、オンライン処理日付を返す */
    public void testDoConvertTag75_4_1_01() {
        setTag75();
        String[] testData = new String[] { "2072", "20261218" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "20261218";
        assertEquals("4-1-01", expected, actual);
    }

    /** 4-1-02　2072、オンライン処理日付が空文字 */
    public void testDoConvertTag75_4_1_02() {
        setTag75();
        String[] testData = new String[] { "2072", "" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("4-1-02", expected, actual);
    }

    /** 4-1-03　2072、オンライン処理日付が半角空白 */
    public void testDoConvertTag75_4_1_03() {
        setTag75();
        String[] testData = new String[] { "2072", SPACE };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = SPACE;
        assertEquals("4-1-03", expected, actual);
    }

    /** 4-1-04　ユーザIDが null */
    public void testDoConvertTag75_4_1_04() {
        setTag75();
        String[] testData = new String[] { null, "20261218" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("4-1-04", expected, actual);
    }

    /** 4-1-05　1544、オンライン処理日付あり */
    public void testDoConvertTag75_4_1_05() {
        setTag75();
        String[] testData = new String[] { "1544", "20261218" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("4-1-05", expected, actual);
    }

    /** 4-1-06　その他のユーザ（1016）、オンライン処理日付あり */
    public void testDoConvertTag75_4_1_06() {
        setTag75();
        String[] testData = new String[] { "1016", "20261218" };
        String actual = _testProcessor.doConvert(_key, testData);
        String expected = "";
        assertEquals("4-1-06", expected, actual);
    }

    // ----- 4-2  Tag75  異常系 -----

    /** 4-2-01　2072、参照先のオンライン処理日付が設定なし */
    public void testDoConvertTag75_4_2_01() {
        setTag75();
        String[] testData = new String[] { "2072" };
        String actual = _testProcessor.doConvert(_key, testData);
        assertNull("4-2-01", actual);
    }
}
