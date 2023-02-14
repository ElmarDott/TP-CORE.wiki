/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.File;
import java.io.IOException;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.service.LoggingService;
import org.europa.together.utils.Constraints;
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
public class LogbackLoggerTest {static class __CLR4_4_12wx2wxldd9g12k{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,3832,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(LogbackLoggerTest.class);

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12wx2wxldd9g12k.R.inc(3777);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3778);Assumptions.assumeTrue(true);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3779);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12wx2wxldd9g12k.R.inc(3780);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3781);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12wx2wxldd9g12k.R.inc(3782);
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12wx2wxldd9g12k.R.inc(3783);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3784);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3785);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x2x5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3785,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x2x5(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3785);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3786);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3787);Logger test_01 = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3788);assertNotNull(test_01);
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void fallbackConstructor() throws IOException {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3789);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_163nqwv2x9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.fallbackConstructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3789,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_163nqwv2x9() throws IOException{try{__CLR4_4_12wx2wxldd9g12k.R.inc(3789);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3790);LOGGER.log("TEST CASE: fallbackConstructor", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3791);LoggingService service = new LoggingService();
        __CLR4_4_12wx2wxldd9g12k.R.inc(3792);service.createLogConfiguration();

        __CLR4_4_12wx2wxldd9g12k.R.inc(3793);File config = new File(Constraints.SYSTEM_APP_DIR + "/logback.xml");
        __CLR4_4_12wx2wxldd9g12k.R.inc(3794);assertTrue(config.exists());
        __CLR4_4_12wx2wxldd9g12k.R.inc(3795);Logger test_02 = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3796);assertNotNull(test_02);

        //cleanUp
        __CLR4_4_12wx2wxldd9g12k.R.inc(3797);config.delete();
        __CLR4_4_12wx2wxldd9g12k.R.inc(3798);assertFalse(config.exists());
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void failLog() throws Exception {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3799);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18zzm0j2xj();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.failLog",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3799,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18zzm0j2xj() throws Exception{try{__CLR4_4_12wx2wxldd9g12k.R.inc(3799);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3800);LOGGER.log("TEST CASE: faiLog", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3801);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3802);assertThrows(Exception.class, () -> {
            __CLR4_4_12wx2wxldd9g12k.R.inc(3803);logger.log("console logging test: trace", null);
        });
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void logTrace() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3804);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14qvew2xo();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.logTrace",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3804,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14qvew2xo(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3804);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3805);LOGGER.log("TEST CASE: logTrace", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3806);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3807);assertEquals(LogLevel.TRACE, logger.log("console logging test: trace", LogLevel.TRACE));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void logDebug() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3808);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1cl2a7e2xs();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.logDebug",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3808,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1cl2a7e2xs(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3808);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3809);LOGGER.log("TEST CASE: logDebug", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3810);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3811);assertEquals(LogLevel.DEBUG, logger.log("console logging test: debug", LogLevel.DEBUG));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void logInfo() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3812);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qnh1bb2xw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.logInfo",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3812,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qnh1bb2xw(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3812);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3813);LOGGER.log("TEST CASE: logInfo", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3814);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3815);assertEquals(LogLevel.INFO, logger.log("console logging test: info", LogLevel.INFO));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void logWarn() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3816);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13s6han2y0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.logWarn",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3816,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13s6han2y0(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3816);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3817);LOGGER.log("TEST CASE: logWarn", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3818);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3819);assertEquals(LogLevel.WARN, logger.log("console logging test: warn", LogLevel.WARN));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void logError() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3820);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1o798mj2y4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.logError",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3820,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1o798mj2y4(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3820);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3821);LOGGER.log("TEST CASE: logError", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3822);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3823);assertEquals(LogLevel.ERROR, logger.log("console logging test: error", LogLevel.ERROR));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void catchException() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3824);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1pmidt12y8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.catchException",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3824,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1pmidt12y8(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3824);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3825);LOGGER.log("TEST CASE: catchException", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3826);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3827);assertEquals("Logging exception test.",
                logger.catchException(new Exception("Logging exception test.")));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}

    @Test
    void catchNullpointerException() {__CLR4_4_12wx2wxldd9g12k.R.globalSliceStart(getClass().getName(),3828);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18x3r5n2yc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12wx2wxldd9g12k.R.rethrow($CLV_t2$);}finally{__CLR4_4_12wx2wxldd9g12k.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.LogbackLoggerTest.catchNullpointerException",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3828,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18x3r5n2yc(){try{__CLR4_4_12wx2wxldd9g12k.R.inc(3828);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3829);LOGGER.log("TEST CASE: catchNullpointerException", LogLevel.DEBUG);

        __CLR4_4_12wx2wxldd9g12k.R.inc(3830);Logger logger = new LogbackLogger(Logger.class);
        __CLR4_4_12wx2wxldd9g12k.R.inc(3831);assertEquals("Logging exception test.",
                logger.catchException(new NullPointerException("Logging exception test.")));
    }finally{__CLR4_4_12wx2wxldd9g12k.R.flushNeeded();}}
}
