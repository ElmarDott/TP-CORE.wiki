/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.io.File;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import org.europa.together.business.Logger;
import org.europa.together.business.QrCodeGenerator;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class ZxingGeneratorTest {static class __CLR4_4_13ds3dsldd9g13y{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,4463,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ZxingGeneratorTest.class);

    private static final String FILE_PATH
            = "org/europa/together/qr_codes";
    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + FILE_PATH;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_13ds3dsldd9g13y.R.inc(4384);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4385);Assumptions.assumeTrue(true);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4386);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_13ds3dsldd9g13y.R.inc(4387);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4388);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_13ds3dsldd9g13y.R.inc(4389);
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_13ds3dsldd9g13y.R.inc(4390);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4391);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4392);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x3e0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4392,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x3e0(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4392);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4393);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4394);assertThat(ZxingGenerator.class, hasValidBeanConstructor());
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void qrCodeGenerator() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4395);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18gia243e3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.qrCodeGenerator",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4395,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18gia243e3(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4395);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4396);LOGGER.log("TEST CASE: qrCodeGenerator", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4397);String out = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + "QrCode-0000.png";
        __CLR4_4_13ds3dsldd9g13y.R.inc(4398);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4399);generator.setup(out, 100);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4400);generator.encode("Test CODE.");

        __CLR4_4_13ds3dsldd9g13y.R.inc(4401);assertEquals("Test CODE.", generator.decode(new File(out)));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void failEncode() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4402);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19clbq33ea();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.failEncode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4402,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19clbq33ea(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4402);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4403);LOGGER.log("TEST CASE: failEncode", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4404);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4405);generator.setup("/fail.png", 100);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4406);assertFalse(generator.encode(generator.generateDataForvCard(null)));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void failDecode() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4407);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1u2akc33ef();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.failDecode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4407,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1u2akc33ef(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4407);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4408);LOGGER.log("TEST CASE: failDecode", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4409);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4410);assertNull(generator.decode(null));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void vCard() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4411);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vh25p3ej();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.vCard",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4411,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vh25p3ej(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4411);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4412);LOGGER.log("TEST CASE: vCard", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4413);Map<String, String> vCard = new HashMap<>();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4414);vCard.put("gender", "Mr.");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4415);vCard.put("name", "Doe");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4416);vCard.put("surname", "John");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4417);vCard.put("title", "MSc");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4418);vCard.put("organization", "org.europa");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4419);vCard.put("role", "Developer");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4420);vCard.put("home-street", "Poniente 15");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4421);vCard.put("home-city", "Oaxaca");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4422);vCard.put("home-zipcode", "12345");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4423);vCard.put("home-state", "Oaxaca");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4424);vCard.put("home-country", "Mexico");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4425);vCard.put("home-phone", "(55) 22365014");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4426);vCard.put("home-mobile", "1245 44548954");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4427);vCard.put("work-street", "Poniente 15");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4428);vCard.put("work-city", "Oaxaca");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4429);vCard.put("work-zipcode", "12345");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4430);vCard.put("work-state", "Oaxaca");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4431);vCard.put("work-country", "Mexico");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4432);vCard.put("work-phone", "(234) 12456457801");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4433);vCard.put("work-mobile", "145 78457 54");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4434);vCard.put("e-mail", "john.doe@sample.org");
        __CLR4_4_13ds3dsldd9g13y.R.inc(4435);vCard.put("homepage", "http://www.sample.org");

        __CLR4_4_13ds3dsldd9g13y.R.inc(4436);String out = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + "300_vCard.png";
        __CLR4_4_13ds3dsldd9g13y.R.inc(4437);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4438);generator.setup(out, 300);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4439);assertTrue(generator.encode(generator.generateDataForvCard(vCard)));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void emptyVCard() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4440);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1uwxe2o3fc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.emptyVCard",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4440,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1uwxe2o3fc(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4440);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4441);LOGGER.log("TEST CASE: emptyVCard", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4442);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4443);assertNull(generator.generateDataForvCard(new HashMap<>()));
        __CLR4_4_13ds3dsldd9g13y.R.inc(4444);assertNull(generator.generateDataForvCard(null));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void geoInfo() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4445);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1y8xvra3fh();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.geoInfo",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4445,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1y8xvra3fh(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4445);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4446);LOGGER.log("TEST CASE: geoInfo", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4447);String out = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + "100_geoInfo.png";
        __CLR4_4_13ds3dsldd9g13y.R.inc(4448);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4449);generator.setup(out, 100);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4450);assertTrue(generator.encode(
                generator.generateDataForGeoLocation("40.71872", "-73.98905")));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void url() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4451);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1m23h063fn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.url",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4451,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1m23h063fn(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4451);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4452);LOGGER.log("TEST CASE: url", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4453);String out = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + "100_url.png";
        __CLR4_4_13ds3dsldd9g13y.R.inc(4454);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4455);generator.setup(out, 100);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4456);assertTrue(generator.encode(
                generator.generateDataForUrl("http://www.sample.org")));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}

    @Test
    void calendar() {__CLR4_4_13ds3dsldd9g13y.R.globalSliceStart(getClass().getName(),4457);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1d74ojf3ft();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13ds3dsldd9g13y.R.rethrow($CLV_t2$);}finally{__CLR4_4_13ds3dsldd9g13y.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ZxingGeneratorTest.calendar",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4457,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1d74ojf3ft(){try{__CLR4_4_13ds3dsldd9g13y.R.inc(4457);
        __CLR4_4_13ds3dsldd9g13y.R.inc(4458);LOGGER.log("TEST CASE: calendar", LogLevel.DEBUG);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4459);String out = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + "100_event.png";
        __CLR4_4_13ds3dsldd9g13y.R.inc(4460);QrCodeGenerator generator = new ZxingGenerator();
        __CLR4_4_13ds3dsldd9g13y.R.inc(4461);generator.setup(out, 100);

        __CLR4_4_13ds3dsldd9g13y.R.inc(4462);assertTrue(generator.encode(
                generator.generateDataForCalendarEvent("Appointment",
                        ZonedDateTime.of(2017, 1, 1, 1, 0, 0, 0, ZoneId.of("UTC")),
                        ZonedDateTime.of(2017, 12, 31, 23, 59, 0, 0, ZoneId.of("UTC"))
                )
        ));
    }finally{__CLR4_4_13ds3dsldd9g13y.R.flushNeeded();}}
}
