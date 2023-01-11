/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import com.lowagie.text.pdf.PdfReader;
import java.io.File;
import org.europa.together.application.internal.PdfDocument;
import org.europa.together.business.Logger;
import org.europa.together.business.PdfRenderer;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.StringUtils;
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
public class OpenPdfRendererTest {static class __CLR4_4_12yg2ygl9ujsbfu{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,3892,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(OpenPdfRendererTest.class);
    private static final String FILE_PATH = "org/europa/together/pdf";
    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/";

    @Autowired
    private PdfRenderer pdf;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3832);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3833);Assumptions.assumeTrue(true);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3834);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3835);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3836);LOGGER.log("TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3837);
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3838);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3839);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3840);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x2yo();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3840,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x2yo(){try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3840);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3841);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3842);assertThat(OpenPdfRenderer.class, hasValidBeanConstructor());
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3843);assertThat(OpenPdfRenderer.class, hasValidGettersAndSetters());
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void loadPdf() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3844);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tjwbub2ys();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.loadPdf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3844,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tjwbub2ys() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3844);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3845);LOGGER.log("TEST CASE: loadPdf", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3846);File file = new File(DIRECTORY + FILE_PATH + "/document.pdf");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3847);PdfReader document = pdf.loadDocument(file);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3848);assertEquals(5, document.getNumberOfPages());
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void failLoadPdf() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3849);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ij75u32yx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.failLoadPdf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3849,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ij75u32yx() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3849);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3850);LOGGER.log("TEST CASE: failLoadPdf", LogLevel.DEBUG);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3851);assertThrows(Exception.class, () -> {
            __CLR4_4_12yg2ygl9ujsbfu.R.inc(3852);pdf.loadDocument(null);
        });
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void loadAndWritePdf() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3853);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fmr1px2z1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.loadAndWritePdf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3853,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fmr1px2z1() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3853);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3854);LOGGER.log("TEST CASE: loadAndWritePdf", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3855);File file = new File(DIRECTORY + FILE_PATH + "/document.pdf");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3856);PdfDocument document = pdf.loadDocument(file);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3857);String out = DIRECTORY + FILE_PATH + "/copy.pdf";
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3858);pdf.writeDocument(document, out);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3859);assertEquals(true, new File(out).exists());
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void failWritePdf() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3860);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14484jc2z8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.failWritePdf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3860,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14484jc2z8() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3860);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3861);LOGGER.log("TEST CASE: failWritePdf", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3862);assertThrows(Exception.class, () -> {
            __CLR4_4_12yg2ygl9ujsbfu.R.inc(3863);String out = DIRECTORY + FILE_PATH + "/fail.pdf";
            __CLR4_4_12yg2ygl9ujsbfu.R.inc(3864);pdf.writeDocument(pdf.loadDocument(null), null);
        });
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void removePages() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3865);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1j5a9k72zd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.removePages",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3865,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1j5a9k72zd() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3865);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3866);LOGGER.log("TEST CASE: removePages", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3867);File file = new File(DIRECTORY + FILE_PATH + "/document.pdf");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3868);PdfDocument document = pdf.loadDocument(file);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3869);assertEquals(5, document.getNumberOfPages());

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3870);PdfDocument reduced = pdf.removePage(document, 1, 3, 5);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3871);String out = DIRECTORY + FILE_PATH + "/reduced.pdf";
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3872);pdf.writeDocument(reduced, out);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3873);assertEquals(2, reduced.getNumberOfPages());
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void failRemovePages() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3874);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1f3t8kp2zm();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.failRemovePages",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3874,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1f3t8kp2zm() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3874);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3875);LOGGER.log("TEST CASE: failRemovePages", LogLevel.DEBUG);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3876);assertThrows(Exception.class, () -> {
            __CLR4_4_12yg2ygl9ujsbfu.R.inc(3877);pdf.removePage(pdf.loadDocument(null), 1);
        });
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void failRenderHtmlToPdf() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3878);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16jzyzj2zq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.failRenderHtmlToPdf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3878,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16jzyzj2zq() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3878);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3879);LOGGER.log("TEST CASE: failRenderHtmlToPdf", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3880);assertThrows(Exception.class,
                () -> {
                    __CLR4_4_12yg2ygl9ujsbfu.R.inc(3881);pdf.renderDocumentFromHtml(
                            null, "no content");
                });
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

    @Test
    void simpleRenderHtmlToPdf() throws Exception {__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceStart(getClass().getName(),3882);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1z4ki172zu();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12yg2ygl9ujsbfu.R.rethrow($CLV_t2$);}finally{__CLR4_4_12yg2ygl9ujsbfu.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.OpenPdfRendererTest.simpleRenderHtmlToPdf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3882,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1z4ki172zu() throws Exception{try{__CLR4_4_12yg2ygl9ujsbfu.R.inc(3882);
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3883);LOGGER.log("TEST CASE: renderHtmlToPdf", LogLevel.DEBUG);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3884);String html = "<h1>My First PDF Document</h1 > <p>"
                + StringUtils.generateLoremIpsum(0) + "</p>";

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3885);pdf.setTitle("OpenPDF test document");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3886);pdf.setAuthor("Elmar Dott");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3887);pdf.setSubject("JUnit test");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3888);pdf.setKeywords("test, junit5, openPDF");
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3889);pdf.renderDocumentFromHtml(DIRECTORY + "test.pdf", html);

        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3890);assertTrue(new File(DIRECTORY + "test.pdf").exists());
        __CLR4_4_12yg2ygl9ujsbfu.R.inc(3891);assertNotEquals(0, new File(DIRECTORY + "test.pdf").length());
    }finally{__CLR4_4_12yg2ygl9ujsbfu.R.flushNeeded();}}

}
