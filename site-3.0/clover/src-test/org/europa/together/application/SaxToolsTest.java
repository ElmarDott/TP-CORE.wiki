/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.io.File;
import org.europa.together.business.Logger;
import org.europa.together.business.XmlTools;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.FileUtils;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class SaxToolsTest {static class __CLR4_4_136d36dl9ujsbgm{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,4320,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(SaxToolsTest.class);

    private static final String FILE_PATH
            = "org/europa/together/xml";
    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/" + FILE_PATH;

    private static final File DTD
            = new File(Constraints.SYSTEM_APP_DIR + "/simple.dtd");
    private static final File SCHEMA
            = new File(Constraints.SYSTEM_APP_DIR + "/simple.xsd");

    @Autowired
    private XmlTools xmlTools;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_136d36dl9ujsbgm.R.inc(4117);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4118);try {
            __CLR4_4_136d36dl9ujsbgm.R.inc(4119);FileUtils.copyFile(new File(DIRECTORY + "/simple.dtd"), DTD);
            __CLR4_4_136d36dl9ujsbgm.R.inc(4120);FileUtils.copyFile(new File(DIRECTORY + "/simple.xsd"), SCHEMA);
        } catch (Exception ex) {
            __CLR4_4_136d36dl9ujsbgm.R.inc(4121);LOGGER.catchException(ex);
            __CLR4_4_136d36dl9ujsbgm.R.inc(4122);Assumptions.assumeTrue(false);
        }

        __CLR4_4_136d36dl9ujsbgm.R.inc(4123);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_136d36dl9ujsbgm.R.inc(4124);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4125);if ((((DTD.exists())&&(__CLR4_4_136d36dl9ujsbgm.R.iget(4126)!=0|true))||(__CLR4_4_136d36dl9ujsbgm.R.iget(4127)==0&false))) {{
            __CLR4_4_136d36dl9ujsbgm.R.inc(4128);DTD.delete();
        }
        }__CLR4_4_136d36dl9ujsbgm.R.inc(4129);if ((((SCHEMA.exists())&&(__CLR4_4_136d36dl9ujsbgm.R.iget(4130)!=0|true))||(__CLR4_4_136d36dl9ujsbgm.R.iget(4131)==0&false))) {{
            __CLR4_4_136d36dl9ujsbgm.R.inc(4132);SCHEMA.delete();
        }

        }__CLR4_4_136d36dl9ujsbgm.R.inc(4133);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_136d36dl9ujsbgm.R.inc(4134);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_136d36dl9ujsbgm.R.inc(4135);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4136);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4137);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x36x();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4137,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x36x(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4137);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4138);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4139);assertThat(SaxTools.class, hasValidBeanConstructor());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void parseXmlString() throws Exception {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4140);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1gsz83o370();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.parseXmlString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4140,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1gsz83o370() throws Exception{try{__CLR4_4_136d36dl9ujsbgm.R.inc(4140);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4141);LOGGER.log("TEST CASE: parseXmlString", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4142);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4143);String xml = FileUtils.readFileStream(new File(DIRECTORY + "/test_wellformed.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4144);String output = xmlTools.parseXmlString(xml);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4145);String compare = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "\n"
                + "<root xmlns=\"http://www.w3.org/1999/xhtml\" xml:lang=\"en\" lang=\"en\">\n"
                + "\n"
                + "    <!-- COMMENT -->\n"
                + "    <![CDATA[cdata element content]]>\n"
                + "\n"
                + "    <node>\n"
                + "        <child>child 1</child>\n"
                + "        <child>child 2</child>\n"
                + "        <child>child 2</child>\n"
                + "    </node>\n"
                + "\n"
                + "    <attribute value=\"attribute a\">attribute node</attribute>\n"
                + "\n"
                + "    <emptyTag />\n"
                + "\n"
                + "    <char>\n"
                + "        <escape>&#0060;</escape>\n"
                + "        <escape>&#0062;</escape>\n"
                + "        <escape>&#0039;</escape>\n"
                + "        <escape>&#0034;</escape>\n"
                + "    </char>\n"
                + "</root>\n";

        __CLR4_4_136d36dl9ujsbgm.R.inc(4146);assertNotNull(output);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4147);assertEquals(compare, output);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failParseXmlString() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4148);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12cp96u378();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failParseXmlString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4148,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12cp96u378(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4148);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4149);LOGGER.log("TEST CASE: failParseXmlString", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4150);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4151);assertNull(xmlTools.parseXmlString(null));
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void parseXmlFile() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4152);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1waz5q137c();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.parseXmlFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4152,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1waz5q137c(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4152);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4153);LOGGER.log("TEST CASE: parseXmlFile", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4154);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4155);String output = xmlTools.parseXmlFile(new File(DIRECTORY + "/test_wellformed.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4156);String compare = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "\n"
                + "<root xmlns=\"http://www.w3.org/1999/xhtml\" xml:lang=\"en\" lang=\"en\">\n"
                + "\n"
                + "    <!-- COMMENT -->\n"
                + "    <![CDATA[cdata element content]]>\n"
                + "\n"
                + "    <node>\n"
                + "        <child>child 1</child>\n"
                + "        <child>child 2</child>\n"
                + "        <child>child 2</child>\n"
                + "    </node>\n"
                + "\n"
                + "    <attribute value=\"attribute a\">attribute node</attribute>\n"
                + "\n"
                + "    <emptyTag />\n"
                + "\n"
                + "    <char>\n"
                + "        <escape>&#0060;</escape>\n"
                + "        <escape>&#0062;</escape>\n"
                + "        <escape>&#0039;</escape>\n"
                + "        <escape>&#0034;</escape>\n"
                + "    </char>\n"
                + "</root>\n";

        __CLR4_4_136d36dl9ujsbgm.R.inc(4157);assertNotNull(output);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4158);assertEquals(compare, output);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failParsingXmlFile() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4159);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qf6fyg37j();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failParsingXmlFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4159,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qf6fyg37j(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4159);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4160);LOGGER.log("TEST CASE: failParseXmlFile", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4161);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4162);assertNull(xmlTools.parseXmlFile(null));
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void isWellFormed() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4163);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1c11q4i37n();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.isWellFormed",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4163,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1c11q4i37n(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4163);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4164);LOGGER.log("TEST CASE: isWellFormed", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4165);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4166);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_wellformed.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4167);assertTrue(xmlTools.isWellFormed());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void isNotWellFormed() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4168);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1knvf9d37s();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.isNotWellFormed",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4168,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1knvf9d37s(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4168);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4169);LOGGER.log("TEST CASE: isNotWellFormed", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4170);xmlTools = new SaxTools();

        __CLR4_4_136d36dl9ujsbgm.R.inc(4171);LOGGER.log("Case Sensitive call", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4172);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_non_wellformed_01.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4173);assertFalse(xmlTools.isWellFormed());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4174);LOGGER.log("Missing close TAG call", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4175);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_non_wellformed_02.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4176);assertFalse(xmlTools.isWellFormed());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4177);LOGGER.log("Mixted TAG order call", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4178);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_non_wellformed_03.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4179);assertFalse(xmlTools.isWellFormed());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4180);LOGGER.log("no ROOT Element call", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4181);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_non_wellformed_04.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4182);assertFalse(xmlTools.isWellFormed());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4183);LOGGER.log("character escape failure call", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4184);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_non_wellformed_05.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4185);assertFalse(xmlTools.isWellFormed());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failPrettyPrint() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4186);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1e6n7k038a();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failPrettyPrint",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4186,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1e6n7k038a(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4186);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4187);LOGGER.log("TEST CASE: failPrettyPrint", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4188);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4189);xmlTools.parseXmlFile(null);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4190);assertNull(xmlTools.prettyPrintXml());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
