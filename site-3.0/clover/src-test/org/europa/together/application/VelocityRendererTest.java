/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.util.HashMap;
import java.util.Map;
import org.europa.together.business.Logger;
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
import org.europa.together.business.TemplateRenderer;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class VelocityRendererTest {static class __CLR4_4_13c03c0l9ujsbgv{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,4384,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(VelocityRendererTest.class);

    private static final String FILE_PATH
            = "org/europa/together/velocity";
    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + FILE_PATH;

    @Autowired
    private TemplateRenderer instance;

    private Map<String, String> properties = new HashMap<>();

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4320);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4321);Assumptions.assumeTrue(true);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4322);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4323);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4324);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4325);
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4326);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4327);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4328);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x3c8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4328,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x3c8(){try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4328);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4329);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4330);assertThat(VelocityRenderer.class, hasValidBeanConstructor());
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void generateContent() {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4331);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13kej913cb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.generateContent",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4331,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13kej913cb(){try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4331);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4332);LOGGER.log("TEST CASE: generateContent", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4333);assertEquals("Hello World?",
                instance.loadContentByStringResource("Hello World?", null));
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void generateContentWithProperties() {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4334);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ft7g6c3ce();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.generateContentWithProperties",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4334,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ft7g6c3ce(){try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4334);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4335);LOGGER.log("TEST CASE: generateContentWithProperties", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4336);instance = new VelocityRenderer();
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4337);if ((((properties != null)&&(__CLR4_4_13c03c0l9ujsbgv.R.iget(4338)!=0|true))||(__CLR4_4_13c03c0l9ujsbgv.R.iget(4339)==0&false))) {{
            __CLR4_4_13c03c0l9ujsbgv.R.inc(4340);properties.clear();
        }
        }__CLR4_4_13c03c0l9ujsbgv.R.inc(4341);properties.put("property_key", "value");

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4342);assertEquals("Hello World? : value",
                instance.loadContentByStringResource("Hello World? : $property_key", properties));
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void generateComplexContent() {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4343);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1el98mz3cn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.generateComplexContent",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4343,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1el98mz3cn(){try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4343);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4344);LOGGER.log("TEST CASE: generateContentWithProperties", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4345);String template = "## single line comment \n"
                + "#set( $var = \"Velocity\" ) \n"
                + "Hello $var World?"
                + "#if($property_key==\"value\") : $property_key #end";

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4346);instance = new VelocityRenderer();
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4347);if ((((properties != null)&&(__CLR4_4_13c03c0l9ujsbgv.R.iget(4348)!=0|true))||(__CLR4_4_13c03c0l9ujsbgv.R.iget(4349)==0&false))) {{
            __CLR4_4_13c03c0l9ujsbgv.R.inc(4350);properties.clear();
        }
        }__CLR4_4_13c03c0l9ujsbgv.R.inc(4351);properties.put("property_key", "value");

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4352);assertEquals("Hello Velocity World? : value ",
                instance.loadContentByStringResource(template, properties));
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void loadContentByClasspathResource() {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4353);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1otvu083cx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.loadContentByClasspathResource",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4353,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1otvu083cx(){try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4353);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4354);LOGGER.log("TEST CASE: loadContentByClasspathResource", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4355);instance = new VelocityRenderer();
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4356);if ((((properties != null)&&(__CLR4_4_13c03c0l9ujsbgv.R.iget(4357)!=0|true))||(__CLR4_4_13c03c0l9ujsbgv.R.iget(4358)==0&false))) {{
            __CLR4_4_13c03c0l9ujsbgv.R.inc(4359);properties.clear();
        }
        }__CLR4_4_13c03c0l9ujsbgv.R.inc(4360);properties.put("property_key", "value");

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4361);String result
                = instance.loadContentByClasspathResource(FILE_PATH, "/TemplateWithProperties.vm", properties);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4362);assertEquals("Hello World? : value", result);
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void failLoadContentByClasspathResource() throws Exception {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4363);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1791nx63d7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.failLoadContentByClasspathResource",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4363,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1791nx63d7() throws Exception{try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4363);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4364);LOGGER.log("TEST CASE: failLoadContentByClasspathResource", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4365);instance = new VelocityRenderer();
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4366);assertThrows(Exception.class, () -> {
            __CLR4_4_13c03c0l9ujsbgv.R.inc(4367);instance.loadContentByClasspathResource(FILE_PATH, "notExist.vm", null);
        });
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void loadContentByFileResource() {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4368);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1dl09hh3dc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.loadContentByFileResource",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4368,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1dl09hh3dc(){try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4368);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4369);LOGGER.log("TEST CASE: loadContentByFileResource", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4370);instance = new VelocityRenderer();
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4371);if ((((properties != null)&&(__CLR4_4_13c03c0l9ujsbgv.R.iget(4372)!=0|true))||(__CLR4_4_13c03c0l9ujsbgv.R.iget(4373)==0&false))) {{
            __CLR4_4_13c03c0l9ujsbgv.R.inc(4374);properties.clear();
        }
        }__CLR4_4_13c03c0l9ujsbgv.R.inc(4375);properties.put("property_key", "value");

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4376);LOGGER.log("\n PATH: " + DIRECTORY + "\n", LogLevel.ERROR);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4377);String result
                = instance.loadContentByFileResource(DIRECTORY, "/TemplateWithProperties.vm", properties);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4378);assertEquals("Hello World? : value", result);
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}

    @Test
    void failLoadContentByFileResource() throws Exception {__CLR4_4_13c03c0l9ujsbgv.R.globalSliceStart(getClass().getName(),4379);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1b4x8vx3dn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13c03c0l9ujsbgv.R.rethrow($CLV_t2$);}finally{__CLR4_4_13c03c0l9ujsbgv.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.VelocityRendererTest.failLoadContentByFileResource",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4379,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1b4x8vx3dn() throws Exception{try{__CLR4_4_13c03c0l9ujsbgv.R.inc(4379);
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4380);LOGGER.log("TEST CASE: failLoadContentByFileResource", LogLevel.DEBUG);

        __CLR4_4_13c03c0l9ujsbgv.R.inc(4381);instance = new VelocityRenderer();
        __CLR4_4_13c03c0l9ujsbgv.R.inc(4382);assertThrows(Exception.class, () -> {
            __CLR4_4_13c03c0l9ujsbgv.R.inc(4383);instance.loadContentByFileResource(DIRECTORY, "/notExist.vm", null);
        });
    }finally{__CLR4_4_13c03c0l9ujsbgv.R.flushNeeded();}}
}
