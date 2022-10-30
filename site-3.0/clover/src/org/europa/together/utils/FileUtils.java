/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.utils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.HashSet;
import java.util.Set;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.ByteOrderMark;
import org.europa.together.domain.LogLevel;

/**
 * Some helpful stuff for file handling.
 */
@java.lang.SuppressWarnings({"fallthrough"}) public final class FileUtils {public static class __CLR4_4_11pb1pbl9ujsbbl{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,2304,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(FileUtils.class);
    private static final Charset CHARSET = Charset.forName("UTF-8");
    private static final int BYTES = 1024;

    /**
     * Constructor.
     */
    private FileUtils() {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2207);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2208);throw new UnsupportedOperationException();
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Convert an InputStream to an ByteArray.
     *
     * @param input as InputStream
     * @return byte[] as Array
     * @throws java.io.IOException
     */
    public static byte[] inputStreamToByteArray(final InputStream input)
            throws IOException {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2209);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2210);byte[] byteArray = {};
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2211);byteArray = input.readAllBytes();
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2212);return byteArray;
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Write a String to a File.It is possible to create an empty file whitout
     * content. DestinationFile is a full qualitied path including the file
     * name. Sample: /home/user/file.txt
     *
     * @param content as String
     * @param destinationFile as String
     * @return true on success
     * @throws java.io.IOException
     */
    public static boolean writeStringToFile(final String content, final String destinationFile)
            throws IOException {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2213);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2214);boolean success = false;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2215);LOGGER.log("writeStringToFile() destination: " + destinationFile, LogLevel.DEBUG);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2216);BufferedWriter writer
                = Files.newBufferedWriter(Paths.get(destinationFile), CHARSET);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2217);if ((((StringUtils.isEmpty(content))&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2218)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2219)==0&false))) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2220);LOGGER.log("File content is empty.", LogLevel.WARN);
        } }else {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2221);LOGGER.log("Count of characters:"
                    + content.length(), LogLevel.DEBUG);
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2222);writer.append(content, 0, content.length());
        }
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2223);writer.close();
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2224);success = true;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2225);return success;
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Get the bytes of file. It is also possible to choose a dimension for the
     * file size. The following options for <b>dimension</b> are available:
     * kilo, mega, giga and tera.
     *
     * @param filePath as String
     * @param dimension as String
     * @return fileSize as double
     */
    public static long getFileSize(final String filePath, final String dimension) {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2226);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2227);String mode = "default";
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2228);if ((((!StringUtils.isEmpty(dimension))&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2229)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2230)==0&false))) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2231);mode = dimension;
        }
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2232);File file = new File(filePath);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2233);long size = 0;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2234);if ((((file.exists())&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2235)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2236)==0&false))) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2237);size = file.length();
            boolean __CLB4_4_1_bool0=false;__CLR4_4_11pb1pbl9ujsbbl.R.inc(2238);switch (mode) {
                default:if (!__CLB4_4_1_bool0) {__CLR4_4_11pb1pbl9ujsbbl.R.inc(2239);__CLB4_4_1_bool0=true;}
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2240);break;
                case "kilo":if (!__CLB4_4_1_bool0) {__CLR4_4_11pb1pbl9ujsbbl.R.inc(2241);__CLB4_4_1_bool0=true;}
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2242);size = size / Constraints.INT_1024;
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2243);break;
                case "mega":if (!__CLB4_4_1_bool0) {__CLR4_4_11pb1pbl9ujsbbl.R.inc(2244);__CLB4_4_1_bool0=true;}
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2245);size = (size / Constraints.INT_1024) / Constraints.INT_1024;
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2246);break;
                case "giga":if (!__CLB4_4_1_bool0) {__CLR4_4_11pb1pbl9ujsbbl.R.inc(2247);__CLB4_4_1_bool0=true;}
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2248);size = ((size / Constraints.INT_1024) / Constraints.INT_1024)
                            / Constraints.INT_1024;
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2249);break;
                case "tera":if (!__CLB4_4_1_bool0) {__CLR4_4_11pb1pbl9ujsbbl.R.inc(2250);__CLB4_4_1_bool0=true;}
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2251);size = (((size / Constraints.INT_1024) / Constraints.INT_1024)
                            / Constraints.INT_1024) / Constraints.INT_1024;
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2252);break;
            }
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2253);LOGGER.log("Size of " + file.getName() + " is " + size + " "
                    + mode + " Bytes.", LogLevel.DEBUG);
        } }else {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2254);LOGGER.log("File " + filePath + " does not exists!", LogLevel.ERROR);
        }
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2255);return size;
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Reads the full content of a text file in UTF-8.The second parameter
     * charset is optional.
     *
     * @param file as File
     * @param charset as ByteOrderMark (Optional)
     * @return fileContent as String
     * @throws java.io.FileNotFoundException
     * @throws java.io.IOException
     */
    public static String readFileStream(final File file, final ByteOrderMark... charset)
            throws FileNotFoundException, IOException {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2256);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2257);StringBuilder content = new StringBuilder();
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2258);InputStreamReader inputStreamReader = null;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2259);Charset encoding = CHARSET;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2260);if ((((charset.length > 0)&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2261)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2262)==0&false))) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2263);String encodingName = charset[0].toString();
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2264);if ((((encodingName.equals("NONE"))&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2265)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2266)==0&false))) {{
                __CLR4_4_11pb1pbl9ujsbbl.R.inc(2267);LOGGER.log("ByteOrderMark.NONE converted to UTF-8.", LogLevel.DEBUG);
            } }else {{
                __CLR4_4_11pb1pbl9ujsbbl.R.inc(2268);encoding = Charset.forName(encodingName);
            }
        }}
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2269);LOGGER.log("String encoded as " + encoding.displayName(), LogLevel.DEBUG);

        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2270);inputStreamReader = new InputStreamReader(new FileInputStream(file), encoding);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2271);int line;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2272);while ((line = inputStreamReader.read()) != -1) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2275);content.append((char) line);
        }
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2276);inputStreamReader.close();
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2277);return content.toString();
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Append content to a given text file at the end of the file in UTF-8.
     *
     * @param filePath as String
     * @param content as String
     * @throws java.io.IOException
     */
    public static void appendFile(final String filePath, final String content)
            throws IOException {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2278);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2279);Files.write(Paths.get(filePath), content.getBytes(CHARSET), StandardOpenOption.APPEND);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2280);LOGGER.log(filePath + " extended with " + content.length() + " characters",
                LogLevel.DEBUG);
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Copy a single File from a source to a destination.
     *
     * @param source as File
     * @param destination as File
     * @throws java.io.FileNotFoundException
     * @throws java.io.IOException
     */
    public static void copyFile(final File source, final File destination)
            throws FileNotFoundException, IOException {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2281);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2282);InputStream is = new FileInputStream(source);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2283);OutputStream os = new FileOutputStream(destination);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2284);byte[] buffer = new byte[BYTES];
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2285);int length;
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2286);while ((length = is.read(buffer)) > 0) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2289);os.write(buffer, 0, length);
        }
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2290);is.close();
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2291);os.close();
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}

    /**
     * Discover a directory and all subdirectories to collect their the files in
     * a List. The list entries are the full path, the filename with file
     * extension. Empty directories will not listed. <br>
     * Example /usr/home/john/file.txt
     *
     * @param directory as File
     * @return a Set of Files
     */
    public static Set<File> listFileTree(final File directory) {try{__CLR4_4_11pb1pbl9ujsbbl.R.inc(2292);
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2293);Set<File> fileTree = new HashSet<>();
        __CLR4_4_11pb1pbl9ujsbbl.R.inc(2294);if ((((directory != null && directory.isDirectory() && directory.listFiles().length != 0)&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2295)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2296)==0&false))) {{
            __CLR4_4_11pb1pbl9ujsbbl.R.inc(2297);for (File entry : directory.listFiles()) {{
                __CLR4_4_11pb1pbl9ujsbbl.R.inc(2298);if ((((entry.isFile())&&(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2299)!=0|true))||(__CLR4_4_11pb1pbl9ujsbbl.R.iget(2300)==0&false))) {{
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2301);fileTree.add(entry);
                } }else {{
                    __CLR4_4_11pb1pbl9ujsbbl.R.inc(2302);fileTree.addAll(listFileTree(entry));
                }
            }}
        }}
        }__CLR4_4_11pb1pbl9ujsbbl.R.inc(2303);return fileTree;
    }finally{__CLR4_4_11pb1pbl9ujsbbl.R.flushNeeded();}}
}
