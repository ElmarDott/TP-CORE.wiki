/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.utils;

import java.lang.reflect.Constructor;
import java.time.ZoneId;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.ZonedDateTime;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class ValidatorTest {static class __CLR4_4_14bz4bzldd9g17j{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5940,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ValidatorTest.class);

    @Test
    void privateConstructor() throws Exception {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5615);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a3s1eq4bz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.privateConstructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5615,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a3s1eq4bz() throws Exception{try{__CLR4_4_14bz4bzldd9g17j.R.inc(5615);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5616);Constructor<Validator> clazz
                = Validator.class.getDeclaredConstructor();
        __CLR4_4_14bz4bzldd9g17j.R.inc(5617);clazz.setAccessible(true);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5618);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5619);Validator call = clazz.newInstance();
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isBooleanRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5620);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1b75qj44c4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isBooleanRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5620,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1b75qj44c4(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5620);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5621);assertTrue(Validator.validate("true", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5622);assertTrue(Validator.validate("false", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5623);assertTrue(Validator.validate("TRUE", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5624);assertTrue(Validator.validate("FALSE", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5625);assertTrue(Validator.validate("TrUe", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5626);assertTrue(Validator.validate("fAlSe", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5627);assertTrue(Validator.validate("0", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5628);assertTrue(Validator.validate("1", Validator.BOOLEAN));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotBooleanRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5629);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1oik6vl4cd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotBooleanRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5629,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1oik6vl4cd(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5629);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5630);assertFalse(Validator.validate("-1", Validator.BOOLEAN));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5631);assertFalse(Validator.validate("5", Validator.BOOLEAN));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDigitRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5632);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1g8l4ff4cg();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDigitRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5632,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1g8l4ff4cg(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5632);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5633);assertTrue(Validator.validate("0000", Validator.DIGIT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5634);assertTrue(Validator.validate("1", Validator.DIGIT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5635);assertTrue(Validator.validate("1234567890", Validator.DIGIT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5636);assertTrue(Validator.validate("1 2 345 6  789 0", Validator.DIGIT));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotDigitRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5637);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ovetka4cl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotDigitRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5637,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ovetka4cl(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5637);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5638);assertFalse(Validator.validate("ABC.01", Validator.DIGIT));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isCharacterRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5639);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xqnqgf4cn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isCharacterRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5639,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xqnqgf4cn(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5639);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5640);assertTrue(Validator.validate("abcdefghijklmnopqrstuvwxyz", Validator.ASCII_CHARACTER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5641);assertTrue(Validator.validate("ABCDEFGHIJKLMNOPQRSTUVWXYZ", Validator.ASCII_CHARACTER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5642);assertTrue(Validator.validate("abc XYZ", Validator.ASCII_CHARACTER));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotCharacterRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5643);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ly392m4cr();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotCharacterRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5643,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ly392m4cr(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5643);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5644);assertFalse(Validator.validate("\u00e4\u00f6\u00fc \u00c4\u00d6\u00dc \u00df", Validator.ASCII_CHARACTER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5645);assertFalse(Validator.validate("abc 123 XYZ", Validator.ASCII_CHARACTER));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isTextRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5646);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ftuq8n4cu();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isTextRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5646,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ftuq8n4cu(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5646);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5647);assertTrue(Validator.validate("A fool with a tool is still a fool.", Validator.TEXT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5648);assertTrue(Validator.validate("Remember, remember the 1 st. of November!", Validator.TEXT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5649);assertTrue(Validator.validate("EN/00001.III-D", Validator.TEXT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5650);assertTrue(Validator.validate("Math: 1 + ~1 : 12 * 4/3 = -10%", Validator.TEXT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5651);assertTrue(Validator.validate("Brackets: <>(){}[]", Validator.TEXT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5652);assertTrue(Validator.validate("Symbols 01: ?!.,;_", Validator.TEXT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5653);assertTrue(Validator.validate("Symbols 02: \u00ac&\u00a7$@\u20ac#", Validator.TEXT));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotTextRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5654);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kousc84d2();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotTextRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5654,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kousc84d2(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5654);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5655);assertFalse(Validator.validate("\u00e4\u00f6\u00fc\u00c4\u00d6\u00dc\u00df", Validator.TEXT));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isRegexLetters() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5656);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18n1c4p4d4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isRegexLetters",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5656,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18n1c4p4d4(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5656);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5657);assertTrue(Validator.validate("abcdefXYZ", Validator.LETTERS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5658);assertTrue(Validator.validate("a", Validator.LETTERS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5659);assertTrue(Validator.validate("A", Validator.LETTERS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5660);assertTrue(Validator.validate("ABCxyz", Validator.LETTERS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotRegexLetters() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5661);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1lyfsh64d9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotRegexLetters",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5661,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1lyfsh64d9(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5661);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5662);assertFalse(Validator.validate("\u00e4\u00f6\u00fc\u00c4\u00d6\u00dc\u00df", Validator.LETTERS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5663);assertFalse(Validator.validate("12345678890", Validator.LETTERS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5664);assertFalse(Validator.validate("!\u00a7$%", Validator.LETTERS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isFloatingPointRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5665);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1r8jt664dd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isFloatingPointRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5665,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1r8jt664dd(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5665);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5666);assertTrue(Validator.validate("0000", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5667);assertTrue(Validator.validate("1", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5668);assertTrue(Validator.validate("1234567890", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5669);assertTrue(Validator.validate("1 2 345 6  789 0", Validator.FLOATING_POINT));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5670);assertTrue(Validator.validate("0.0", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5671);assertTrue(Validator.validate("-0.0", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5672);assertTrue(Validator.validate("0.123456789", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5673);assertTrue(Validator.validate("-0.123456789", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5674);assertTrue(Validator.validate("0123456789.0987654321", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5675);assertTrue(Validator.validate("-0123456789.0987654321", Validator.FLOATING_POINT));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotFloatingPointRegex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5676);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1190f714do();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotFloatingPointRegex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5676,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1190f714do(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5676);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5677);assertFalse(Validator.validate("0.", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5678);assertFalse(Validator.validate("-0.", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5679);assertFalse(Validator.validate(".0", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5680);assertFalse(Validator.validate("-.0", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5681);assertFalse(Validator.validate(".", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5682);assertFalse(Validator.validate("-.", Validator.FLOATING_POINT));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5683);assertFalse(Validator.validate("ABC.01", Validator.FLOATING_POINT));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isTime24Regex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5684);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qc1qyd4dw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isTime24Regex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5684,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qc1qyd4dw(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5684);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5685);assertTrue(Validator.validate("00:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5686);assertTrue(Validator.validate("00:01", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5687);assertTrue(Validator.validate("00:09", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5688);assertTrue(Validator.validate("00:10", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5689);assertTrue(Validator.validate("01:11", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5690);assertTrue(Validator.validate("01:19", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5691);assertTrue(Validator.validate("02:20", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5692);assertTrue(Validator.validate("02:21", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5693);assertTrue(Validator.validate("02:29", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5694);assertTrue(Validator.validate("03:30", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5695);assertTrue(Validator.validate("03:31", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5696);assertTrue(Validator.validate("03:39", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5697);assertTrue(Validator.validate("04:40", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5698);assertTrue(Validator.validate("04:41", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5699);assertTrue(Validator.validate("04:49", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5700);assertTrue(Validator.validate("05:50", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5701);assertTrue(Validator.validate("05:51", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5702);assertTrue(Validator.validate("05:59", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5703);assertTrue(Validator.validate("06:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5704);assertTrue(Validator.validate("07:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5705);assertTrue(Validator.validate("08:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5706);assertTrue(Validator.validate("09:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5707);assertTrue(Validator.validate("10:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5708);assertTrue(Validator.validate("11:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5709);assertTrue(Validator.validate("12:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5710);assertTrue(Validator.validate("13:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5711);assertTrue(Validator.validate("14:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5712);assertTrue(Validator.validate("15:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5713);assertTrue(Validator.validate("16:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5714);assertTrue(Validator.validate("17:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5715);assertTrue(Validator.validate("18:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5716);assertTrue(Validator.validate("19:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5717);assertTrue(Validator.validate("20:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5718);assertTrue(Validator.validate("21:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5719);assertTrue(Validator.validate("22:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5720);assertTrue(Validator.validate("23:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5721);assertTrue(Validator.validate("23:59", Validator.TIME_24H));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotTime24Regex() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5722);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19v668m4ey();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotTime24Regex",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5722,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19v668m4ey(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5722);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5723);assertFalse(Validator.validate("24:00", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5724);assertFalse(Validator.validate("24:01", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5725);assertFalse(Validator.validate("25:00", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5726);assertFalse(Validator.validate("0:0", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5727);assertFalse(Validator.validate("1:20", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5728);assertFalse(Validator.validate("01:2", Validator.TIME_24H));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5729);assertFalse(Validator.validate("10:60", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5730);assertFalse(Validator.validate("10:61", Validator.TIME_24H));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5731);assertFalse(Validator.validate("10:69", Validator.TIME_24H));

    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isRGBColor() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5732);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1atlvix4f8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isRGBColor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5732,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1atlvix4f8(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5732);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5733);assertTrue(Validator.validate("#000", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5734);assertTrue(Validator.validate("#fff", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5735);assertTrue(Validator.validate("#f0A", Validator.RGB_COLOR));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5736);assertTrue(Validator.validate("#000000", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5737);assertTrue(Validator.validate("#012345", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5738);assertTrue(Validator.validate("#999999", Validator.RGB_COLOR));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5739);assertTrue(Validator.validate("#aAAAaa", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5740);assertTrue(Validator.validate("#BBbbbb", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5741);assertTrue(Validator.validate("#cCcccC", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5742);assertTrue(Validator.validate("#dDdDdd", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5743);assertTrue(Validator.validate("#eEeeEE", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5744);assertTrue(Validator.validate("#fFFfff", Validator.RGB_COLOR));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5745);assertTrue(Validator.validate("#996789", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5746);assertTrue(Validator.validate("#6789Af", Validator.RGB_COLOR));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotRGBColor() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5747);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1anynbu4fn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotRGBColor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5747,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1anynbu4fn(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5747);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5748);assertFalse(Validator.validate("#0", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5749);assertFalse(Validator.validate("#11af990", Validator.RGB_COLOR));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5750);assertFalse(Validator.validate("#9999", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5751);assertFalse(Validator.validate("#09090", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5752);assertFalse(Validator.validate("#a", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5753);assertFalse(Validator.validate("#ffff", Validator.RGB_COLOR));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5754);assertFalse(Validator.validate("#AFaFA", Validator.RGB_COLOR));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5755);assertFalse(Validator.validate("#ggg", Validator.RGB_COLOR));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isValidIP4() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5756);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16xnyam4fw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isValidIP4",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5756,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16xnyam4fw(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5756);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5757);assertTrue(Validator.validate("127.0.0.1", Validator.IP4_ADDRESS));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5758);assertTrue(Validator.validate("0.0.0.0", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5759);assertTrue(Validator.validate("1.0.0.0", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5760);assertTrue(Validator.validate("0.1.0.0", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5761);assertTrue(Validator.validate("0.0.1.0", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5762);assertTrue(Validator.validate("0.0.0.1", Validator.IP4_ADDRESS));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5763);assertTrue(Validator.validate("20.20.20.20", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5764);assertTrue(Validator.validate("99.100.200.10", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5765);assertTrue(Validator.validate("140.145.240.245", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5766);assertTrue(Validator.validate("255.255.255.255", Validator.IP4_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isValidIP4_WithPort() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5767);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1lq1f9q4g7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isValidIP4_WithPort",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5767,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1lq1f9q4g7(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5767);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5768);assertTrue(Validator.validate("127.0.0.1:80", Validator.IP4_ADDRESS));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5769);assertTrue(Validator.validate("127.0.0.1:0", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5770);assertTrue(Validator.validate("127.0.0.1:1", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5771);assertTrue(Validator.validate("127.0.0.1:10", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5772);assertTrue(Validator.validate("127.0.0.1:100", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5773);assertTrue(Validator.validate("127.0.0.1:1000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5774);assertTrue(Validator.validate("127.0.0.1:9999", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5775);assertTrue(Validator.validate("127.0.0.1:10000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5776);assertTrue(Validator.validate("127.0.0.1:19999", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5777);assertTrue(Validator.validate("127.0.0.1:29999", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5778);assertTrue(Validator.validate("127.0.0.1:39999", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5779);assertTrue(Validator.validate("127.0.0.1:49999", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5780);assertTrue(Validator.validate("127.0.0.1:59999", Validator.IP4_ADDRESS));
        //-----------------------------------------------------------------------
        __CLR4_4_14bz4bzldd9g17j.R.inc(5781);assertTrue(Validator.validate("127.0.0.1:60000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5782);assertTrue(Validator.validate("127.0.0.1:61000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5783);assertTrue(Validator.validate("127.0.0.1:62000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5784);assertTrue(Validator.validate("127.0.0.1:63000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5785);assertTrue(Validator.validate("127.0.0.1:64000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5786);assertTrue(Validator.validate("127.0.0.1:64999", Validator.IP4_ADDRESS));
        //-----------------------------------------------------------------------
        __CLR4_4_14bz4bzldd9g17j.R.inc(5787);assertTrue(Validator.validate("127.0.0.1:65000", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5788);assertTrue(Validator.validate("127.0.0.1:65499", Validator.IP4_ADDRESS));
        //-----------------------------------------------------------------------
        __CLR4_4_14bz4bzldd9g17j.R.inc(5789);assertTrue(Validator.validate("127.0.0.1:65500", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5790);assertTrue(Validator.validate("127.0.0.1:65529", Validator.IP4_ADDRESS));
        //-----------------------------------------------------------------------
        __CLR4_4_14bz4bzldd9g17j.R.inc(5791);assertTrue(Validator.validate("127.0.0.1:65530", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5792);assertTrue(Validator.validate("127.0.0.1:65535", Validator.IP4_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isIP4_WithInvalidPort() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5793);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1yo7fh94gx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isIP4_WithInvalidPort",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5793,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1yo7fh94gx(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5793);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5794);assertFalse(Validator.validate("127.0.0.1:65536", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5795);assertFalse(Validator.validate("127.0.0.1:555555", Validator.IP4_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIP4_Format() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5796);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1sjhsv14h0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIP4_Format",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5796,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1sjhsv14h0(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5796);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5797);assertFalse(Validator.validate("255.255.255", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5798);assertFalse(Validator.validate("255.255", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5799);assertFalse(Validator.validate("255", Validator.IP4_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIP4_LedingZeros() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5800);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1aia6v04h4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIP4_LedingZeros",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5800,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1aia6v04h4(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5800);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5801);assertFalse(Validator.validate("1.1.1.01", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5802);assertFalse(Validator.validate("1.1.1.001", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5803);assertFalse(Validator.validate("1.1.01.1", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5804);assertFalse(Validator.validate("1.1.001.1", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5805);assertFalse(Validator.validate("1.01.1.1", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5806);assertFalse(Validator.validate("1.001.1.1", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5807);assertFalse(Validator.validate("01.1.1.1", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5808);assertFalse(Validator.validate("001.1.1.1", Validator.IP4_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIP4_Ending() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5809);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1pcictv4hd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIP4_Ending",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5809,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1pcictv4hd(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5809);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5810);assertFalse(Validator.validate("256.255.255.255", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5811);assertFalse(Validator.validate("255.256.255.255", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5812);assertFalse(Validator.validate("255.255.256.255", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5813);assertFalse(Validator.validate("255.255.255.256", Validator.IP4_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5814);assertFalse(Validator.validate("355.255.255.255", Validator.IP4_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isVersionNumber() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5815);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1pcw6si4hj();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isVersionNumber",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5815,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1pcw6si4hj(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5815);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5816);assertTrue(Validator.validate("1", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5817);assertTrue(Validator.validate("9", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5818);assertTrue(Validator.validate("1.0", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5819);assertTrue(Validator.validate("1.0.0", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5820);assertTrue(Validator.validate("1.10", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5821);assertTrue(Validator.validate("1.0.10", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5822);assertTrue(Validator.validate("10.100.1000", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5823);assertTrue(Validator.validate("123.1234.12345", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5824);assertTrue(Validator.validate("1234", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5825);assertTrue(Validator.validate("12.1-SNAPSHOT", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5826);assertTrue(Validator.validate("1.109.1234567890", Validator.SEMANTIC_VERSION_NUMBER));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5827);assertTrue(Validator.validate("1-xYz", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5828);assertTrue(Validator.validate("1.2-SNAPSHOT", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5829);assertTrue(Validator.validate("1.2.3-xyzXYZxyzX", Validator.SEMANTIC_VERSION_NUMBER));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotVersionNumber_StartWithZero() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5830);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1z9yquo4hy();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotVersionNumber_StartWithZero",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5830,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1z9yquo4hy(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5830);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5831);assertFalse(Validator.validate("0", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5832);assertFalse(Validator.validate("01.02", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5833);assertFalse(Validator.validate("1.0.03", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5834);assertFalse(Validator.validate("0.0.0-LABEL", Validator.SEMANTIC_VERSION_NUMBER));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isNotVersionNumber_Format() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5835);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1j8i01n4i3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isNotVersionNumber_Format",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5835,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1j8i01n4i3(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5835);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5836);assertFalse(Validator.validate("1.0.0.0", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5837);assertFalse(Validator.validate("A", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5838);assertFalse(Validator.validate(".1", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5839);assertFalse(Validator.validate("1.", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5840);assertFalse(Validator.validate("1.0.", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5841);assertFalse(Validator.validate("1.0.0.", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5842);assertFalse(Validator.validate("1.0.0-", Validator.SEMANTIC_VERSION_NUMBER));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5843);assertFalse(Validator.validate("1.0.0-abcabcabcab", Validator.SEMANTIC_VERSION_NUMBER));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isValidEMail() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5844);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_164j8c14ic();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isValidEMail",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5844,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_164j8c14ic(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5844);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5845);assertTrue(Validator.validate("john@sample.eu", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5846);assertTrue(Validator.validate("john.doe@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5847);assertTrue(Validator.validate("john_doe@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5848);assertTrue(Validator.validate("john-doe@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5849);assertTrue(Validator.validate("john_doe@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5850);assertTrue(Validator.validate("_john-doe@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5851);assertTrue(Validator.validate("123@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5852);assertTrue(Validator.validate("_1@sample.org", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5853);assertTrue(Validator.validate("a@sample.org", Validator.E_MAIL_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidEMail() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5854);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rag0ga4im();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidEMail",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5854,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rag0ga4im(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5854);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5855);assertFalse(Validator.validate("john@sample", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5856);assertFalse(Validator.validate("john@", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5857);assertFalse(Validator.validate("@sample.o", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5858);assertFalse(Validator.validate("_@sample.o", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5859);assertFalse(Validator.validate("john@sample.o", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5860);assertFalse(Validator.validate("john.sample.o", Validator.E_MAIL_ADDRESS));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5861);assertFalse(Validator.validate("-john.sample.o", Validator.E_MAIL_ADDRESS));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isIntegerInRange() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5862);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hdbix74iu();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isIntegerInRange",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5862,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hdbix74iu(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5862);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5863);assertTrue(Validator.isIntegerInRange(1, 1, 5));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5864);assertTrue(Validator.isIntegerInRange(3, 1, 5));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5865);assertTrue(Validator.isIntegerInRange(5, 1, 5));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isIntegerNotInRange() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5866);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13un3284iy();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isIntegerNotInRange",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5866,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13un3284iy(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5866);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5867);assertFalse(Validator.isIntegerInRange(0, 1, 5));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5868);assertFalse(Validator.isIntegerInRange(6, 1, 5));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateAfter() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5869);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12t5egl4j1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateAfter",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5869,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12t5egl4j1(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5869);
        //now() is after 2015
        __CLR4_4_14bz4bzldd9g17j.R.inc(5870);assertTrue(Validator.isDateAfter(ZonedDateTime.now(),
                ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))));
        //after
        __CLR4_4_14bz4bzldd9g17j.R.inc(5871);assertTrue(Validator.isDateAfter(ZonedDateTime.of(2016, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotAfter() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5872);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11nso3c4j4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotAfter",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5872,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11nso3c4j4(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5872);
        //equal
        __CLR4_4_14bz4bzldd9g17j.R.inc(5873);assertFalse(Validator.isDateAfter(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5874);assertFalse(Validator.isDateAfter(null, null));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5875);assertFalse(Validator.isDateAfter(ZonedDateTime.now(), null));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5876);assertFalse(Validator.isDateAfter(null, ZonedDateTime.now()));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5877);assertFalse(Validator.isDateAfter(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")), ZonedDateTime.now()));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5878);assertFalse(Validator.isDateAfter(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateBefore() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5879);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_114wsua4jb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateBefore",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5879,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_114wsua4jb(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5879);
        //2015 is before now() => TRUE
        __CLR4_4_14bz4bzldd9g17j.R.inc(5880);assertTrue(Validator.isDateBefore(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.now()));
        //before
        __CLR4_4_14bz4bzldd9g17j.R.inc(5881);assertTrue(Validator.isDateBefore(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC"))));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotBefore() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5882);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1yh1wkh4je();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotBefore",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5882,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1yh1wkh4je(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5882);
        //equal
        __CLR4_4_14bz4bzldd9g17j.R.inc(5883);assertFalse(Validator.isDateAfter(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5884);assertFalse(Validator.isDateBefore(null, null));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5885);assertFalse(Validator.isDateBefore(ZonedDateTime.now(), null));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5886);assertFalse(Validator.isDateBefore(null, ZonedDateTime.now()));
        //now() is before 2015 => FALSE
        __CLR4_4_14bz4bzldd9g17j.R.inc(5887);assertFalse(Validator.isDateBefore(ZonedDateTime.now(), ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5888);assertFalse(Validator.isDateBefore(ZonedDateTime.of(2015, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2015, 12, 31, 23, 49, 0, 0, ZoneId.of("UTC"))));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateInRange() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5889);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1h3b54p4jl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateInRange",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5889,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1h3b54p4jl(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5889);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5890);assertTrue(Validator.isDateInRange(
                ZonedDateTime.of(2015, 6, 15, 12, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2014, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))
        ));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotInRange() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5891);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1lcvwxw4jn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotInRange",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5891,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1lcvwxw4jn(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5891);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5892);ZonedDateTime check = ZonedDateTime.now();
        __CLR4_4_14bz4bzldd9g17j.R.inc(5893);assertFalse(Validator.isDateInRange(check, check, check));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotInRange_LowerBoundry() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5894);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1c6dc1f4jq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotInRange_LowerBoundry",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5894,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1c6dc1f4jq(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5894);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5895);assertFalse(Validator.isDateInRange(
                ZonedDateTime.of(2014, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2014, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))
        ));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotInRange_UpperBoundry() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5896);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17fbpd84js();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotInRange_UpperBoundry",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5896,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17fbpd84js(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5896);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5897);assertFalse(Validator.isDateInRange(
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2014, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))
        ));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotInRange_After() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5898);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1mw23a74ju();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotInRange_After",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5898,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1mw23a74ju(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5898);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5899);assertFalse(Validator.isDateInRange(
                ZonedDateTime.of(2017, 1, 1, 12, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2014, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))
        ));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotInRange_Before() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5900);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fmybfs4jw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotInRange_Before",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5900,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fmybfs4jw(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5900);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5901);assertFalse(Validator.isDateInRange(
                ZonedDateTime.of(2013, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2014, 1, 1, 0, 0, 0, 0, ZoneId.of("UTC")),
                ZonedDateTime.of(2016, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))
        ));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isDateNotInRange_NullPointer() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5902);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1m2wd174jy();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isDateNotInRange_NullPointer",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5902,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1m2wd174jy(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5902);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5903);assertFalse(Validator.isDateInRange(null, ZonedDateTime.now(), ZonedDateTime.now()));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5904);assertFalse(Validator.isDateInRange(ZonedDateTime.now(), null, ZonedDateTime.now()));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5905);assertFalse(Validator.isDateInRange(ZonedDateTime.now(), ZonedDateTime.now(), null));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5906);assertFalse(Validator.isDateInRange(ZonedDateTime.now(), null, null));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5907);assertFalse(Validator.isDateInRange(null, ZonedDateTime.now(), null));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5908);assertFalse(Validator.isDateInRange(null, null, ZonedDateTime.now()));

        __CLR4_4_14bz4bzldd9g17j.R.inc(5909);assertFalse(Validator.isDateInRange(null, null, null));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isValidIsbn10() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5910);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ykkeby4k6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isValidIsbn10",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5910,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ykkeby4k6(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5910);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5911);assertTrue(Validator.isIsbn("3836278340"));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5912);assertTrue(Validator.isIsbn("38-3627-834-0"));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5913);assertTrue(Validator.isIsbn("0-9752298-0-X"));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIsbn10() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5914);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16w7edz4ka();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIsbn10",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5914,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16w7edz4ka(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5914);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5915);assertFalse(Validator.isIsbn("3836278344"));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5916);assertFalse(Validator.isIsbn("9836278340"));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isValidIsbn13() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5917);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qpjr9r4kd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isValidIsbn13",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5917,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qpjr9r4kd(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5917);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5918);assertTrue(Validator.isIsbn("9783836278348"));
        __CLR4_4_14bz4bzldd9g17j.R.inc(5919);assertTrue(Validator.isIsbn("978-3-8362-7834-8"));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIsbn13() {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5920);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12ushzg4kg();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIsbn13",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5920,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12ushzg4kg(){try{__CLR4_4_14bz4bzldd9g17j.R.inc(5920);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5921);assertFalse(Validator.isIsbn("9783846278348"));
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIsbn_NotInterger() throws Exception {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5922);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1f11rey4ki();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIsbn_NotInterger",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5922,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1f11rey4ki() throws Exception{try{__CLR4_4_14bz4bzldd9g17j.R.inc(5922);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5923);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5924);Validator.isIsbn("d836278340");
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIsbn_empty() throws Exception {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5925);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rpb9ag4kl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIsbn_empty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5925,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rpb9ag4kl() throws Exception{try{__CLR4_4_14bz4bzldd9g17j.R.inc(5925);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5926);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5927);Validator.isIsbn("");
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIsbn10_toShort() throws Exception {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5928);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17xknfv4ko();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIsbn10_toShort",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5928,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17xknfv4ko() throws Exception{try{__CLR4_4_14bz4bzldd9g17j.R.inc(5928);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5929);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5930);Validator.isIsbn("383627834");
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    void isInvalidIsbn10_tolong() throws Exception {try{__CLR4_4_14bz4bzldd9g17j.R.inc(5931);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5932);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5933);Validator.isIsbn("38362783400");
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    @Test
    void isInvalidIsbn13_toShort() throws Exception {__CLR4_4_14bz4bzldd9g17j.R.globalSliceStart(getClass().getName(),5934);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1dmn8oi4ku();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_14bz4bzldd9g17j.R.rethrow($CLV_t2$);}finally{__CLR4_4_14bz4bzldd9g17j.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.ValidatorTest.isInvalidIsbn13_toShort",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5934,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1dmn8oi4ku() throws Exception{try{__CLR4_4_14bz4bzldd9g17j.R.inc(5934);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5935);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5936);Validator.isIsbn("978383627834");
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}

    void isInvalidIsbn13_tolong() throws Exception {try{__CLR4_4_14bz4bzldd9g17j.R.inc(5937);
        __CLR4_4_14bz4bzldd9g17j.R.inc(5938);assertThrows(Exception.class, () -> {
            __CLR4_4_14bz4bzldd9g17j.R.inc(5939);Validator.isIsbn("97838362783481");
        });
    }finally{__CLR4_4_14bz4bzldd9g17j.R.flushNeeded();}}
}
