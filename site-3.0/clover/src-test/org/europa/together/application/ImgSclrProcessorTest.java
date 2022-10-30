/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.awt.image.BufferedImage;
import java.io.File;
import org.europa.together.business.ImageProcessor;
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
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class ImgSclrProcessorTest {static class __CLR4_4_129l29ll9ujsbea{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,3134,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ImgSclrProcessorTest.class);

    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/org/europa/together/images/";

    @Autowired
    private ImageProcessor processor;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_129l29ll9ujsbea.R.inc(2937);
        __CLR4_4_129l29ll9ujsbea.R.inc(2938);Assumptions.assumeTrue(true);

        __CLR4_4_129l29ll9ujsbea.R.inc(2939);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_129l29ll9ujsbea.R.inc(2940);
        __CLR4_4_129l29ll9ujsbea.R.inc(2941);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_129l29ll9ujsbea.R.inc(2942);
        __CLR4_4_129l29ll9ujsbea.R.inc(2943);processor.clearImage();
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_129l29ll9ujsbea.R.inc(2944);
        __CLR4_4_129l29ll9ujsbea.R.inc(2945);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2946);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x29u();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2946,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x29u(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2946);
        __CLR4_4_129l29ll9ujsbea.R.inc(2947);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2948);assertThat(ImgSclrProcessor.class, hasValidBeanConstructor());
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void loadImageAsFile() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2949);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tkkpwq29x();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.loadImageAsFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2949,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tkkpwq29x(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2949);
        __CLR4_4_129l29ll9ujsbea.R.inc(2950);LOGGER.log("TEST CASE: loadImageAsFile", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2951);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2952);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void loadImageAsBufferedImage() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2953);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1f6j1x82a1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.loadImageAsBufferedImage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2953,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1f6j1x82a1(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2953);
        __CLR4_4_129l29ll9ujsbea.R.inc(2954);LOGGER.log("TEST CASE: loadImageAsBufferedImage", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2955);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2956);BufferedImage img = processor.getImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(2957);assertNotNull(img);
        __CLR4_4_129l29ll9ujsbea.R.inc(2958);assertTrue(processor.loadImage(img));
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failLoadImage() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2959);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_116jfuq2a7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failLoadImage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2959,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_116jfuq2a7(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2959);
        __CLR4_4_129l29ll9ujsbea.R.inc(2960);LOGGER.log("TEST CASE: failLoadImage", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2961);assertFalse(processor.loadImage(new File(DIRECTORY + "No_Image.gif")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2962);BufferedImage img = null;
        __CLR4_4_129l29ll9ujsbea.R.inc(2963);assertFalse(processor.loadImage(img));
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void saveImageAsJpg() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2964);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1v0db942ac();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.saveImageAsJpg",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2964,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1v0db942ac(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2964);
        __CLR4_4_129l29ll9ujsbea.R.inc(2965);LOGGER.log("TEST CASE: saveImageAsJpg", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2966);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2967);BufferedImage img = processor.getImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(2968);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(2969);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_save.jpg"),
                    ImageProcessor.FORMAT_JPG));
        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(2970);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void saveImageAsJpeg() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2971);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1jknjb52aj();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.saveImageAsJpeg",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2971,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1jknjb52aj(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2971);
        __CLR4_4_129l29ll9ujsbea.R.inc(2972);LOGGER.log("TEST CASE: saveImageAsJpeg", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2973);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2974);BufferedImage img = processor.getImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(2975);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(2976);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_save.jpeg"),
                    ImageProcessor.FORMAT_JPEG));
        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(2977);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void saveImageAsGif() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2978);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vsussl2aq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.saveImageAsGif",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2978,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vsussl2aq(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2978);
        __CLR4_4_129l29ll9ujsbea.R.inc(2979);LOGGER.log("TEST CASE: saveImageAsGif", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2980);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2981);BufferedImage img = processor.getImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(2982);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(2983);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_save.gif"),
                    ImageProcessor.FORMAT_GIF));
        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(2984);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void saveImageAsPng() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2985);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tsneyo2ax();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.saveImageAsPng",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2985,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tsneyo2ax(){try{__CLR4_4_129l29ll9ujsbea.R.inc(2985);
        __CLR4_4_129l29ll9ujsbea.R.inc(2986);LOGGER.log("TEST CASE: saveImageAsPng", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2987);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2988);BufferedImage img = processor.getImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(2989);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(2990);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_save.png"),
                    ImageProcessor.FORMAT_PNG));
        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(2991);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void saveImageWrongType() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2992);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1t03fqo2b4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.saveImageWrongType",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2992,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1t03fqo2b4() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(2992);
        __CLR4_4_129l29ll9ujsbea.R.inc(2993);LOGGER.log("TEST CASE: saveImageWrongType", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(2994);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(2995);BufferedImage img = processor.getImage();

        __CLR4_4_129l29ll9ujsbea.R.inc(2996);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(2997);processor.saveImage(img, new File(DIRECTORY + "image_fail_safe.png"), "bpm");
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failSaveImage() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),2998);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1bppqcn2ba();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failSaveImage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2998,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1bppqcn2ba() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(2998);
        __CLR4_4_129l29ll9ujsbea.R.inc(2999);LOGGER.log("TEST CASE: failSaveImage", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3000);assertFalse(processor.saveImage(null, null, "jpg"));
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void imageDimensions() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3001);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1it4a1b2bd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.imageDimensions",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3001,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1it4a1b2bd(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3001);
        __CLR4_4_129l29ll9ujsbea.R.inc(3002);LOGGER.log("TEST CASE: imageDimensions", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3003);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(3004);assertEquals(407, processor.getHeight());
        __CLR4_4_129l29ll9ujsbea.R.inc(3005);assertEquals(226, processor.getWidth());
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void calculateImageSize() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3006);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rhap8j2bi();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.calculateImageSize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3006,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rhap8j2bi(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3006);
        __CLR4_4_129l29ll9ujsbea.R.inc(3007);LOGGER.log("TEST CASE: calculateImageSize", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3008);assertEquals(0, processor.getImageSize(null));
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failCalculateImageSize() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3009);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1opcqbp2bl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failCalculateImageSize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3009,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1opcqbp2bl(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3009);
        __CLR4_4_129l29ll9ujsbea.R.inc(3010);LOGGER.log("TEST CASE: failCalculateImageSize", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3011);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(3012);BufferedImage img = processor.getImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(3013);assertEquals(367928, processor.getImageSize(img));
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void reset() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3014);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1r9f2ve2bq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.reset",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3014,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1r9f2ve2bq(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3014);
        __CLR4_4_129l29ll9ujsbea.R.inc(3015);LOGGER.log("TEST CASE: reset", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3016);assertFalse(processor.isImageSet());
        __CLR4_4_129l29ll9ujsbea.R.inc(3017);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(3018);assertTrue(processor.isImageSet());
        __CLR4_4_129l29ll9ujsbea.R.inc(3019);processor.clearImage();
        __CLR4_4_129l29ll9ujsbea.R.inc(3020);assertFalse(processor.isImageSet());
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void resizeImageReduce() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3021);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1t61ywk2bx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.resizeImageReduce",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3021,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1t61ywk2bx(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3021);
        __CLR4_4_129l29ll9ujsbea.R.inc(3022);LOGGER.log("TEST CASE: resizeImageReduce", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3023);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3024);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3025);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3026);BufferedImage img = processor.resize(50);
            __CLR4_4_129l29ll9ujsbea.R.inc(3027);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_resize_reduce.png"), ImageProcessor.FORMAT_PNG));

            __CLR4_4_129l29ll9ujsbea.R.inc(3028);processor.clearImage();
            __CLR4_4_129l29ll9ujsbea.R.inc(3029);processor.loadImage(new File(DIRECTORY + "image_resize_reduce.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3030);assertEquals(203, processor.getHeight());
            __CLR4_4_129l29ll9ujsbea.R.inc(3031);assertEquals(113, processor.getWidth());

        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3032);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void resizeImageNoEffect() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3033);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1dqbf282c9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.resizeImageNoEffect",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3033,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1dqbf282c9(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3033);
        __CLR4_4_129l29ll9ujsbea.R.inc(3034);LOGGER.log("TEST CASE: resizeImageNoEffect", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3035);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3036);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3037);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3038);BufferedImage img = processor.resize(100);
            __CLR4_4_129l29ll9ujsbea.R.inc(3039);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_resize_noEffect.png"), ImageProcessor.FORMAT_PNG));

            __CLR4_4_129l29ll9ujsbea.R.inc(3040);processor.clearImage();
            __CLR4_4_129l29ll9ujsbea.R.inc(3041);processor.loadImage(new File(DIRECTORY + "image_resize_noEffect.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3042);assertEquals(407, processor.getHeight());
            __CLR4_4_129l29ll9ujsbea.R.inc(3043);assertEquals(226, processor.getWidth());

        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3044);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void resizeImageInflate() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3045);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rxy9fr2cl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.resizeImageInflate",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3045,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rxy9fr2cl(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3045);
        __CLR4_4_129l29ll9ujsbea.R.inc(3046);LOGGER.log("TEST CASE: resizeImageInflate", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3047);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3048);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3049);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3050);BufferedImage img = processor.resize(150);
            __CLR4_4_129l29ll9ujsbea.R.inc(3051);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_resize_inflate.png"), ImageProcessor.FORMAT_PNG));

            __CLR4_4_129l29ll9ujsbea.R.inc(3052);processor.clearImage();
            __CLR4_4_129l29ll9ujsbea.R.inc(3053);processor.loadImage(new File(DIRECTORY + "image_resize_inflate.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3054);assertEquals(610, processor.getHeight());
            __CLR4_4_129l29ll9ujsbea.R.inc(3055);assertEquals(339, processor.getWidth());

        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3056);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failResize() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3057);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1x8cxz2cx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failResize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3057,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1x8cxz2cx() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(3057);
        __CLR4_4_129l29ll9ujsbea.R.inc(3058);LOGGER.log("TEST CASE: failResize", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3059);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(3060);processor.resize(50);
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failResizeImage() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3061);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1off6sw2d1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failResizeImage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3061,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1off6sw2d1() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(3061);
        __CLR4_4_129l29ll9ujsbea.R.inc(3062);LOGGER.log("TEST CASE: failResizeImage", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3063);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
        __CLR4_4_129l29ll9ujsbea.R.inc(3064);assertTrue(processor.isImageSet());

        __CLR4_4_129l29ll9ujsbea.R.inc(3065);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(3066);BufferedImage img = processor.resize(0);
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void imageRotate() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3067);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19chr8d2d7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.imageRotate",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3067,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19chr8d2d7(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3067);
        __CLR4_4_129l29ll9ujsbea.R.inc(3068);LOGGER.log("TEST CASE: imageRotate", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3069);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3070);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3071);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3072);BufferedImage img = processor.rotateRight();

            __CLR4_4_129l29ll9ujsbea.R.inc(3073);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_rotate.png"), ImageProcessor.FORMAT_PNG));

            __CLR4_4_129l29ll9ujsbea.R.inc(3074);processor.clearImage();
            __CLR4_4_129l29ll9ujsbea.R.inc(3075);processor.loadImage(new File(DIRECTORY + "image_rotate.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3076);assertEquals(226, processor.getHeight());
            __CLR4_4_129l29ll9ujsbea.R.inc(3077);assertEquals(407, processor.getWidth());

        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3078);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failImageRotate() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3079);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15b0q8v2dj();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failImageRotate",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3079,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15b0q8v2dj() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(3079);
        __CLR4_4_129l29ll9ujsbea.R.inc(3080);LOGGER.log("TEST CASE: failImageRotate", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3081);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(3082);processor.rotateRight();
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void imageFlipVertical() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3083);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ymlked2dn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.imageFlipVertical",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3083,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ymlked2dn(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3083);
        __CLR4_4_129l29ll9ujsbea.R.inc(3084);LOGGER.log("TEST CASE: imageFlipVertical", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3085);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3086);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3087);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3088);BufferedImage img = processor.flipVertical();

            __CLR4_4_129l29ll9ujsbea.R.inc(3089);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_flip_vertical.png"), ImageProcessor.FORMAT_PNG));

        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3090);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failFlipVertical() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3091);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1s8pifs2dv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failFlipVertical",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3091,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1s8pifs2dv() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(3091);
        __CLR4_4_129l29ll9ujsbea.R.inc(3092);LOGGER.log("TEST CASE: failFlipVertical", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3093);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(3094);processor.flipVertical();
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void imageFlipHorizontal() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3095);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1v84bjn2dz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.imageFlipHorizontal",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3095,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1v84bjn2dz(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3095);
        __CLR4_4_129l29ll9ujsbea.R.inc(3096);LOGGER.log("TEST CASE: imageFlipHorizontal", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3097);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3098);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3099);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3100);BufferedImage img = processor.flipHorizontal();

            __CLR4_4_129l29ll9ujsbea.R.inc(3101);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_flip_horizontal.png"), ImageProcessor.FORMAT_PNG));

        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3102);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failFlipHorizontal() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3103);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a8vrze2e7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failFlipHorizontal",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3103,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a8vrze2e7() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(3103);
        __CLR4_4_129l29ll9ujsbea.R.inc(3104);LOGGER.log("TEST CASE: failFlipHorizontal", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3105);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(3106);processor.flipHorizontal();
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void cropImage() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3107);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11z4c4u2eb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.cropImage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3107,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11z4c4u2eb(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3107);
        __CLR4_4_129l29ll9ujsbea.R.inc(3108);LOGGER.log("TEST CASE: cropImage", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3109);try {
            __CLR4_4_129l29ll9ujsbea.R.inc(3110);processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3111);assertTrue(processor.isImageSet());
            __CLR4_4_129l29ll9ujsbea.R.inc(3112);BufferedImage img = processor.crop(30, 50, 150, 100);

            __CLR4_4_129l29ll9ujsbea.R.inc(3113);assertTrue(processor.saveImage(img, new File(DIRECTORY + "image_cropped.png"), ImageProcessor.FORMAT_PNG));

            __CLR4_4_129l29ll9ujsbea.R.inc(3114);processor.clearImage();
            __CLR4_4_129l29ll9ujsbea.R.inc(3115);processor.loadImage(new File(DIRECTORY + "image_cropped.png"));
            __CLR4_4_129l29ll9ujsbea.R.inc(3116);assertEquals(150, processor.getHeight());
            __CLR4_4_129l29ll9ujsbea.R.inc(3117);assertEquals(100, processor.getWidth());
        } catch (Exception ex) {
            __CLR4_4_129l29ll9ujsbea.R.inc(3118);LOGGER.catchException(ex);
        }

    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void failCropImage() throws Exception {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3119);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1sh0hqs2en();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.failCropImage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3119,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1sh0hqs2en() throws Exception{try{__CLR4_4_129l29ll9ujsbea.R.inc(3119);
        __CLR4_4_129l29ll9ujsbea.R.inc(3120);LOGGER.log("TEST CASE: failCropImage", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3121);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(3122);assertThrows(Exception.class, () -> {
            __CLR4_4_129l29ll9ujsbea.R.inc(3123);processor.crop(0, 0, 0, 0);
        });
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void generateToString() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3124);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18h5sfc2es();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.generateToString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3124,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18h5sfc2es(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3124);
        __CLR4_4_129l29ll9ujsbea.R.inc(3125);LOGGER.log("TEST CASE: generateToString", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3126);assertTrue(processor.loadImage(new File(DIRECTORY + "135621.jpg")));
        __CLR4_4_129l29ll9ujsbea.R.inc(3127);LOGGER.log("toString: " + processor.toString(), LogLevel.DEBUG);
        __CLR4_4_129l29ll9ujsbea.R.inc(3128);assertNotEquals("No meta data from 135621.jpg extracted.", processor.toString());
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}

    @Test
    void generateToStringWhitoutMetaData() {__CLR4_4_129l29ll9ujsbea.R.globalSliceStart(getClass().getName(),3129);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1icw1h52ex();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_129l29ll9ujsbea.R.rethrow($CLV_t2$);}finally{__CLR4_4_129l29ll9ujsbea.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ImgSclrProcessorTest.generateToStringWhitoutMetaData",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3129,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1icw1h52ex(){try{__CLR4_4_129l29ll9ujsbea.R.inc(3129);
        __CLR4_4_129l29ll9ujsbea.R.inc(3130);LOGGER.log("TEST CASE: generateToStringWhitoutMetaData", LogLevel.DEBUG);

        __CLR4_4_129l29ll9ujsbea.R.inc(3131);assertTrue(processor.loadImage(new File(DIRECTORY + "duke_java_mascot.png")));
        __CLR4_4_129l29ll9ujsbea.R.inc(3132);LOGGER.log("toString: " + processor.toString(), LogLevel.DEBUG);
        __CLR4_4_129l29ll9ujsbea.R.inc(3133);assertEquals("No meta data from duke_java_mascot.png extracted.", processor.toString());
    }finally{__CLR4_4_129l29ll9ujsbea.R.flushNeeded();}}
}
