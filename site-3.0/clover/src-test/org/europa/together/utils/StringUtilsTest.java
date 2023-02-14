/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.utils;

import java.io.File;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.CryptoTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.ByteOrderMark;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.LogLevel;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class StringUtilsTest {static class __CLR4_4_148q48qldd9g16u{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5615,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(StringUtilsTest.class);

    private static final String FILE_PATH
            = Constraints.SYSTEM_APP_DIR + "/src/test/resources/org/europa/together/bom";

    @Autowired
    private CryptoTools cryptoTools;

    @Test
    void privateConstructor() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5498);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a3s1eq48q();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.privateConstructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5498,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a3s1eq48q() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5498);
        __CLR4_4_148q48qldd9g16u.R.inc(5499);Constructor<StringUtils> clazz
                = StringUtils.class.getDeclaredConstructor();
        __CLR4_4_148q48qldd9g16u.R.inc(5500);clazz.setAccessible(true);
        __CLR4_4_148q48qldd9g16u.R.inc(5501);assertThrows(Exception.class, () -> {
            __CLR4_4_148q48qldd9g16u.R.inc(5502);StringUtils call = clazz.newInstance();
        });
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void concatString() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5503);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rwgfmc48v();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.concatString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5503,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rwgfmc48v(){try{__CLR4_4_148q48qldd9g16u.R.inc(5503);
        __CLR4_4_148q48qldd9g16u.R.inc(5504);assertEquals("ABCD", StringUtils.concatString("A", "B", "C", "D"));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void generateStringOfLength() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5505);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ja5hmy48x();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.generateStringOfLength",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5505,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ja5hmy48x(){try{__CLR4_4_148q48qldd9g16u.R.inc(5505);
        __CLR4_4_148q48qldd9g16u.R.inc(5506);assertEquals("012345678", StringUtils.generateStringOfLength(9));
        __CLR4_4_148q48qldd9g16u.R.inc(5507);assertEquals("01234567890123", StringUtils.generateStringOfLength(14));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void byteToString() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5508);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hgpbxh490();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.byteToString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5508,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hgpbxh490(){try{__CLR4_4_148q48qldd9g16u.R.inc(5508);
        __CLR4_4_148q48qldd9g16u.R.inc(5509);assertEquals("23", StringUtils.byteToString("#".getBytes()));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void isEmpty() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5510);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1u3unrq492();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.isEmpty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5510,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1u3unrq492(){try{__CLR4_4_148q48qldd9g16u.R.inc(5510);
        __CLR4_4_148q48qldd9g16u.R.inc(5511);assertTrue(StringUtils.isEmpty(""));
        __CLR4_4_148q48qldd9g16u.R.inc(5512);assertTrue(StringUtils.isEmpty(null));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void isNotEmpty() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5513);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1l2phv9495();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.isNotEmpty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5513,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1l2phv9495(){try{__CLR4_4_148q48qldd9g16u.R.inc(5513);
        __CLR4_4_148q48qldd9g16u.R.inc(5514);assertFalse(StringUtils.isEmpty(" "));
        __CLR4_4_148q48qldd9g16u.R.inc(5515);assertFalse(StringUtils.isEmpty("test"));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void stringListBuilder() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5516);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13v4est498();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.stringListBuilder",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5516,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13v4est498(){try{__CLR4_4_148q48qldd9g16u.R.inc(5516);
        __CLR4_4_148q48qldd9g16u.R.inc(5517);List<String> check = new ArrayList<>();
        __CLR4_4_148q48qldd9g16u.R.inc(5518);check.add("foo");
        __CLR4_4_148q48qldd9g16u.R.inc(5519);check.add("more");

        __CLR4_4_148q48qldd9g16u.R.inc(5520);assertEquals(check, StringUtils.stringListBuilder("foo", "more"));
        __CLR4_4_148q48qldd9g16u.R.inc(5521);assertEquals(check, StringUtils.stringListBuilder("foo", null, "more"));
        __CLR4_4_148q48qldd9g16u.R.inc(5522);assertTrue(StringUtils.stringListBuilder().isEmpty());
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void shaHashToInt() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5523);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1u5a47549f();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.shaHashToInt",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5523,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1u5a47549f(){try{__CLR4_4_148q48qldd9g16u.R.inc(5523);
        __CLR4_4_148q48qldd9g16u.R.inc(5524);assertEquals(2854, StringUtils.hashToInt(cryptoTools.calculateHash("", HashAlgorithm.SHA)));
        __CLR4_4_148q48qldd9g16u.R.inc(5525);assertEquals(2725, StringUtils.hashToInt(cryptoTools.calculateHash(" ", HashAlgorithm.SHA)));
        __CLR4_4_148q48qldd9g16u.R.inc(5526);assertEquals(2863, StringUtils.hashToInt(cryptoTools.calculateHash("SHA", HashAlgorithm.SHA)));
        __CLR4_4_148q48qldd9g16u.R.inc(5527);assertEquals(2470, StringUtils.hashToInt(cryptoTools.calculateHash("sha", HashAlgorithm.SHA)));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void sha256HashToInt() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5528);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1bpkoq49k();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.sha256HashToInt",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5528,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1bpkoq49k(){try{__CLR4_4_148q48qldd9g16u.R.inc(5528);
        __CLR4_4_148q48qldd9g16u.R.inc(5529);assertEquals(4375, StringUtils.hashToInt(cryptoTools.calculateHash("", HashAlgorithm.SHA256)));
        __CLR4_4_148q48qldd9g16u.R.inc(5530);assertEquals(4653, StringUtils.hashToInt(cryptoTools.calculateHash(" ", HashAlgorithm.SHA256)));
        __CLR4_4_148q48qldd9g16u.R.inc(5531);assertEquals(4664, StringUtils.hashToInt(cryptoTools.calculateHash("SHA-256", HashAlgorithm.SHA256)));
        __CLR4_4_148q48qldd9g16u.R.inc(5532);assertEquals(4340, StringUtils.hashToInt(cryptoTools.calculateHash("sha-256", HashAlgorithm.SHA256)));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void sha512HashToInt() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5533);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1moterh49p();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.sha512HashToInt",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5533,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1moterh49p(){try{__CLR4_4_148q48qldd9g16u.R.inc(5533);
        __CLR4_4_148q48qldd9g16u.R.inc(5534);assertEquals(8933, StringUtils.hashToInt(cryptoTools.calculateHash("", HashAlgorithm.SHA512)));
        __CLR4_4_148q48qldd9g16u.R.inc(5535);assertEquals(9220, StringUtils.hashToInt(cryptoTools.calculateHash(" ", HashAlgorithm.SHA512)));
        __CLR4_4_148q48qldd9g16u.R.inc(5536);assertEquals(9028, StringUtils.hashToInt(cryptoTools.calculateHash("SHA-512", HashAlgorithm.SHA512)));
        __CLR4_4_148q48qldd9g16u.R.inc(5537);assertEquals(8941, StringUtils.hashToInt(cryptoTools.calculateHash("sha-512", HashAlgorithm.SHA512)));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void md5HashToInt() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5538);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1m6m00h49u();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.md5HashToInt",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5538,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1m6m00h49u(){try{__CLR4_4_148q48qldd9g16u.R.inc(5538);
        __CLR4_4_148q48qldd9g16u.R.inc(5539);assertEquals(2211, StringUtils.hashToInt(cryptoTools.calculateHash("", HashAlgorithm.MD5)));
        __CLR4_4_148q48qldd9g16u.R.inc(5540);assertEquals(2262, StringUtils.hashToInt(cryptoTools.calculateHash(" ", HashAlgorithm.MD5)));
        __CLR4_4_148q48qldd9g16u.R.inc(5541);assertEquals(2012, StringUtils.hashToInt(cryptoTools.calculateHash("MD5", HashAlgorithm.MD5)));
        __CLR4_4_148q48qldd9g16u.R.inc(5542);assertEquals(2235, StringUtils.hashToInt(cryptoTools.calculateHash("md5", HashAlgorithm.MD5)));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void generateUUID() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5543);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1zbmmlz49z();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.generateUUID",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5543,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1zbmmlz49z(){try{__CLR4_4_148q48qldd9g16u.R.inc(5543);
        //UUID: a3ae3672-22bc-411f-81c5-103652a5846e
        __CLR4_4_148q48qldd9g16u.R.inc(5544);String uuid = StringUtils.generateUUID();
        __CLR4_4_148q48qldd9g16u.R.inc(5545);assertNotNull(uuid);
        __CLR4_4_148q48qldd9g16u.R.inc(5546);assertEquals(36, uuid.length());
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void generateLoremIpsum() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5547);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1nnlve14a3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.generateLoremIpsum",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5547,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1nnlve14a3(){try{__CLR4_4_148q48qldd9g16u.R.inc(5547);
        __CLR4_4_148q48qldd9g16u.R.inc(5548);String full = StringUtils.generateLoremIpsum(0);
        __CLR4_4_148q48qldd9g16u.R.inc(5549);String reducede = StringUtils.generateLoremIpsum(50);
        __CLR4_4_148q48qldd9g16u.R.inc(5550);String fail_01 = StringUtils.generateLoremIpsum(-1);
        __CLR4_4_148q48qldd9g16u.R.inc(5551);String fail_02 = StringUtils.generateLoremIpsum(4000);

        __CLR4_4_148q48qldd9g16u.R.inc(5552);assertEquals(2127, full.length());
        __CLR4_4_148q48qldd9g16u.R.inc(5553);assertEquals(2127, fail_01.length());
        __CLR4_4_148q48qldd9g16u.R.inc(5554);assertEquals(2127, fail_02.length());

        __CLR4_4_148q48qldd9g16u.R.inc(5555);assertEquals(50, reducede.length());
        __CLR4_4_148q48qldd9g16u.R.inc(5556);assertEquals("Lorem ipsum dolor sit amet, consetetur sadipscing ", reducede);
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void replaceXmlCharacters() {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5557);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1wfoqto4ad();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.replaceXmlCharacters",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5557,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1wfoqto4ad(){try{__CLR4_4_148q48qldd9g16u.R.inc(5557);
        __CLR4_4_148q48qldd9g16u.R.inc(5558);String orginal = "<root>&nbsp;</root> \" 'home\\dir'";
        __CLR4_4_148q48qldd9g16u.R.inc(5559);String replaced = "&#0060;root&#0062;&#0038;nbsp;&#0060;/root&#0062; &#0034; &#0039;home\\dir&#0039;";
        __CLR4_4_148q48qldd9g16u.R.inc(5560);assertEquals(replaced, StringUtils.escapeXmlCharacters(orginal));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void failRemoveBom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5561);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ynamxx4ah();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.failRemoveBom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5561,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ynamxx4ah() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5561);
        __CLR4_4_148q48qldd9g16u.R.inc(5562);assertThrows(Exception.class, () -> {
            __CLR4_4_148q48qldd9g16u.R.inc(5563);StringUtils.skipBom(null);
        });
        __CLR4_4_148q48qldd9g16u.R.inc(5564);assertThrows(Exception.class, () -> {
            __CLR4_4_148q48qldd9g16u.R.inc(5565);StringUtils.skipBom("");
        });
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void withoutBom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5566);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13aeodd4am();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.withoutBom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5566,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13aeodd4am() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5566);
        __CLR4_4_148q48qldd9g16u.R.inc(5567);String check = "Text File without BOM - Byte Order Mark";
        __CLR4_4_148q48qldd9g16u.R.inc(5568);String bom = FileUtils.readFileStream(new File(FILE_PATH + "/no-BOM"));

        __CLR4_4_148q48qldd9g16u.R.inc(5569);assertNotNull(bom);
        __CLR4_4_148q48qldd9g16u.R.inc(5570);assertEquals(check, StringUtils.skipBom(bom));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void removeUtf8Bom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5571);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hwq3724ar();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.removeUtf8Bom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5571,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hwq3724ar() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5571);
        __CLR4_4_148q48qldd9g16u.R.inc(5572);String check = " UTF-8 BOM";
        __CLR4_4_148q48qldd9g16u.R.inc(5573);LOGGER.log("Test:" + check, LogLevel.DEBUG);

        __CLR4_4_148q48qldd9g16u.R.inc(5574);String bom = FileUtils.readFileStream(new File(FILE_PATH + "/utf-8-BOM"));
        __CLR4_4_148q48qldd9g16u.R.inc(5575);assertNotNull(bom);

        __CLR4_4_148q48qldd9g16u.R.inc(5576);assertEquals(check, StringUtils.skipBom(bom));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void removeUtf16LeBom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5577);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1w2ra3q4ax();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.removeUtf16LeBom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5577,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1w2ra3q4ax() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5577);
        __CLR4_4_148q48qldd9g16u.R.inc(5578);String check = " UTF-16 BOM LE";
        __CLR4_4_148q48qldd9g16u.R.inc(5579);LOGGER.log("Test:" + check, LogLevel.DEBUG);

        __CLR4_4_148q48qldd9g16u.R.inc(5580);String bom = FileUtils.readFileStream(new File(FILE_PATH + "/utf-16-BOM_LE"),
                ByteOrderMark.UTF_16LE);
        __CLR4_4_148q48qldd9g16u.R.inc(5581);assertNotNull(bom);

        __CLR4_4_148q48qldd9g16u.R.inc(5582);assertEquals(new String(check.getBytes(), Charset.forName("UTF-16LE")),
                StringUtils.skipBom(bom));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void removeUtf16BeBom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5583);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1jhwkrg4b3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.removeUtf16BeBom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5583,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1jhwkrg4b3() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5583);
        __CLR4_4_148q48qldd9g16u.R.inc(5584);String check = " UTF-16 BOM BE";
        __CLR4_4_148q48qldd9g16u.R.inc(5585);LOGGER.log("Test:" + check, LogLevel.DEBUG);

        __CLR4_4_148q48qldd9g16u.R.inc(5586);String bom = FileUtils.readFileStream(new File(FILE_PATH + "/utf-16-BOM_BE"),
                ByteOrderMark.UTF_16BE);
        __CLR4_4_148q48qldd9g16u.R.inc(5587);assertNotNull(bom);

        __CLR4_4_148q48qldd9g16u.R.inc(5588);assertEquals(new String(check.getBytes(), Charset.forName("UTF-16BE")),
                StringUtils.skipBom(bom));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void removeUtf32LeBom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5589);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16moh7w4b9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.removeUtf32LeBom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5589,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16moh7w4b9() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5589);
        __CLR4_4_148q48qldd9g16u.R.inc(5590);String check = " UTF-32 BOM LE";
        __CLR4_4_148q48qldd9g16u.R.inc(5591);LOGGER.log("Test:" + check, LogLevel.DEBUG);

        __CLR4_4_148q48qldd9g16u.R.inc(5592);String bom = FileUtils.readFileStream(new File(FILE_PATH + "/utf-32-BOM_LE"),
                ByteOrderMark.UTF_32LE);
        __CLR4_4_148q48qldd9g16u.R.inc(5593);assertNotNull(bom);

        __CLR4_4_148q48qldd9g16u.R.inc(5594);assertEquals(new String(check.getBytes(), Charset.forName("UTF-32LE")),
                StringUtils.skipBom(bom));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void removeUtf32BeBom() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5595);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15y684e4bf();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.removeUtf32BeBom",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5595,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15y684e4bf() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5595);
        __CLR4_4_148q48qldd9g16u.R.inc(5596);String check = " UTF-32 BOM BE";
        __CLR4_4_148q48qldd9g16u.R.inc(5597);LOGGER.log("Test:" + check, LogLevel.DEBUG);

        __CLR4_4_148q48qldd9g16u.R.inc(5598);String bom = FileUtils.readFileStream(new File(FILE_PATH + "/utf-32-BOM_BE"),
                ByteOrderMark.UTF_32BE);
        __CLR4_4_148q48qldd9g16u.R.inc(5599);assertNotNull(bom);

        __CLR4_4_148q48qldd9g16u.R.inc(5600);assertEquals(new String(check.getBytes(), Charset.forName("UTF-32BE")),
                StringUtils.skipBom(bom));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void shrinkContent() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5601);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1964bqv4bl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.shrinkContent",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5601,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1964bqv4bl() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5601);
        __CLR4_4_148q48qldd9g16u.R.inc(5602);String shrink = " = \"Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy \" + \"eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam \" + \"voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet \" + \"clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit \" + \"amet. Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam \" + \"nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed \" + \"diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. \" + \"Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor \" + \"sitView Generated Project Site amet. Lorem ipsum dolor sit amet, consetetur \" + \"sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore \" + \"magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo \" + \"dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus \" + \"est Lorem ipsum dolor sit amet.\\n\" function createCache() { var keys = []; function cache(key, value) { if (keys.push(key + \" \") ><catalog><cd><title></title><artist></artist><country></country><company></company><price></price><year></year></cd></catalog>";
        __CLR4_4_148q48qldd9g16u.R.inc(5603);String content = FileUtils.readFileStream(new File(Constraints.SYSTEM_APP_DIR + "/target/test-classes/shrink.txt"));

        __CLR4_4_148q48qldd9g16u.R.inc(5604);LOGGER.log("Shrink:", LogLevel.DEBUG);
        __CLR4_4_148q48qldd9g16u.R.inc(5605);LOGGER.log(StringUtils.shrink(content), LogLevel.DEBUG);

        __CLR4_4_148q48qldd9g16u.R.inc(5606);assertEquals(shrink, StringUtils.shrink(content));
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void failCreateDateFromString() throws Exception {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5607);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fuurqi4br();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.failCreateDateFromString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5607,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fuurqi4br() throws Exception{try{__CLR4_4_148q48qldd9g16u.R.inc(5607);
        __CLR4_4_148q48qldd9g16u.R.inc(5608);assertThrows(Exception.class, () -> {
            __CLR4_4_148q48qldd9g16u.R.inc(5609);StringUtils.createDateFromString("2020.01.01-12:00:01");
        });
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}

    @Test
    void createDateFromString() throws ParseException {__CLR4_4_148q48qldd9g16u.R.globalSliceStart(getClass().getName(),5610);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1nxs5n84bu();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_148q48qldd9g16u.R.rethrow($CLV_t2$);}finally{__CLR4_4_148q48qldd9g16u.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.StringUtilsTest.createDateFromString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5610,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1nxs5n84bu() throws ParseException{try{__CLR4_4_148q48qldd9g16u.R.inc(5610);

        __CLR4_4_148q48qldd9g16u.R.inc(5611);Date convert = StringUtils.createDateFromString("2020-01-01 12:00:01");
        __CLR4_4_148q48qldd9g16u.R.inc(5612);Date compare = new Date();
        __CLR4_4_148q48qldd9g16u.R.inc(5613);compare.setTime(convert.getTime());

        __CLR4_4_148q48qldd9g16u.R.inc(5614);assertEquals(compare, convert);
    }finally{__CLR4_4_148q48qldd9g16u.R.flushNeeded();}}
}