//    @Disabled
    void prettyPrintXml() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4191);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13ytm2v38f();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.prettyPrintXml",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4191,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13ytm2v38f(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4191);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4192);LOGGER.log("TEST CASE: prettyPrint", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4193);String reference = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "\n"
                + "<!DOCTYPE EmployeeInfo SYSTEM \"simple.dtd\">\n"
                + "<!-- THIs Is AN XML COMMENT -->\n"
                + "<EmployeeInfo xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" \n"
                + "              xmlns:e=\"http://www.sample.com/EmployeeInfo\" \n"
                + "              xsi:schemaLocation=\"http://www.sample.com/EmployeeInfo simple.xsd\">\n"
                + "    <!-- THIs Is AN XML COMMENT -->\n"
                + "    <![CDATA[some stuff]]>\n"
                + "    <Employee EmployeeNumber=\"1\">\n"
                + "        <!-- THIs Is AN XML COMMENT -->\n"
                + "        <Name>Masashi Okamura</Name>\n"
                + "        <Department>Design Department</Department>\n"
                + "        <Telephone>03-1452-4567</Telephone>\n"
                + "        <Email>okamura@xmltr.co.jp\n"
                + "            <!-- THIs Is AN XML COMMENT --></Email>\n"
                + "        <Email>okamura@xmltr.co.jp</Email>\n"
                + "        <XXX>\n"
                + "            <ABC>03-1452-4567</ABC>\n"
                + "            <!-- THIs Is AN XML COMMENT -->\n"
                + "        </XXX>\n"
                + "    </Employee>\n"
                + "</EmployeeInfo>\n";

        __CLR4_4_136d36dl9ujsbgm.R.inc(4194);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4195);String input = xmlTools.parseXmlFile(new File(DIRECTORY + "/test_pretty_print_01.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4196);String output = xmlTools.prettyPrintXml();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4197);assertNotEquals(input, output);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4198);assertEquals(reference, output);
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void prettyPrintXmlInlineDtd() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4199);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15pg70e38n();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.prettyPrintXmlInlineDtd",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4199,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15pg70e38n(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4199);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4200);LOGGER.log("TEST CASE: prettyPrintXmlInlineDtd", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4201);try {
            __CLR4_4_136d36dl9ujsbgm.R.inc(4202);xmlTools = new SaxTools();
            __CLR4_4_136d36dl9ujsbgm.R.inc(4203);String input = xmlTools.parseXmlFile(new File(DIRECTORY + "/test_pretty_print_02.xml"));
            __CLR4_4_136d36dl9ujsbgm.R.inc(4204);assertTrue(xmlTools.isWellFormed());

            __CLR4_4_136d36dl9ujsbgm.R.inc(4205);String output = xmlTools.prettyPrintXml();
            __CLR4_4_136d36dl9ujsbgm.R.inc(4206);String reference = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                    + "\n"
                    + "<!DOCTYPE EmployeeInfo [\n"
                    + "    <!ELEMENT EmployeeInfo (Employee)*>\n"
                    + "    <!ELEMENT Employee (Name,Department,Telephone,Email)>\n"
                    + "    <!ELEMENT Name (#PCDATA)>\n"
                    + "    <!ELEMENT Department (#PCDATA)>\n"
                    + "    <!ELEMENT Telephone (#PCDATA)>\n"
                    + "    <!ELEMENT Email (#PCDATA)>\n"
                    + "    <!ATTLIST Employee EmployeeNumber CDATA #REQUIRED>\n"
                    + "]>\n"
                    + "<EmployeeInfo>\n"
                    + "    <![CDATA[some stuff]]>\n"
                    + "    <Employee EmployeeNumber=\"105\">\n"
                    + "        <Name>Masashi Okamura</Name>\n"
                    + "        <Department>Design Department</Department>\n"
                    + "        <Telephone>03-1452-4567</Telephone>\n"
                    + "        <Email>okamura@xmltr.co.jp</Email>\n"
                    + "    </Employee>\n"
                    + "    <!-- THIs Is AN XML COMMENT -->\n"
                    + "</EmployeeInfo>\n";

            __CLR4_4_136d36dl9ujsbgm.R.inc(4207);assertNotEquals(input, output);
            __CLR4_4_136d36dl9ujsbgm.R.inc(4208);assertEquals(reference, output);

        } catch (Exception ex) {
            __CLR4_4_136d36dl9ujsbgm.R.inc(4209);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void writeXmlToFile() throws Exception {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4210);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1x3mpjq38y();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.writeXmlToFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4210,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1x3mpjq38y() throws Exception{try{__CLR4_4_136d36dl9ujsbgm.R.inc(4210);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4211);LOGGER.log("TEST CASE: writeXmlToFile", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4212);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4213);String newFilePath = DIRECTORY + "/new_xml_file.xml";
        __CLR4_4_136d36dl9ujsbgm.R.inc(4214);String xmlFileContent = xmlTools.parseXmlFile(new File(DIRECTORY + "/test_wellformed.xml"));

        __CLR4_4_136d36dl9ujsbgm.R.inc(4215);xmlTools.writeXmlToFile(xmlFileContent, newFilePath);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4216);File file = new File(newFilePath);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4217);assertTrue(file.exists());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4218);file.delete();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4219);assertFalse(file.exists());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failWriteXmlToFile() throws Exception {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4220);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1nh7dik398();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failWriteXmlToFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4220,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1nh7dik398() throws Exception{try{__CLR4_4_136d36dl9ujsbgm.R.inc(4220);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4221);LOGGER.log("TEST CASE: failWriteXmlToFile", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4222);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4223);assertThrows(Exception.class, () -> {
            __CLR4_4_136d36dl9ujsbgm.R.inc(4224);xmlTools.writeXmlToFile("", null);
        });
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void noGrammar() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4225);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1v0u0gj39d();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.noGrammar",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4225,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1v0u0gj39d(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4225);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4226);LOGGER.log("TEST CASE: noGrammar", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4227);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4228);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_no_grammar.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4229);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4230);assertFalse(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failValidation() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4231);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1et2ba639j();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failValidation",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4231,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1et2ba639j(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4231);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4232);LOGGER.log("TEST CASE: failValidation", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4233);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4234);xmlTools.parseXmlFile(new File(""));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4235);assertFalse(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4236);assertFalse(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void validInternalDtd() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4237);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a3ki5a39p();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.validInternalDtd",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4237,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a3ki5a39p(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4237);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4238);LOGGER.log("TEST CASE: validInternalDtd", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4239);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4240);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_dtd_valid_internal.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4241);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4242);assertTrue(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void invalidDtd() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4243);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14rejno39v();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.invalidDtd",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4243,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14rejno39v(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4243);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4244);LOGGER.log("TEST CASE: invalidDtd", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4245);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4246);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_dtd_invalid.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4247);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4248);assertFalse(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void vValidDtd() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4249);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1pq4ndh3a1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.vValidDtd",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4249,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1pq4ndh3a1(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4249);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4250);LOGGER.log("TEST CASE: invalidDtd", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4251);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4252);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_dtd_valid.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4253);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4254);assertTrue(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failSetSchema() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4255);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16bysl03a7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failSetSchema",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4255,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16bysl03a7(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4255);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4256);LOGGER.log("TEST CASE: failSetSchema", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4257);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4258);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_schema_valid.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4259);assertTrue(xmlTools.isWellFormed());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4260);LOGGER.log("CASE 1: NULL", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4261);xmlTools.setSchemaFile(null);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4262);assertFalse(xmlTools.hasExternalSchemaFile());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4263);LOGGER.log("CASE 2: Schema File not exist", LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4264);xmlTools.setSchemaFile(new File(DIRECTORY + "/no_schema.xsd"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4265);assertFalse(xmlTools.hasExternalSchemaFile());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void setSchema() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4266);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1y90fii3ai();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.setSchema",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4266,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1y90fii3ai(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4266);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4267);LOGGER.log("TEST CASE: setSchema", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4268);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4269);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_schema_valid.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4270);assertFalse(xmlTools.hasExternalSchemaFile());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4271);xmlTools.setSchemaFile(new File(DIRECTORY + "/simple.xsd"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4272);assertTrue(xmlTools.hasExternalSchemaFile());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4273);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4274);assertTrue(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void resetExternalSchemaFile() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4275);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1j9lfk23ar();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.resetExternalSchemaFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4275,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1j9lfk23ar(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4275);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4276);LOGGER.log("TEST CASE: resetExternalSchemaFile", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4277);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4278);assertFalse(xmlTools.hasExternalSchemaFile());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4279);xmlTools.setSchemaFile(new File(DIRECTORY + "/simple.xsd"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4280);assertTrue(xmlTools.hasExternalSchemaFile());

        __CLR4_4_136d36dl9ujsbgm.R.inc(4281);xmlTools.resetExternalSchema();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4282);assertFalse(xmlTools.hasExternalSchemaFile());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void invalidSchema() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4283);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1t6fkxr3az();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.invalidSchema",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4283,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1t6fkxr3az(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4283);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4284);LOGGER.log("TEST CASE: invalidSchema", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4285);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4286);xmlTools.parseXmlFile(new File(DIRECTORY + "/test_schema_invalid.xml"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4287);xmlTools.setSchemaFile(new File(DIRECTORY + "/simple.xsd"));
        __CLR4_4_136d36dl9ujsbgm.R.inc(4288);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4289);assertFalse(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void validSchemaByWebResorce() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4290);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1czatbg3b6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.validSchemaByWebResorce",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4290,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1czatbg3b6(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4290);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4291);LOGGER.log("TEST CASE: validSchemaByWebResorce", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4292);xmlTools = new SaxTools();
        //check spring config
        __CLR4_4_136d36dl9ujsbgm.R.inc(4293);String xmlFile = Constraints.SYSTEM_APP_DIR
                + "/target/test-classes/org/europa/together/xml/spring.xml";
        __CLR4_4_136d36dl9ujsbgm.R.inc(4294);xmlTools.parseXmlFile(new File(xmlFile));

        __CLR4_4_136d36dl9ujsbgm.R.inc(4295);xmlTools.prettyPrintXml();

        __CLR4_4_136d36dl9ujsbgm.R.inc(4296);assertTrue(xmlTools.isWellFormed());
        __CLR4_4_136d36dl9ujsbgm.R.inc(4297);assertTrue(xmlTools.isValid());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void xsltTransformation() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4298);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hp98j73be();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.xsltTransformation",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4298,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hp98j73be(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4298);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4299);LOGGER.log("TEST CASE: xsltTransformation", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4300);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4301);String xml = DIRECTORY + "/xml_datasource.xml";
        __CLR4_4_136d36dl9ujsbgm.R.inc(4302);String xslt = DIRECTORY + "/template.xslt";
        __CLR4_4_136d36dl9ujsbgm.R.inc(4303);String transformed = xmlTools.transformXslt(new File(xml), new File(xslt));

        //fix problems with whitespace - just to see if the transformation works well
        __CLR4_4_136d36dl9ujsbgm.R.inc(4304);String out = xmlTools.shrinkContent(transformed);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4305);LOGGER.log(">>> XSLT; \n " + out, LogLevel.DEBUG);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4306);assertEquals(857, out.length());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void failTransformation() {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4307);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1btl9ea3bn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.failTransformation",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4307,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1btl9ea3bn(){try{__CLR4_4_136d36dl9ujsbgm.R.inc(4307);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4308);LOGGER.log("TEST CASE: failXsltTransformation", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4309);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4310);assertEquals("", xmlTools.transformXslt(null, null));
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}

    @Test
    void shrinkXml() throws Exception {__CLR4_4_136d36dl9ujsbgm.R.globalSliceStart(getClass().getName(),4311);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_122ky7f3br();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_136d36dl9ujsbgm.R.rethrow($CLV_t2$);}finally{__CLR4_4_136d36dl9ujsbgm.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.SaxToolsTest.shrinkXml",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4311,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_122ky7f3br() throws Exception{try{__CLR4_4_136d36dl9ujsbgm.R.inc(4311);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4312);LOGGER.log("TEST CASE: shrinkXml", LogLevel.DEBUG);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4313);String file = Constraints.SYSTEM_APP_DIR
                + "/target/test-classes/org/europa/together/xml/shrink.xml";
        __CLR4_4_136d36dl9ujsbgm.R.inc(4314);String orgin = FileUtils.readFileStream(new File(file));

        __CLR4_4_136d36dl9ujsbgm.R.inc(4315);xmlTools = new SaxTools();
        __CLR4_4_136d36dl9ujsbgm.R.inc(4316);String transform = xmlTools.shrinkContent(orgin);

        __CLR4_4_136d36dl9ujsbgm.R.inc(4317);assertNotEquals(orgin, transform);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4318);xmlTools.parseXmlString(transform);
        __CLR4_4_136d36dl9ujsbgm.R.inc(4319);assertTrue(xmlTools.isWellFormed());
    }finally{__CLR4_4_136d36dl9ujsbgm.R.flushNeeded();}}
}
