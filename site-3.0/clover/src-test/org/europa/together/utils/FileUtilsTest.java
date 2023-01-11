/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.utils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collection;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.ByteOrderMark;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class FileUtilsTest {static class __CLR4_4_146d46dl9ujsbka{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,5498,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(FileUtilsTest.class);

    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/";

    @Test
    void privateConstructor() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5413);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a3s1eq46d();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.privateConstructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5413,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a3s1eq46d() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5413);
        __CLR4_4_146d46dl9ujsbka.R.inc(5414);Constructor<FileUtils> clazz
                = FileUtils.class.getDeclaredConstructor();
        __CLR4_4_146d46dl9ujsbka.R.inc(5415);clazz.setAccessible(true);
        __CLR4_4_146d46dl9ujsbka.R.inc(5416);assertThrows(Exception.class, () -> {
            __CLR4_4_146d46dl9ujsbka.R.inc(5417);FileUtils call = clazz.newInstance();
        });
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void getFileSize() {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5418);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1px6t4q46i();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.getFileSize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5418,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1px6t4q46i(){try{__CLR4_4_146d46dl9ujsbka.R.inc(5418);
        __CLR4_4_146d46dl9ujsbka.R.inc(5419);assertEquals(146329, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", null));
        __CLR4_4_146d46dl9ujsbka.R.inc(5420);assertEquals(146329, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", ""));
        __CLR4_4_146d46dl9ujsbka.R.inc(5421);assertEquals(146329, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", " "));
        __CLR4_4_146d46dl9ujsbka.R.inc(5422);assertEquals(142, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", "kilo"));

        __CLR4_4_146d46dl9ujsbka.R.inc(5423);assertEquals(0, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", "mega"));
        __CLR4_4_146d46dl9ujsbka.R.inc(5424);assertEquals(0, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", "giga"));
        __CLR4_4_146d46dl9ujsbka.R.inc(5425);assertEquals(0, FileUtils.getFileSize(DIRECTORY + "Attachment.pdf", "tera"));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failGetFileSize() {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5426);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1lvps5846q();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failGetFileSize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5426,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1lvps5846q(){try{__CLR4_4_146d46dl9ujsbka.R.inc(5426);
        __CLR4_4_146d46dl9ujsbka.R.inc(5427);assertEquals(0, FileUtils.getFileSize(DIRECTORY + "no_file", null));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void writeEmptyFile() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5428);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xs6gr546s();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.writeEmptyFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5428,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xs6gr546s() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5428);
        __CLR4_4_146d46dl9ujsbka.R.inc(5429);assertTrue(FileUtils.writeStringToFile("", DIRECTORY + "/empty.txt"));
        __CLR4_4_146d46dl9ujsbka.R.inc(5430);assertEquals(0, FileUtils.getFileSize(DIRECTORY + "/empty.txt", null));
        __CLR4_4_146d46dl9ujsbka.R.inc(5431);Files.delete(Paths.get(DIRECTORY + "/empty.txt"));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void writeStringToFile() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5432);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hce3o246w();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.writeStringToFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5432,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hce3o246w() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5432);
        __CLR4_4_146d46dl9ujsbka.R.inc(5433);String fileContent = "Content of the written File";
        __CLR4_4_146d46dl9ujsbka.R.inc(5434);assertTrue(FileUtils.writeStringToFile(fileContent, DIRECTORY + "/test.txt"));
        __CLR4_4_146d46dl9ujsbka.R.inc(5435);assertEquals(27, FileUtils.getFileSize(DIRECTORY + "/test.txt", null));
        __CLR4_4_146d46dl9ujsbka.R.inc(5436);Files.delete(Paths.get(DIRECTORY + "/test.txt"));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failWriteStringToFile() throws IOException {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5437);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17y70hc471();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failWriteStringToFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5437,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17y70hc471() throws IOException{try{__CLR4_4_146d46dl9ujsbka.R.inc(5437);
        __CLR4_4_146d46dl9ujsbka.R.inc(5438);assertThrows(IOException.class, () -> {
            __CLR4_4_146d46dl9ujsbka.R.inc(5439);FileUtils.writeStringToFile("content", "");
        });
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void readFileStream() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5440);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fkr0kn474();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.readFileStream",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5440,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fkr0kn474() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5440);
        __CLR4_4_146d46dl9ujsbka.R.inc(5441);String file = DIRECTORY + "TestFile";
        __CLR4_4_146d46dl9ujsbka.R.inc(5442);assertEquals("Hello World!", FileUtils.readFileStream(new File(file)));
        __CLR4_4_146d46dl9ujsbka.R.inc(5443);assertEquals("Hello World!", FileUtils.readFileStream(new File(file), ByteOrderMark.NONE));
        __CLR4_4_146d46dl9ujsbka.R.inc(5444);assertEquals("Hello World!", FileUtils.readFileStream(new File(file), ByteOrderMark.UTF_8));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failReadFileStream() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5445);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_114h1nt479();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failReadFileStream",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5445,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_114h1nt479() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5445);
        __CLR4_4_146d46dl9ujsbka.R.inc(5446);assertThrows(Exception.class, () -> {
            __CLR4_4_146d46dl9ujsbka.R.inc(5447);FileUtils.readFileStream(new File("no_file"));
        });
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void appendFile() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5448);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ugq8qr47c();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.appendFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5448,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ugq8qr47c() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5448);
        __CLR4_4_146d46dl9ujsbka.R.inc(5449);String file = DIRECTORY + "AppendTestFile.txt";
        __CLR4_4_146d46dl9ujsbka.R.inc(5450);FileUtils.writeStringToFile("Hello World!", file);

        __CLR4_4_146d46dl9ujsbka.R.inc(5451);String append = " more content.";
        __CLR4_4_146d46dl9ujsbka.R.inc(5452);FileUtils.appendFile(file, append);

        __CLR4_4_146d46dl9ujsbka.R.inc(5453);assertEquals("Hello World! more content.", FileUtils.readFileStream(new File(file)));
        __CLR4_4_146d46dl9ujsbka.R.inc(5454);Files.delete(Paths.get(file));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failAppendFile() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5455);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19z187947j();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failAppendFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5455,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19z187947j() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5455);
        __CLR4_4_146d46dl9ujsbka.R.inc(5456);assertThrows(Exception.class, () -> {
            __CLR4_4_146d46dl9ujsbka.R.inc(5457);FileUtils.appendFile("no_file_to_append", "appending string.");
        });
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void listFileTree() {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5458);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1d55q747m();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.listFileTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5458,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1d55q747m(){try{__CLR4_4_146d46dl9ujsbka.R.inc(5458);
        __CLR4_4_146d46dl9ujsbka.R.inc(5459);File file = new File(DIRECTORY + "dir-test");
        __CLR4_4_146d46dl9ujsbka.R.inc(5460);Collection<File> filelist = FileUtils.listFileTree(file);

        __CLR4_4_146d46dl9ujsbka.R.inc(5461);assertEquals(3, filelist.size());
        __CLR4_4_146d46dl9ujsbka.R.inc(5462);for (File entry : filelist) {{
            __CLR4_4_146d46dl9ujsbka.R.inc(5463);if ((((entry.getName().equalsIgnoreCase("root"))&&(__CLR4_4_146d46dl9ujsbka.R.iget(5464)!=0|true))||(__CLR4_4_146d46dl9ujsbka.R.iget(5465)==0&false))) {{
                __CLR4_4_146d46dl9ujsbka.R.inc(5466);assertEquals(DIRECTORY + "dir-test/root",
                        entry.getAbsolutePath());
            }
            }__CLR4_4_146d46dl9ujsbka.R.inc(5467);if ((((entry.getName().equalsIgnoreCase("file.sql"))&&(__CLR4_4_146d46dl9ujsbka.R.iget(5468)!=0|true))||(__CLR4_4_146d46dl9ujsbka.R.iget(5469)==0&false))) {{
                __CLR4_4_146d46dl9ujsbka.R.inc(5470);assertEquals(DIRECTORY + "dir-test/level_2.0/level_2.1/file.sql",
                        entry.getAbsolutePath());
            }
            }__CLR4_4_146d46dl9ujsbka.R.inc(5471);if ((((entry.getName().equalsIgnoreCase("file_a.txt"))&&(__CLR4_4_146d46dl9ujsbka.R.iget(5472)!=0|true))||(__CLR4_4_146d46dl9ujsbka.R.iget(5473)==0&false))) {{
                __CLR4_4_146d46dl9ujsbka.R.inc(5474);assertEquals(DIRECTORY + "dir-test/level_1.0/file_a.txt",
                        entry.getAbsolutePath());
            }
        }}
    }}finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void listFileTreeWithEmptyDir() {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5475);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1f63dl1483();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.listFileTreeWithEmptyDir",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5475,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1f63dl1483(){try{__CLR4_4_146d46dl9ujsbka.R.inc(5475);
        __CLR4_4_146d46dl9ujsbka.R.inc(5476);File file = new File(DIRECTORY + "dir-test/empty");
        __CLR4_4_146d46dl9ujsbka.R.inc(5477);assertTrue(file.mkdir());
        __CLR4_4_146d46dl9ujsbka.R.inc(5478);assertEquals(0, FileUtils.listFileTree(file).size());
        __CLR4_4_146d46dl9ujsbka.R.inc(5479);assertTrue(file.delete());
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failListFileTree() {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5480);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1h5pf3x488();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failListFileTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5480,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1h5pf3x488(){try{__CLR4_4_146d46dl9ujsbka.R.inc(5480);
        __CLR4_4_146d46dl9ujsbka.R.inc(5481);assertNotNull(FileUtils.listFileTree(new File("")));
        __CLR4_4_146d46dl9ujsbka.R.inc(5482);assertNotNull(FileUtils.listFileTree(null));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void copyFile() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5483);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vqn8so48b();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.copyFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5483,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vqn8so48b() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5483);
        __CLR4_4_146d46dl9ujsbka.R.inc(5484);File source = new File(Constraints.SYSTEM_APP_DIR + "/README.md");
        __CLR4_4_146d46dl9ujsbka.R.inc(5485);File destination = new File(Constraints.SYSTEM_APP_DIR + "/target/README-COPY.md");
        __CLR4_4_146d46dl9ujsbka.R.inc(5486);FileUtils.copyFile(source, destination);
        __CLR4_4_146d46dl9ujsbka.R.inc(5487);assertTrue(destination.exists());
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failCopyFile() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5488);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1urabbe48g();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failCopyFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5488,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1urabbe48g() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5488);
        __CLR4_4_146d46dl9ujsbka.R.inc(5489);assertThrows(Exception.class, () -> {
            __CLR4_4_146d46dl9ujsbka.R.inc(5490);FileUtils.copyFile(new File("empty/dontExist.txt"), new File("empty/dontExist-copy.txt"));
        });
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void inputStreamToByteArray() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5491);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qsbfqr48j();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.inputStreamToByteArray",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5491,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qsbfqr48j() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5491);
        __CLR4_4_146d46dl9ujsbka.R.inc(5492);byte[] byteArray = {23, 12, 1, 0, 12, 34, 9};
        __CLR4_4_146d46dl9ujsbka.R.inc(5493);InputStream input = new ByteArrayInputStream(byteArray);

        __CLR4_4_146d46dl9ujsbka.R.inc(5494);assertArrayEquals(byteArray, FileUtils.inputStreamToByteArray(input));
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}

    @Test
    void failInputStreamToByteArray() throws Exception {__CLR4_4_146d46dl9ujsbka.R.globalSliceStart(getClass().getName(),5495);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ffd1n348n();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_146d46dl9ujsbka.R.rethrow($CLV_t2$);}finally{__CLR4_4_146d46dl9ujsbka.R.globalSliceEnd(getClass().getName(),"org.europa.together.utils.FileUtilsTest.failInputStreamToByteArray",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),5495,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ffd1n348n() throws Exception{try{__CLR4_4_146d46dl9ujsbka.R.inc(5495);
        __CLR4_4_146d46dl9ujsbka.R.inc(5496);assertThrows(Exception.class, () -> {
            __CLR4_4_146d46dl9ujsbka.R.inc(5497);FileUtils.inputStreamToByteArray(null);
        });
    }finally{__CLR4_4_146d46dl9ujsbka.R.flushNeeded();}}
}
