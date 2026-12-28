package com.nri.star.kronos.messagehandler.converter.logic;

import java.util.HashMap;

import junit.framework.TestCase;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * MultipleMappingRefValueConverter の単体テスト。
 * 各ケースの実行前に変換クラスを初期化する。
 * 出力式の参照番号は1から始まり、$1 は values[0] に対応する。
 */
public class TestMultipleMappingRefValueConverter extends TestCase {

    private Integer _key = Integer.valueOf(55);
    private String[] _argument;
    private MultipleMappingRefValueConverter _testProcessor;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        _testProcessor = new MultipleMappingRefValueConverter();
    }

    /** Case001　登録キーが null の場合 */
    public void testSetArgumentCase001() {
        // 引数設定
        _argument = new String[] { "A|1" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(null, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=null") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT") >= 0);
            assertTrue(message, message.indexOf("未定義") >= 0);
        }
    }

    /** Case002　引数配列が null の場合 */
    public void testSetArgumentCase002() {
        // 引数設定
        _argument = null;
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT") >= 0);
            assertTrue(message, message.indexOf("未定義") >= 0);
        }
    }

    /** Case003　引数配列が0件の場合 */
    public void testSetArgumentCase003() {
        // 引数設定
        _argument = new String[] {  };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT") >= 0);
            assertTrue(message, message.indexOf("未定義") >= 0);
        }
    }

    /** Case004　1行目のルールが null の場合 */
    public void testSetArgumentCase004() {
        // 引数設定
        _argument = new String[] { null };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("null") >= 0);
        }
    }

    /** Case005　2行目のルールが null の場合 */
    public void testSetArgumentCase005() {
        // 引数設定
        _argument = new String[] { "A|1", null };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[2]") >= 0);
            assertTrue(message, message.indexOf("null") >= 0);
        }
    }

    /** Case006　条件と出力式の区切りがない場合 */
    public void testSetArgumentCase006() {
        // 引数設定
        _argument = new String[] { "A" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("条件と出力式") >= 0);
        }
    }

    /** Case007　空文字の行を指定した場合 */
    public void testSetArgumentCase007() {
        // 引数設定
        _argument = new String[] { "" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("条件と出力式") >= 0);
        }
    }

    /** Case008　条件部が空の場合 */
    public void testSetArgumentCase008() {
        // 引数設定
        _argument = new String[] { "|OK" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("空の条件") >= 0);
        }
    }

    /** Case009　条件が半角空白だけの場合 */
    public void testSetArgumentCase009() {
        // 引数設定
        _argument = new String[] { "   |OK" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("空の条件") >= 0);
        }
    }

    /** Case010　先頭の条件が空の場合 */
    public void testSetArgumentCase010() {
        // 引数設定
        _argument = new String[] { ",A|OK" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("空の条件") >= 0);
        }
    }

    /** Case011　途中の条件が空の場合 */
    public void testSetArgumentCase011() {
        // 引数設定
        _argument = new String[] { "A,,B|OK" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("空の条件") >= 0);
        }
    }

    /** Case012　末尾の条件が空の場合 */
    public void testSetArgumentCase012() {
        // 引数設定
        _argument = new String[] { "A,|OK" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("空の条件") >= 0);
        }
    }

    /** Case013　2行目の条件数が1行目より多い場合 */
    public void testSetArgumentCase013() {
        // 引数設定
        _argument = new String[] { "A|OK", "B,C|NG" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[2]") >= 0);
            assertTrue(message, message.indexOf("条件の項目数") >= 0);
        }
    }

    /** Case014　2行目の条件数が1行目より少ない場合 */
    public void testSetArgumentCase014() {
        // 引数設定
        _argument = new String[] { "A,B|OK", "*|NG" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[2]") >= 0);
            assertTrue(message, message.indexOf("条件の項目数") >= 0);
        }
    }

    /** Case015　参照番号に0を指定した場合 */
    public void testSetArgumentCase015() {
        // 引数設定
        _argument = new String[] { "A|$0" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("参照番号は") >= 0);
        }
    }

    /** Case016　有効な参照の後に $00 がある場合 */
    public void testSetArgumentCase016() {
        // 引数設定
        _argument = new String[] { "A|$1-$00" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("参照番号は") >= 0);
        }
    }

    /** Case017　参照番号が int の上限を1超える場合 */
    public void testSetArgumentCase017() {
        // 引数設定
        _argument = new String[] { "A|$2147483648" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("参照番号が大きすぎます") >= 0);
        }
    }

    /** Case018　3行目に過大な参照番号がある場合 */
    public void testSetArgumentCase018() {
        // 引数設定
        _argument = new String[] { "A|1", "B|2", "C|$9999999999999" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[3]") >= 0);
            assertTrue(message, message.indexOf("参照番号が大きすぎます") >= 0);
        }
    }

    /** Case019　未登録のキーで変換する場合 */
    public void testDoConvertCase019() {
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case020　変換時のキーが null の場合 */
    public void testDoConvertCase020() {
        // 引数設定
        _argument = new String[] { "A|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(null, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case021　入力配列自体が null の場合 */
    public void testDoConvertCase021() {
        // 引数設定
        _argument = new String[] { "*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = null;
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case022　入力配列が0件の場合 */
    public void testDoConvertCase022() {
        // 引数設定
        _argument = new String[] { "*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] {  };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case023　条件が2項目で入力が1項目の場合 */
    public void testDoConvertCase023() {
        // 引数設定
        _argument = new String[] { "A,*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case024　条件と入力が同数で第2項目が null の場合 */
    public void testDoConvertCase024() {
        // 引数設定
        _argument = new String[] { "A,*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "OK";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case025　条件数を超える入力を参照しない場合 */
    public void testDoConvertCase025() {
        // 引数設定
        _argument = new String[] { "A|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "B", "C" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "OK";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case026　登録済みの条件に一致しない場合 */
    public void testDoConvertCase026() {
        // 引数設定
        _argument = new String[] { "A|OK", "B|NEXT" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "C" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case027　単一条件が一致する場合 */
    public void testDoConvertCase027() {
        // 引数設定
        _argument = new String[] { "2072|1" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "1";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case028　複数条件のすべてが一致する場合 */
    public void testDoConvertCase028() {
        // 引数設定
        _argument = new String[] { "2072,N|NEW" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072", "N" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "NEW";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case029　第2条件だけが不一致の場合 */
    public void testDoConvertCase029() {
        // 引数設定
        _argument = new String[] { "2072,N|NEW" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072", "C" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case030　第1条件だけが不一致の場合 */
    public void testDoConvertCase030() {
        // 引数設定
        _argument = new String[] { "2072,N|NEW" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "1544", "N" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case031　後続行で初めて一致する場合 */
    public void testDoConvertCase031() {
        // 引数設定
        _argument = new String[] { "A,X|1", "A,Y|2", "*,*|3" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "Y" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "2";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case032　同じ条件を複数行に定義した場合 */
    public void testDoConvertCase032() {
        // 引数設定
        _argument = new String[] { "A|FIRST", "A|SECOND" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "FIRST";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case033　全件一致の行が個別条件より先の場合 */
    public void testDoConvertCase033() {
        // 引数設定
        _argument = new String[] { "*|ALL", "A|A_ONLY" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "ALL";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case034　全件一致の行が個別条件より後の場合 */
    public void testDoConvertCase034() {
        // 引数設定
        _argument = new String[] { "A|A_ONLY", "*|ALL" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "A_ONLY";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case035　第1条件に * を指定した場合 */
    public void testDoConvertCase035() {
        // 引数設定
        _argument = new String[] { "*,N|NEW" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "1544", "N" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "NEW";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case036　通常条件に null を渡した場合 */
    public void testDoConvertCase036() {
        // 引数設定
        _argument = new String[] { "A|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case037　ワイルドカードに null を渡した場合 */
    public void testDoConvertCase037() {
        // 引数設定
        _argument = new String[] { "*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "OK";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case038　ワイルドカードに空文字を渡した場合 */
    public void testDoConvertCase038() {
        // 引数設定
        _argument = new String[] { "*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "OK";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case039　条件の大文字と小文字が異なる場合 */
    public void testDoConvertCase039() {
        // 引数設定
        _argument = new String[] { "Ab|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "ab" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case040　条件の末尾に半角空白がある場合 */
    public void testDoConvertCase040() {
        // 引数設定
        _argument = new String[] { "A |OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case041　条件の一部だけに * がある場合 */
    public void testDoConvertCase041() {
        // 引数設定
        _argument = new String[] { "A*|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "ABC" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case042　条件文字列が NULL の場合 */
    public void testDoConvertCase042() {
        // 引数設定
        _argument = new String[] { "NULL|YES", "*|OTHER" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "NULL" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "YES";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case043　出力式が NULL の場合 */
    public void testDoConvertCase043() {
        // 引数設定
        _argument = new String[] { "A|NULL", "*|NEXT" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case044　出力式が EMPTY の場合 */
    public void testDoConvertCase044() {
        // 引数設定
        _argument = new String[] { "A|EMPTY", "*|NEXT" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case045　区切りの後に出力式がない場合 */
    public void testDoConvertCase045() {
        // 引数設定
        _argument = new String[] { "A|" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case046　出力式が小文字の null の場合 */
    public void testDoConvertCase046() {
        // 引数設定
        _argument = new String[] { "A|null" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "null";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case047　出力式が小文字の empty の場合 */
    public void testDoConvertCase047() {
        // 引数設定
        _argument = new String[] { "A|empty" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "empty";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case048　出力式が空白だけの場合 */
    public void testDoConvertCase048() {
        // 引数設定
        _argument = new String[] { "A|  " };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "  ";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case049　出力式に2個目の縦棒がある場合 */
    public void testDoConvertCase049() {
        // 引数設定
        _argument = new String[] { "A|X|Y" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "X|Y";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case050　出力式に数字を伴わない $ がある場合 */
    public void testDoConvertCase050() {
        // 引数設定
        _argument = new String[] { "A|$X/$-1/$" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "$X/$-1/$";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case051　展開後の文字列が NULL になる場合 */
    public void testDoConvertCase051() {
        // 引数設定
        _argument = new String[] { "A|NU$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "LL" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "NULL";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case052　先頭項目を $1 で参照する場合 */
    public void testDoConvertCase052() {
        // 引数設定
        _argument = new String[] { "*|$1" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "007" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "007";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case053　第2項目の値が null の場合 */
    public void testDoConvertCase053() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case054　第2項目自体がない場合 */
    public void testDoConvertCase054() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case055　第2項目が空文字の場合 */
    public void testDoConvertCase055() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case056　第2項目と第3項目を連結する場合 */
    public void testDoConvertCase056() {
        // 引数設定
        _argument = new String[] { "6|$2-$3", "*|EMPTY" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "012-345";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case057　連結する先頭の参照値が null の場合 */
    public void testDoConvertCase057() {
        // 引数設定
        _argument = new String[] { "6|$2-$3" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", null, "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "-345";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case058　連結する末尾の参照値が null の場合 */
    public void testDoConvertCase058() {
        // 引数設定
        _argument = new String[] { "6|$2-$3" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", "012", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "012-";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case059　両方の参照値が null で区切りがある場合 */
    public void testDoConvertCase059() {
        // 引数設定
        _argument = new String[] { "6|$2-$3" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", null, null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "-";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case060　両方の参照値が null で区切りがない場合 */
    public void testDoConvertCase060() {
        // 引数設定
        _argument = new String[] { "6|$2$3" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", null, null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case061　連結途中で参照先が不足する場合 */
    public void testDoConvertCase061() {
        // 引数設定
        _argument = new String[] { "6|ID-$2-$3", "*|NEXT" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", "012" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case062　同一の項目を繰り返し参照する場合 */
    public void testDoConvertCase062() {
        // 引数設定
        _argument = new String[] { "A|$2/$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "JP" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "JP/JP";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case063　逆順かつ区切りなしで参照する場合 */
    public void testDoConvertCase063() {
        // 引数設定
        _argument = new String[] { "A|$3$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "01", "AB" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "AB01";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case064　参照の前後に日本語の固定文字がある場合 */
    public void testDoConvertCase064() {
        // 引数設定
        _argument = new String[] { "A|銘柄「$2」" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "東京" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "銘柄「東京」";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case065　参照値に別の参照式が含まれる場合 */
    public void testDoConvertCase065() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "$3", "ABC" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "$3";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case066　参照値が文字列 EMPTY の場合 */
    public void testDoConvertCase066() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "EMPTY" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "EMPTY";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case067　参照番号に先頭ゼロがある場合 */
    public void testDoConvertCase067() {
        // 引数設定
        _argument = new String[] { "A|$02" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "B" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "B";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case068　2桁の参照番号を指定した場合 */
    public void testDoConvertCase068() {
        // 引数設定
        _argument = new String[] { "A|$10-$1" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "J-A";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case069　参照番号が int の上限に等しい場合 */
    public void testDoConvertCase069() {
        // 引数設定
        _argument = new String[] { "A|$2147483647" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case070　一致しないルールの参照先が不足する場合 */
    public void testDoConvertCase070() {
        // 引数設定
        _argument = new String[] { "B|$3", "A|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "OK";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case071　固定部分に縦棒とカンマがある場合 */
    public void testDoConvertCase071() {
        // 引数設定
        _argument = new String[] { "*|$1|$2,$3" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "A", "B", "C" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "A|B,C";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case072　同じキーのルールを差し替える場合 */
    public void testSetArgumentCase072() {
        // 引数設定
        _argument = new String[] { "A|OLD" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData1 = new String[] { "A" };
        // テスト実行結果
        String actual1 = _testProcessor.doConvert(_key, testData1);
        // 想定結果
        String expected1 = "OLD";
        // 結果検証
        assertEquals(expected1, actual1);
        // 引数設定
        _argument = new String[] { "B|NEW" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData2 = new String[] { "A" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(_key, testData2);
        // 想定結果
        String expected2 = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected2, actual2);
        // 投入データ
        String[] testData3 = new String[] { "B" };
        // テスト実行結果
        String actual3 = _testProcessor.doConvert(_key, testData3);
        // 想定結果
        String expected3 = "NEW";
        // 結果検証
        assertEquals(expected3, actual3);
    }

    /** Case073　異なるキーでルールを共有しないこと */
    public void testSetArgumentCase073() {
        // 引数設定
        _argument = new String[] { "*|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 引数設定
        _argument = new String[] { "*|1" };
        _testProcessor.setArgument(Integer.valueOf(18), _argument, null);
        // 投入データ
        String[] testData1 = new String[] { "X", "ABC" };
        // テスト実行結果
        String actual1 = _testProcessor.doConvert(_key, testData1);
        // 想定結果
        String expected1 = "ABC";
        // 結果検証
        assertEquals(expected1, actual1);
        // 投入データ
        String[] testData2 = new String[] { "X", "ABC" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(Integer.valueOf(18), testData2);
        // 想定結果
        String expected2 = "1";
        // 結果検証
        assertEquals(expected2, actual2);
        // 投入データ
        String[] testData3 = new String[] { "X", "XYZ" };
        // テスト実行結果
        String actual3 = _testProcessor.doConvert(_key, testData3);
        // 想定結果
        String expected3 = "XYZ";
        // 結果検証
        assertEquals(expected3, actual3);
    }

    /** Case074　再設定の2行目に不備がある場合 */
    public void testSetArgumentCase074() {
        // 引数設定
        _argument = new String[] { "A|OLD" };
        _testProcessor.setArgument(_key, _argument, null);
        // 引数設定
        _argument = new String[] { "A|NEW", "B|$0" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[2]") >= 0);
            assertTrue(message, message.indexOf("参照番号は") >= 0);
        }
        // 投入データ
        String[] testData1 = new String[] { "A" };
        // テスト実行結果
        String actual1 = _testProcessor.doConvert(_key, testData1);
        // 想定結果
        String expected1 = "OLD";
        // 結果検証
        assertEquals(expected1, actual1);
        // 投入データ
        String[] testData2 = new String[] { "B" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(_key, testData2);
        // 想定結果
        String expected2 = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected2, actual2);
    }

    /** Case075　初回登録の途中で失敗する場合 */
    public void testSetArgumentCase075() {
        // 引数設定
        _argument = new String[] { "A|OK", "B" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(_key, _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=55") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[2]") >= 0);
            assertTrue(message, message.indexOf("条件と出力式") >= 0);
        }
        // 投入データ
        String[] testData = new String[] { "A" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 結果検証
        assertNull(actual);
    }

    /** Case076　別キーの登録失敗後に変換する場合 */
    public void testSetArgumentCase076() {
        // 引数設定
        _argument = new String[] { "A|OK" };
        _testProcessor.setArgument(_key, _argument, null);
        // 引数設定
        _argument = new String[] { "|BAD" };
        // 例外の種類とメッセージを確認する
        try {
            _testProcessor.setArgument(Integer.valueOf(18), _argument, null);
            fail("IllegalArgumentException が発生しませんでした。");
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            assertNotNull(message);
            assertTrue(message, message.indexOf("fixtag=18") >= 0);
            assertTrue(message, message.indexOf("ARGUMENT[1]") >= 0);
            assertTrue(message, message.indexOf("空の条件") >= 0);
        }
        // 投入データ
        String[] testData1 = new String[] { "A" };
        // テスト実行結果
        String actual1 = _testProcessor.doConvert(_key, testData1);
        // 想定結果
        String expected1 = "OK";
        // 結果検証
        assertEquals(expected1, actual1);
        // 投入データ
        String[] testData2 = new String[] { "A" };
        // テスト実行結果
        String actual2 = _testProcessor.doConvert(Integer.valueOf(18), testData2);
        // 結果検証
        assertNull(actual2);
    }

    /** Case077　登録後に元の引数配列を変更した場合 */
    public void testSetArgumentCase077() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        _testProcessor.setArgument(_key, _argument, null);
        // 登録後に呼び出し元の配列だけを変更する
        _argument[0] = "A|REPLACED";
        // 投入データ
        String[] testData = new String[] { "A", "REF" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "REF";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case078　map に値を設定して登録した場合 */
    public void testSetArgumentCase078() {
        // 引数設定
        _argument = new String[] { "A|$2" };
        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("sample", "KEEP");
        _testProcessor.setArgument(_key, _argument, map);
        assertEquals(1, map.size());
        assertEquals("KEEP", map.get("sample"));
        // 投入データ
        String[] testData = new String[] { "A", "ABC" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "ABC";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case079　Tag55で2072の銘柄コードを参照する場合 */
    public void testDoConvertCase079() {
        // 引数設定
        _argument = new String[] { "2072|$2", "*|EMPTY" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072", "AAPL" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = "AAPL";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case080　Tag55で1544を指定した場合 */
    public void testDoConvertCase080() {
        // 引数設定
        _argument = new String[] { "2072|$2", "*|EMPTY" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "1544", "AAPL" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case081　Tag18で2072の新規注文を処理する場合 */
    public void testDoConvertCase081() {
        // 引数設定
        _argument = new String[] { "2072,N|1", "1544,N|$3", "*,*|EMPTY" };
        _testProcessor.setArgument(Integer.valueOf(18), _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072", "N", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(Integer.valueOf(18), testData);
        // 想定結果
        String expected = "1";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case082　Tag18で1544の新規注文を処理する場合 */
    public void testDoConvertCase082() {
        // 引数設定
        _argument = new String[] { "2072,N|1", "1544,N|$3", "*,*|EMPTY" };
        _testProcessor.setArgument(Integer.valueOf(18), _argument, null);
        // 投入データ
        String[] testData = new String[] { "1544", "N", "2" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(Integer.valueOf(18), testData);
        // 想定結果
        String expected = "2";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case083　Tag18で取消注文を処理する場合 */
    public void testDoConvertCase083() {
        // 引数設定
        _argument = new String[] { "2072,N|1", "1544,N|$3", "*,*|EMPTY" };
        _testProcessor.setArgument(Integer.valueOf(18), _argument, null);
        // 投入データ
        String[] testData = new String[] { "1544", "C", "2" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(Integer.valueOf(18), testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case084　Tag75で注文有効日を参照する場合 */
    public void testDoConvertCase084() {
        // 引数設定
        _argument = new String[] { "2072|$2", "*|EMPTY" };
        _testProcessor.setArgument(Integer.valueOf(75), _argument, null);
        // 投入データ
        String[] testData = new String[] { "2072", "20261228" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(Integer.valueOf(75), testData);
        // 想定結果
        String expected = "20261228";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** Case085　Tag75で対象外のユーザを指定した場合 */
    public void testDoConvertCase085() {
        // 引数設定
        _argument = new String[] { "2072|$2", "*|EMPTY" };
        _testProcessor.setArgument(Integer.valueOf(75), _argument, null);
        // 投入データ
        String[] testData = new String[] { "9999", "20261228" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(Integer.valueOf(75), testData);
        // 想定結果
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }
}
