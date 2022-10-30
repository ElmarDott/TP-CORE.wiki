/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import java.io.File;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.europa.together.business.CryptoTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.CipherAlgorithm;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
@TestMethodOrder(OrderAnnotation.class)
public class JavaCryptoToolsTest {static class __CLR4_4_12jv2jvl9ujsbeu{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,3394,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(JavaCryptoToolsTest.class);

    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/";

    @Autowired
    private CryptoTools cryptoTools;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3307);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3308);Assumptions.assumeTrue(true);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3309);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3310);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3311);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3312);
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3313);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3314);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3315);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x2k3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3315,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x2k3(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3315);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3316);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3317);assertThat(JavaCryptoTools.class, hasValidBeanConstructor());
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void calculateMD5Hashes() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3318);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kinv5x2k6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.calculateMD5Hashes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3318,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kinv5x2k6(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3318);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3319);LOGGER.log("TEST CASE: calculateMD5Hashes", LogLevel.DEBUG);

        //ZERO HASH
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3320);assertEquals("d41d8cd98f00b204e9800998ecf8427e",
                cryptoTools.calculateHash("", HashAlgorithm.MD5));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3321);assertEquals("7215ee9c7d9dc229d2921a40e899ec5f",
                cryptoTools.calculateHash(" ", HashAlgorithm.MD5));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3322);assertEquals("7f138a09169b250e9dcb378140907378",
                cryptoTools.calculateHash("MD5", HashAlgorithm.MD5));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3323);assertEquals("1bc29b36f623ba82aaf6724fd3b16718",
                cryptoTools.calculateHash("md5", HashAlgorithm.MD5));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void calculateSHA1Hashes() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3324);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1n2vto22kc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.calculateSHA1Hashes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3324,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1n2vto22kc(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3324);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3325);LOGGER.log("TEST CASE: calculateSHA1Hashes", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3326);assertEquals("da39a3ee5e6b4b0d3255bfef95601890afd80709",
                cryptoTools.calculateHash("", HashAlgorithm.SHA));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3327);assertEquals("b858cb282617fb0956d960215c8e84d1ccf909c6",
                cryptoTools.calculateHash(" ", HashAlgorithm.SHA));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3328);assertEquals("9faed964fef80190696bb2b0b98ed45cb7120c93",
                cryptoTools.calculateHash("SHA", HashAlgorithm.SHA));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3329);assertEquals("d8f4590320e1343a915b6394170650a8f35d6926",
                cryptoTools.calculateHash("sha", HashAlgorithm.SHA));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void calculateSHA512Hashes() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3330);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xt02s32ki();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.calculateSHA512Hashes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3330,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xt02s32ki(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3330);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3331);LOGGER.log("TEST CASE: calculateSHA512Hashes", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3332);assertEquals("cf83e1357eefb8bdf1542850d66d8007d620e4050b5715dc83f4a921d36ce9ce47d0d13c5d85f2b0ff8318d2877eec2f63b931bd47417a81a538327af927da3e",
                cryptoTools.calculateHash("", HashAlgorithm.SHA512));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3333);assertEquals("f90ddd77e400dfe6a3fcf479b00b1ee29e7015c5bb8cd70f5f15b4886cc339275ff553fc8a053f8ddc7324f45168cffaf81f8c3ac93996f6536eef38e5e40768",
                cryptoTools.calculateHash(" ", HashAlgorithm.SHA512));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3334);assertEquals("33f63bc374f428f597d7f7ba7cc1e21a0b4b44faa727f7c052c5ad0b1aa5303884ea5919a53c0d32b5591f4ded381da16b67f6a2170d81058d7e9bb2ad4a215b",
                cryptoTools.calculateHash("SHA-512", HashAlgorithm.SHA512));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3335);assertEquals("a0f7493ac661f902da5343b88b005ad9efefd7f46d96ae4bac6a980f87c32a05b9be0109c3622cb885f7029a0e6ec3368662f4a694130868ec7650c1c80eb9e9",
                cryptoTools.calculateHash("sha-512", HashAlgorithm.SHA512));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void calculateSHA256Hashes() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3336);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1dug402ko();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.calculateSHA256Hashes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3336,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1dug402ko(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3336);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3337);LOGGER.log("TEST CASE: calculateSHA256Hashess", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3338);assertEquals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855",
                cryptoTools.calculateHash("", HashAlgorithm.SHA256));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3339);assertEquals("36a9e7f1c95b82ffb99743e0c5c4ce95d83c9a430aac59f84ef3cbfab6145068",
                cryptoTools.calculateHash(" ", HashAlgorithm.SHA256));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3340);assertEquals("bbd07c4fc02c99b97124febf42c7b63b5011c0df28d409fbb486b5a9d2e615ea",
                cryptoTools.calculateHash("SHA-256", HashAlgorithm.SHA256));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3341);assertEquals("3128f8ac2988e171a53782b144b98a5c2ee723489c8b220cece002916fbc71e2",
                cryptoTools.calculateHash("sha-256", HashAlgorithm.SHA256));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void failCalculateHashes() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3342);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_137t0qz2ku();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.failCalculateHashes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3342,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_137t0qz2ku(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3342);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3343);LOGGER.log("TEST CASE: failCalculateHashes", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3344);assertNull(cryptoTools.calculateHash(null, HashAlgorithm.SHA));
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3345);assertNull(cryptoTools.calculateHash("wrong algorithm", null));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void getMaxKeySize() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3346);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19b6q6f2ky();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.getMaxKeySize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3346,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19b6q6f2ky(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3346);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3347);LOGGER.log("TEST CASE: getMaxKeySize", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3348);try {
            __CLR4_4_12jv2jvl9ujsbeu.R.inc(3349);assertEquals(2147483647, cryptoTools.getMaxKeySize(CipherAlgorithm.RSA));
        } catch (NoSuchAlgorithmException ex) {
            __CLR4_4_12jv2jvl9ujsbeu.R.inc(3350);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void calculateRsaKeyPair() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3351);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1v51z4q2l3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.calculateRsaKeyPair",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3351,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1v51z4q2l3(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3351);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3352);LOGGER.log("TEST CASE: calculateRsaKeyPair", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3353);KeyPair store = cryptoTools.generateCipherKeyPair(CipherAlgorithm.RSA);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3354);byte[] privateKey = store.getPrivate().getEncoded();
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3355);byte[] publicKey = store.getPublic().getEncoded();

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3356);assertNotEquals(publicKey.length, privateKey.length);
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void failCalculateKeyPair() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3357);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17sheyw2l9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.failCalculateKeyPair",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3357,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17sheyw2l9(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3357);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3358);LOGGER.log("TEST CASE: failCalculateKeyPair", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3359);assertNull(cryptoTools.generateCipherKeyPair(null));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void failWriteKeyPairToFile() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3360);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13quxey2lc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.failWriteKeyPairToFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3360,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13quxey2lc(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3360);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3361);LOGGER.log("TEST CASE: failWriteKeyPairToFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3362);cryptoTools.saveKeyPairToFile(DIRECTORY, null);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3363);assertFalse(new File(DIRECTORY + "NotExist.key").exists());
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3364);assertFalse(new File(DIRECTORY + "NotExist.pub").exists());
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    @Order(1)
    void writeKeyPairToFile() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3365);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16iswbs2lh();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.writeKeyPairToFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3365,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16iswbs2lh(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3365);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3366);LOGGER.log("TEST CASE: writeKeyPairToFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3367);cryptoTools.saveKeyPairToFile(DIRECTORY,
                cryptoTools.generateCipherKeyPair(CipherAlgorithm.RSA));

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3368);assertTrue(new File(DIRECTORY + CipherAlgorithm.RSA + ".key").exists());
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3369);assertTrue(new File(DIRECTORY + CipherAlgorithm.RSA + ".pub").exists());
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    @Order(2)
    void writeKeyPairToFileInHomeDir() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3370);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14c4p5r2lm();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.writeKeyPairToFileInHomeDir",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3370,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14c4p5r2lm(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3370);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3371);LOGGER.log("TEST CASE: writeKeyPairToFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3372);cryptoTools.saveKeyPairToFile(null,
                cryptoTools.generateCipherKeyPair(CipherAlgorithm.RSA));

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3373);String dir = Constraints.SYSTEM_USER_HOME_DIR + "/";

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3374);assertTrue(new File(dir + CipherAlgorithm.RSA + ".key").exists());
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3375);assertTrue(new File(dir + CipherAlgorithm.RSA + ".pub").exists());

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3376);try { //CLEAN UP
            __CLR4_4_12jv2jvl9ujsbeu.R.inc(3377);assertTrue(new File(dir + CipherAlgorithm.RSA + ".key").delete());
            __CLR4_4_12jv2jvl9ujsbeu.R.inc(3378);assertTrue(new File(dir + CipherAlgorithm.RSA + ".pub").delete());

        } catch (Exception ex) {
            __CLR4_4_12jv2jvl9ujsbeu.R.inc(3379);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    @Order(3)
    void loadPrivateRsaKeyFromFile() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3380);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1bg13m12lw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.loadPrivateRsaKeyFromFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3380,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1bg13m12lw(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3380);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3381);LOGGER.log("TEST CASE: loadPrivateRsaKeyFromFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3382);PrivateKey privateKey = cryptoTools.loadPrivateKeyFile(
                DIRECTORY + CipherAlgorithm.RSA + ".key", CipherAlgorithm.RSA);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3383);assertEquals(CipherAlgorithm.RSA.toString(), privateKey.getAlgorithm());
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    @Order(4)
    void loadPublicKeyRsaFromFile() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3384);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1x00y712m0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.loadPublicKeyRsaFromFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3384,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1x00y712m0(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3384);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3385);LOGGER.log("TEST CASE: loadPublicRsaKeyFromFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3386);PublicKey publicRsaKey = cryptoTools.loadPublicKeyFile(
                DIRECTORY + CipherAlgorithm.RSA + ".pub", CipherAlgorithm.RSA);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3387);assertEquals(CipherAlgorithm.RSA.toString(), publicRsaKey.getAlgorithm());
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void failLoadPrivateKeyFile() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3388);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1scnlv2m4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.failLoadPrivateKeyFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3388,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1scnlv2m4(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3388);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3389);LOGGER.log("TEST CASE: failLoadPrivateKeyFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3390);assertNull(cryptoTools.loadPrivateKeyFile(null, CipherAlgorithm.RSA));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}

    @Test
    void failLoadPublicKeyFile() {__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceStart(getClass().getName(),3391);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14xb8np2m7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12jv2jvl9ujsbeu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12jv2jvl9ujsbeu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JavaCryptoToolsTest.failLoadPublicKeyFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3391,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14xb8np2m7(){try{__CLR4_4_12jv2jvl9ujsbeu.R.inc(3391);
        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3392);LOGGER.log("TEST CASE: failLoadPublicKeyFile", LogLevel.DEBUG);

        __CLR4_4_12jv2jvl9ujsbeu.R.inc(3393);assertNull(cryptoTools.loadPublicKeyFile(null, CipherAlgorithm.RSA));
    }finally{__CLR4_4_12jv2jvl9ujsbeu.R.flushNeeded();}}
}
