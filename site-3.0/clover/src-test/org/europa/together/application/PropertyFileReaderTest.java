/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.util.HashMap;
import java.util.Map;
import org.europa.together.business.Logger;
import org.europa.together.business.PropertyReader;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class PropertyFileReaderTest {static class __CLR4_4_1306306l9ujsbg7{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,4117,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(PropertyFileReaderTest.class);

    private static final String FILE_PATH
            = "org/europa/together/properties/properties-test-classpath.properties";
    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + FILE_PATH;

    @Autowired
    private PropertyReader propertyReader;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_1306306l9ujsbg7.R.inc(3894);
        __CLR4_4_1306306l9ujsbg7.R.inc(3895);Assumptions.assumeTrue(true);

        __CLR4_4_1306306l9ujsbg7.R.inc(3896);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_1306306l9ujsbg7.R.inc(3897);
        __CLR4_4_1306306l9ujsbg7.R.inc(3898);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_1306306l9ujsbg7.R.inc(3899);
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_1306306l9ujsbg7.R.inc(3900);
        __CLR4_4_1306306l9ujsbg7.R.inc(3901);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3902);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x30e();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3902,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x30e(){try{__CLR4_4_1306306l9ujsbg7.R.inc(3902);
        __CLR4_4_1306306l9ujsbg7.R.inc(3903);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3904);assertThat(PropertyFileReader.class, hasValidBeanConstructor());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void addPropertyList() {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3905);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qphgx130h();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.addPropertyList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3905,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qphgx130h(){try{__CLR4_4_1306306l9ujsbg7.R.inc(3905);
        __CLR4_4_1306306l9ujsbg7.R.inc(3906);LOGGER.log("TEST CASE: addPropertyList", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3907);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3908);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(3909);Map<String, String> resource = new HashMap<>();
        __CLR4_4_1306306l9ujsbg7.R.inc(3910);resource.put("1", "1");
        __CLR4_4_1306306l9ujsbg7.R.inc(3911);resource.put("2", "1");
        __CLR4_4_1306306l9ujsbg7.R.inc(3912);resource.put("3", "1");

        __CLR4_4_1306306l9ujsbg7.R.inc(3913);propertyReader.addPropertyList(resource);
        __CLR4_4_1306306l9ujsbg7.R.inc(3914);assertEquals(3, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failAddEmptyPropertyList() {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3915);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1agtc5830r();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failAddEmptyPropertyList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3915,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1agtc5830r(){try{__CLR4_4_1306306l9ujsbg7.R.inc(3915);
        __CLR4_4_1306306l9ujsbg7.R.inc(3916);LOGGER.log("TEST CASE: failAddEmptyPropertyList", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3917);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3918);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(3919);Map<String, String> resource_01 = new HashMap<>();
        __CLR4_4_1306306l9ujsbg7.R.inc(3920);resource_01.put("1", "1");
        __CLR4_4_1306306l9ujsbg7.R.inc(3921);resource_01.put("2", "1");

        __CLR4_4_1306306l9ujsbg7.R.inc(3922);Map<String, String> resource_02 = new HashMap<>();

        __CLR4_4_1306306l9ujsbg7.R.inc(3923);assertTrue(propertyReader.addPropertyList(resource_01));
        __CLR4_4_1306306l9ujsbg7.R.inc(3924);assertFalse(propertyReader.addPropertyList(resource_02));

        __CLR4_4_1306306l9ujsbg7.R.inc(3925);assertEquals(2, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void overwriteAddPropertyList() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3926);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kxdkz4312();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.overwriteAddPropertyList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3926,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kxdkz4312() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3926);
        __CLR4_4_1306306l9ujsbg7.R.inc(3927);LOGGER.log("TEST CASE: overwriteAddPropertyList", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3928);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3929);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(3930);Map<String, String> resource = new HashMap<>();
        __CLR4_4_1306306l9ujsbg7.R.inc(3931);resource.put("1", "1");
        __CLR4_4_1306306l9ujsbg7.R.inc(3932);resource.put("2", "1");
        __CLR4_4_1306306l9ujsbg7.R.inc(3933);resource.put("3", "1");

        __CLR4_4_1306306l9ujsbg7.R.inc(3934);propertyReader.addPropertyList(resource);
        __CLR4_4_1306306l9ujsbg7.R.inc(3935);assertEquals(3, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(3936);resource.put("3", "8");
        __CLR4_4_1306306l9ujsbg7.R.inc(3937);propertyReader.addPropertyList(resource);

        __CLR4_4_1306306l9ujsbg7.R.inc(3938);assertEquals(3, propertyReader.count());
        __CLR4_4_1306306l9ujsbg7.R.inc(3939);assertEquals("8", propertyReader.getPropertyAsString("3"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void appendPropertiesFromExternalFile() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3940);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1nic0g531g();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.appendPropertiesFromExternalFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3940,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1nic0g531g() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3940);
        __CLR4_4_1306306l9ujsbg7.R.inc(3941);LOGGER.log("TEST CASE: appendPropertiesFromExternalFile", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3942);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3943);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(3944);propertyReader.appendPropertiesFromFile(DIRECTORY);
        __CLR4_4_1306306l9ujsbg7.R.inc(3945);assertEquals(35, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failAppendPropertiesFromExternalFile() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3946);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kp09fn31m();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failAppendPropertiesFromExternalFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3946,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kp09fn31m() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3946);
        __CLR4_4_1306306l9ujsbg7.R.inc(3947);LOGGER.log("TEST CASE: failAppendPropertiesFromExternalFile", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3948);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3949);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3950);propertyReader.appendPropertiesFromFile("NotExist");
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void appendPropertiesFromClasspath() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3951);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19ldx2l31r();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.appendPropertiesFromClasspath",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3951,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19ldx2l31r() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3951);
        __CLR4_4_1306306l9ujsbg7.R.inc(3952);LOGGER.log("TEST CASE: appendPropertiesFromClasspath", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3953);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3954);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(3955);propertyReader.appendPropertiesFromClasspath(FILE_PATH);
        __CLR4_4_1306306l9ujsbg7.R.inc(3956);assertEquals(35, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void fileAppendPropertiesFromClasspath() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3957);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qy6a5r31x();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.fileAppendPropertiesFromClasspath",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3957,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qy6a5r31x() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3957);
        __CLR4_4_1306306l9ujsbg7.R.inc(3958);LOGGER.log("TEST CASE: fileAppendPropertiesFromClasspath", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3959);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3960);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3961);propertyReader.appendPropertiesFromClasspath("NotExist");
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void getPropertyAsBoolean() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3962);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1n91njm322();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.getPropertyAsBoolean",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3962,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1n91njm322() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3962);
        __CLR4_4_1306306l9ujsbg7.R.inc(3963);LOGGER.log("TEST CASE: getPropertyAsBoolean", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3964);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3965);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(3966);assertTrue(propertyReader.getPropertyAsBoolean("test.type.boolean.01"));
        __CLR4_4_1306306l9ujsbg7.R.inc(3967);assertFalse(propertyReader.getPropertyAsBoolean("test.type.boolean.02"));
        __CLR4_4_1306306l9ujsbg7.R.inc(3968);assertTrue(propertyReader.getPropertyAsBoolean("test.type.boolean.03"));
        __CLR4_4_1306306l9ujsbg7.R.inc(3969);assertFalse(propertyReader.getPropertyAsBoolean("test.type.boolean.04"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failGetPropertyAsBoolean() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3970);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17zfh1s32a();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failGetPropertyAsBoolean",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3970,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17zfh1s32a() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3970);
        __CLR4_4_1306306l9ujsbg7.R.inc(3971);LOGGER.log("TEST CASE: failGetPropertyAsBoolean", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3972);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3973);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(3974);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3975);assertNull(propertyReader.getPropertyAsBoolean("test.type.boolean.00"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(3976);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3977);assertNull(propertyReader.getPropertyAsBoolean("test.type.boolean.5"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(3978);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3979);assertNull(propertyReader.getPropertyAsBoolean("test.type.boolean.06"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(3980);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3981);assertNull(propertyReader.getPropertyAsBoolean("boolean"));
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void getPropertyAsInt() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3982);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rgtk9l32m();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.getPropertyAsInt",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3982,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rgtk9l32m() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3982);
        __CLR4_4_1306306l9ujsbg7.R.inc(3983);LOGGER.log("TEST CASE: getPropertyAsInt", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3984);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3985);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(3986);assertEquals(Integer.valueOf(-1), propertyReader.getPropertyAsInt("test.type.int.01"));
        __CLR4_4_1306306l9ujsbg7.R.inc(3987);assertEquals(Integer.valueOf(0), propertyReader.getPropertyAsInt("test.type.int.02"));
        __CLR4_4_1306306l9ujsbg7.R.inc(3988);assertEquals(Integer.valueOf(1), propertyReader.getPropertyAsInt("test.type.int.03"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failGetPropertyAsInt() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),3989);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16348fd32t();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failGetPropertyAsInt",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3989,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16348fd32t() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(3989);
        __CLR4_4_1306306l9ujsbg7.R.inc(3990);LOGGER.log("TEST CASE: failGetPropertyAsInt", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(3991);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(3992);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(3993);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3994);assertNull(propertyReader.getPropertyAsInt("test.type.int.00"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(3995);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3996);assertNull(propertyReader.getPropertyAsInt("test.type.int.04"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(3997);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(3998);assertNull(propertyReader.getPropertyAsInt("test.type.int.05"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(3999);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4000);assertNull(propertyReader.getPropertyAsInt("test.type.int.06"));
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(4001);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4002);assertNull(propertyReader.getPropertyAsInt("integer"));
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void getPropertyAsString() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4003);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1am74r9337();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.getPropertyAsString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4003,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1am74r9337() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4003);
        __CLR4_4_1306306l9ujsbg7.R.inc(4004);LOGGER.log("TEST CASE: getPropertyAsString", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4005);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4006);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4007);assertEquals("", propertyReader.getPropertyAsString("test.type.string.00"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4008);assertEquals("string", propertyReader.getPropertyAsString("test.type.string.01"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4009);assertEquals("1", propertyReader.getPropertyAsString("test.type.string.02"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4010);assertEquals("@_001_string", propertyReader.getPropertyAsString("test.type.string.03"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failGetPropertyAsString() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4011);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1pnc51z33f();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failGetPropertyAsString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4011,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1pnc51z33f() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4011);
        __CLR4_4_1306306l9ujsbg7.R.inc(4012);LOGGER.log("TEST CASE: failGetPropertyAsString", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4013);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4014);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4015);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4016);assertNull(propertyReader.getPropertyAsString("string"));
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void getPropertyAsFloat() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4017);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1gp9srq33l();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.getPropertyAsFloat",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4017,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1gp9srq33l() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4017);
        __CLR4_4_1306306l9ujsbg7.R.inc(4018);LOGGER.log("TEST CASE: getPropertyAsFloat", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4019);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4020);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4021);assertEquals(Float.valueOf(0), propertyReader.getPropertyAsFloat("test.type.float.01"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4022);assertEquals(Float.valueOf(0), propertyReader.getPropertyAsFloat("test.type.float.02"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4023);assertEquals(Float.valueOf("-1.123"), propertyReader.getPropertyAsFloat("test.type.float.03"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4024);assertEquals(Float.valueOf("345.21"), propertyReader.getPropertyAsFloat("test.type.float.04"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4025);assertEquals(Float.valueOf("13E12"), propertyReader.getPropertyAsFloat("test.type.float.05"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4026);assertEquals(Float.valueOf("-8E5"), propertyReader.getPropertyAsFloat("test.type.float.06"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4027);assertEquals(Float.valueOf("-8.012E7"), propertyReader.getPropertyAsFloat("test.type.float.07"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failGetPropertyAsFloat() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4028);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1jh7rok33w();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failGetPropertyAsFloat",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4028,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1jh7rok33w() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4028);
        __CLR4_4_1306306l9ujsbg7.R.inc(4029);LOGGER.log("TEST CASE: failGetPropertyAsFloat", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4030);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4031);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4032);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4033);propertyReader.getPropertyAsFloat("test.type.float.00");
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(4034);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4035);propertyReader.getPropertyAsFloat("test.type.float.08");
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(4036);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4037);propertyReader.getPropertyAsFloat("float");
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(4038);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4039);propertyReader.getPropertyAsFloat("float");
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void getPropertyAsDouble() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4040);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1m8fkid348();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.getPropertyAsDouble",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4040,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1m8fkid348() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4040);
        __CLR4_4_1306306l9ujsbg7.R.inc(4041);LOGGER.log("TEST CASE: getPropertyAsDouble", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4042);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4043);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4044);assertEquals(Double.valueOf(0), propertyReader.getPropertyAsDouble("test.type.double.01"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4045);assertEquals(Double.valueOf(13E12), propertyReader.getPropertyAsDouble("test.type.double.02"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4046);assertEquals(Double.valueOf(-8E5), propertyReader.getPropertyAsDouble("test.type.double.03"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4047);assertEquals(Double.valueOf(-8.012E7), propertyReader.getPropertyAsDouble("test.type.double.04"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4048);assertEquals(Double.valueOf(345.2132), propertyReader.getPropertyAsDouble("test.type.double.05"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failGetPropertyAsDouble() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4049);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xrjh6134h();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failGetPropertyAsDouble",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4049,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xrjh6134h() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4049);
        __CLR4_4_1306306l9ujsbg7.R.inc(4050);LOGGER.log("TEST CASE: failGetPropertyAsDouble", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4051);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4052);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4053);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4054);propertyReader.getPropertyAsDouble("test.type.double.00");
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(4055);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4056);propertyReader.getPropertyAsDouble("test.type.double.06");
        });
        __CLR4_4_1306306l9ujsbg7.R.inc(4057);assertThrows(Exception.class, () -> {
            __CLR4_4_1306306l9ujsbg7.R.inc(4058);propertyReader.getPropertyAsDouble("double");
        });
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void addProperty() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4059);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1sxtq8t34r();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.addProperty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4059,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1sxtq8t34r() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4059);
        __CLR4_4_1306306l9ujsbg7.R.inc(4060);LOGGER.log("TEST CASE: addProperty", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4061);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4062);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(4063);propertyReader.appendPropertiesFromClasspath(FILE_PATH);
        __CLR4_4_1306306l9ujsbg7.R.inc(4064);assertEquals(35, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(4065);assertTrue(propertyReader.addProperty("test", "testValue"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4066);assertEquals(36, propertyReader.count());
        __CLR4_4_1306306l9ujsbg7.R.inc(4067);assertEquals("testValue", propertyReader.getPropertyAsString("test"));
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failAddProperty() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4068);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1owcp9b350();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failAddProperty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4068,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1owcp9b350() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4068);
        __CLR4_4_1306306l9ujsbg7.R.inc(4069);LOGGER.log("TEST CASE: failAddProperty", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4070);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4071);assertEquals(0, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(4072);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4073);assertFalse(propertyReader.addProperty("test.type.string.00", "overwrite"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4074);assertEquals("", propertyReader.getPropertyAsString("test.type.string.00"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4075);assertEquals(35, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void removeProperty() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4076);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12h5m74358();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.removeProperty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4076,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12h5m74358() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4076);
        __CLR4_4_1306306l9ujsbg7.R.inc(4077);LOGGER.log("TEST CASE: removeProperty", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4078);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4079);propertyReader.appendPropertiesFromClasspath(FILE_PATH);
        __CLR4_4_1306306l9ujsbg7.R.inc(4080);assertEquals(35, propertyReader.count());

        __CLR4_4_1306306l9ujsbg7.R.inc(4081);assertFalse(propertyReader.removeProperty("propertyFile"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4082);assertTrue(propertyReader.removeProperty("test.type.double.02"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4083);assertEquals(34, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failRemoveProperty() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4084);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1gxfl3y35g();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failRemoveProperty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4084,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1gxfl3y35g() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4084);
        __CLR4_4_1306306l9ujsbg7.R.inc(4085);LOGGER.log("TEST CASE: failRemoveProperty", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4086);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4087);propertyReader.appendPropertiesFromClasspath(FILE_PATH);

        __CLR4_4_1306306l9ujsbg7.R.inc(4088);assertFalse(propertyReader.removeProperty("NotExist"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4089);assertEquals(35, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void updateProperty() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4090);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_179a0jp35m();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.updateProperty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4090,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_179a0jp35m() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4090);
        __CLR4_4_1306306l9ujsbg7.R.inc(4091);LOGGER.log("TEST CASE: updateProperty", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4092);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4093);propertyReader.addProperty("test_A", "Value_A");
        __CLR4_4_1306306l9ujsbg7.R.inc(4094);propertyReader.addProperty("test_B", "Value_B");

        __CLR4_4_1306306l9ujsbg7.R.inc(4095);assertTrue(propertyReader.updateProperty("test_A", "update_test_A"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4096);assertTrue(propertyReader.updateProperty("test_B", "update_test_B"));

        __CLR4_4_1306306l9ujsbg7.R.inc(4097);assertEquals("update_test_A", propertyReader.getPropertyAsString("test_A"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4098);assertEquals("update_test_B", propertyReader.getPropertyAsString("test_B"));

        __CLR4_4_1306306l9ujsbg7.R.inc(4099);assertEquals(2, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void failUpdateProperty() {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4100);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1lpjzgj35w();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.failUpdateProperty",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4100,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1lpjzgj35w(){try{__CLR4_4_1306306l9ujsbg7.R.inc(4100);
        __CLR4_4_1306306l9ujsbg7.R.inc(4101);LOGGER.log("TEST CASE: failUpdateProperty", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4102);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4103);propertyReader.addProperty("test_A", "Value_A");

        __CLR4_4_1306306l9ujsbg7.R.inc(4104);assertTrue(propertyReader.updateProperty("NotExist", "empty"));
        __CLR4_4_1306306l9ujsbg7.R.inc(4105);assertEquals(2, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void clearProperties() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4106);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1g0qs9z362();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.clearProperties",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4106,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1g0qs9z362() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4106);
        __CLR4_4_1306306l9ujsbg7.R.inc(4107);LOGGER.log("TEST CASE: clearProperties", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4108);propertyReader.appendPropertiesFromClasspath(FILE_PATH);
        __CLR4_4_1306306l9ujsbg7.R.inc(4109);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4110);assertEquals(0, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}

    @Test
    void getPropertyList() throws Exception {__CLR4_4_1306306l9ujsbg7.R.globalSliceStart(getClass().getName(),4111);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11fhk1c367();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1306306l9ujsbg7.R.rethrow($CLV_t2$);}finally{__CLR4_4_1306306l9ujsbg7.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.PropertyFileReaderTest.getPropertyList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4111,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11fhk1c367() throws Exception{try{__CLR4_4_1306306l9ujsbg7.R.inc(4111);
        __CLR4_4_1306306l9ujsbg7.R.inc(4112);LOGGER.log("TEST CASE: getPropertyList", LogLevel.DEBUG);

        __CLR4_4_1306306l9ujsbg7.R.inc(4113);propertyReader.clear();
        __CLR4_4_1306306l9ujsbg7.R.inc(4114);propertyReader.appendPropertiesFromClasspath(FILE_PATH);
        __CLR4_4_1306306l9ujsbg7.R.inc(4115);int listCount = propertyReader.getPropertyList().size();
        __CLR4_4_1306306l9ujsbg7.R.inc(4116);assertEquals(listCount, propertyReader.count());
    }finally{__CLR4_4_1306306l9ujsbg7.R.flushNeeded();}}
}
