/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.utils;

import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.ByteOrderMark;
import org.europa.together.domain.LogLevel;

/**
 * Some useful Methods for String manipulation, Hash and UUID generation.
 */
public final class StringUtils {public static class __CLR4_4_11s01s0l9ujsbbr{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,2418,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(StringUtils.class);
    private static final Charset CHARSET = Charset.forName("UTF-8");
    private static final int LIMES = 9;
    private static final int LIMIT = 2100;

    /**
     * Constructor.
     */
    private StringUtils() {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2304);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2305);throw new UnsupportedOperationException();
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Test a String if is empty or NULL. Return TRUE when the String is empty
     * or NULL. The test don't figure out when a Sting contains only non
     * printable or whitespace characters.
     *
     * @param string as String
     * @return true on success
     */
    public static boolean isEmpty(final String string) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2306);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2307);boolean test = false;
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2308);if ((((string == null || string.equals(""))&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2309)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2310)==0&false))) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2311);test = true;
        }
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2312);return test;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Convert a Hash String to an Integer. Takes each character of the hash
     * string, convert them to his ASCII number as int and add the result to a
     * sum.
     *
     * @param hash as String
     * @return hash as integer
     */
    public static int hashToInt(final String hash) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2313);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2314);int hashNumber = 0;
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2315);for (int i = 0; (((i < hash.length())&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2316)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2317)==0&false)); i++) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2318);char character = hash.charAt(i);
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2319);int ascii = (int) character;
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2320);hashNumber += ascii;
        }
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2321);LOGGER.log("hashToInt() " + hash + " -> " + hashNumber, LogLevel.DEBUG);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2322);return hashNumber;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Creates a List with Strings entries in a short way. Sample:
     * List&lt;String&gt; list = new arrayList(); list.add("foo");
     * list.add("more");
     * <br> is reduced to stringListBuilder("foo", "more");
     *
     * @param strings as String
     * @return a List of Strings
     */
    public static List<String> stringListBuilder(final String... strings) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2323);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2324);List<String> list = new ArrayList<>();
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2325);for (String s : strings) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2326);if ((((s != null)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2327)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2328)==0&false))) {{
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2329);list.add(s);
            }
        }}
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2330);return list;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Create a String from a given ByteArray. Each character get converted to
     * his UTF-8 hexadecimal expression. e.g. '#' -> "23"
     *
     * @param bytes as byteArray
     * @return bytes as String
     */
    public static String byteToString(final byte[] bytes) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2331);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2332);StringBuilder sb = new StringBuilder(bytes.length * 2);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2333);for (int i = 0; (((i < bytes.length)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2334)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2335)==0&false)); ++i) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2336);sb.append(Integer.toHexString(
                    (bytes[i] & Constraints.HEX_255) | Constraints.HEX_256).substring(1, 1 + 2));
        }
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2337);return sb.toString();
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Concatenate a list of Strings using StringBuilder.
     *
     * @param strings as String
     * @return string as String
     */
    public static String concatString(final String... strings) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2338);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2339);StringBuilder result = new StringBuilder();
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2340);for (String s : strings) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2341);result.append(s);
        }
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2342);return result.toString();
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Escape (decode) in a String all special Characters for XML to thir
     * equivalent representation. Characters: <, >, &, ', "<br>
     * This replacement extend the security of a web Application against XSS and
     * SQL Injections for user modified content.
     *
     * @param content as String
     * @return escapedXml as String
     */
    public static String escapeXmlCharacters(final String content) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2343);
        //do not change ordering!
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2344);String replace = content.replaceAll("&", "&#0038;");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2345);replace = replace.replaceAll("<", "&#0060;");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2346);replace = replace.replaceAll(">", "&#0062;");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2347);replace = replace.replaceAll("'", "&#0039;");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2348);replace = replace.replaceAll("\"", "&#0034;");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2349);return replace;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Produce a lorem ipsum text with 4 paragraphs and 2100 characters. The
     * parameter chars reduce the output to the given count of characters. To
     * get the whole text set chars to 0.
     *
     * @param chars as int
     * @return out as String
     */
    public static String generateLoremIpsum(final int chars) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2350);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2351);String out
                = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy "
                + "eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam "
                + "voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet "
                + "clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit "
                + "amet. Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam "
                + "nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed "
                + "diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. "
                + "Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor "
                + "sitView Generated Project Site amet. Lorem ipsum dolor sit amet, consetetur "
                + "sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore "
                + "magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo "
                + "dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus "
                + "est Lorem ipsum dolor sit amet.\n"
                + "\n"
                + "Duis autem vel eum iriure dolor in hendrerit in vulputate velit esse molestie "
                + "consequat, vel illum dolore eu feugiat nulla facilisis at vero eros et accumsan"
                + " et iusto odio dignissim qui blandit praesent luptatum zzril delenit augue duis"
                + " dolore te feugait nulla facilisi. Lorem ipsum dolor sit amet, consectetuer "
                + "adipiscing elit, sed diam nonummy nibh euismod tincidunt ut laoreet dolore "
                + "magna aliquam erat volutpat.\n"
                + "\n"
                + "Ut wisi enim ad minim veniam, quis nostrud exerci tation ullamcorper suscipit "
                + "lobortis nisl ut aliquip ex ea commodo consequat. Duis autem vel eum iriure "
                + "dolor in hendrerit in vulputate velit esse molestie consequat, vel illum dolore"
                + " eu feugiat nulla facilisis at vero eros et accumsan et iusto odio dignissim "
                + "qui blandit praesent luptatum zzril delenit augue duis dolore te feugait nulla "
                + "facilisi.\n"
                + "\n"
                + "Nam liber tempor cum soluta nobis eleifend option congue nihil imperdiet "
                + "doming id quod mazim placera facer possim assum. Lorem ipsum dolor sit amet, "
                + "consectetuer adipiscing elit, sed diam nonummy nibh euismod tincidunt ut "
                + "laoreet dolore magna aliquam erat volutpat. Ut wisi enim ad minim veniam, quis "
                + "nostrud exerci tation ullamcorper suscipit lobortis nisl ut aliquip ex ea "
                + "commodo consequat.";
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2352);if ((((chars > 0 && chars <= LIMIT)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2353)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2354)==0&false))) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2355);out = out.substring(0, chars);
        }
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2356);return out;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Creates a String of specified length with the content of numbers.
     * generateStringOfLength(13) = [0123456789012]
     *
     * @param length as int
     * @return string as String
     */
    public static String generateStringOfLength(final int length) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2357);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2358);StringBuilder sb = new StringBuilder(length);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2359);int counter = 0;
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2360);for (int i = 0; (((i < length)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2361)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2362)==0&false)); ++i) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2363);sb.append(counter);
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2364);counter++;
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2365);if ((((counter > LIMES)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2366)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2367)==0&false))) {{
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2368);counter = 0;
            }
        }}
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2369);return sb.toString();
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Generates an universally unique identifier (UUID). The UUID is a type 4
     * (pseudo randomly generated) UUID. The UUID is generated using a
     * cryptographically strong pseudo random number generator.
     *
     * @return UUID as String
     */
    public static String generateUUID() {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2370);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2371);UUID uuid = UUID.randomUUID();
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2372);LOGGER.log("generateUUID() " + uuid, LogLevel.DEBUG);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2373);return uuid.toString();
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Shrink XML, JS and CSS Files to reduce the payload for network traffic.
     * The shrinker removes comments and unnecessary whitespace and line breaks.
     *
     * @param content as String
     * @return shrinked content as String
     */
    public static String shrink(final String content) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2374);
        //Comments
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2375);String shrink = content
                .replaceAll("(?:/\\*(?:[^*]|(?:\\*+[^*/]))*\\*+/)|(?://.*)", "");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2376);shrink = shrink.replaceAll("(?s)<!--.*?-->", "");
        //whitespace
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2377);shrink = shrink.replaceAll("\\s+", " ");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2378);shrink = shrink.replaceAll("  ", " ");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2379);shrink = shrink.replaceAll(">.*?<", "><");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2380);return shrink;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Detect and remove the (BOM) Byte Order Mark from a string.
     *
     * @param content as String
     * @return utf-8 String
     */
    public static String skipBom(final String content) {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2381);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2382);if ((((content.isEmpty())&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2383)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2384)==0&false))) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2385);throw new NullPointerException("The String in StringUtils.skipBom() is null.");
        }
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2386);List<ByteOrderMark> bomList = new ArrayList<>();
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2387);bomList.add(ByteOrderMark.UTF_8);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2388);bomList.add(ByteOrderMark.UTF_16LE);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2389);bomList.add(ByteOrderMark.UTF_16BE);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2390);bomList.add(ByteOrderMark.UTF_32LE);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2391);bomList.add(ByteOrderMark.UTF_32BE);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2392);String clean = content;
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2393);byte[] array = content.getBytes(CHARSET);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2394);for (ByteOrderMark entry : bomList) {{
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2395);boolean hasBOM = true;
            __CLR4_4_11s01s0l9ujsbbr.R.inc(2396);for (int i = 0; (((i < entry.getBytes().length)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2397)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2398)==0&false)); i++) {{
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2399);byte[] s = {array[i]};
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2400);byte[] d = {entry.getBytes()[i]};
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2401);LOGGER.log(i + "> " + byteToString(s) + " : " + byteToString(d),
                        LogLevel.TRACE);

                __CLR4_4_11s01s0l9ujsbbr.R.inc(2402);if ((((array[i] != entry.getBytes()[i])&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2403)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2404)==0&false))) {{
                    __CLR4_4_11s01s0l9ujsbbr.R.inc(2405);hasBOM = false;
                    __CLR4_4_11s01s0l9ujsbbr.R.inc(2406);break;
                }
            }}

            }__CLR4_4_11s01s0l9ujsbbr.R.inc(2407);if ((((hasBOM)&&(__CLR4_4_11s01s0l9ujsbbr.R.iget(2408)!=0|true))||(__CLR4_4_11s01s0l9ujsbbr.R.iget(2409)==0&false))) {{
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2410);clean = content.substring(1);
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2411);LOGGER.log("BOM: " + entry.toString() + " detected and removed.",
                        LogLevel.DEBUG);
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2412);break;
            } }else {{
                __CLR4_4_11s01s0l9ujsbbr.R.inc(2413);LOGGER.log("No BOM detected for: " + entry.toString(), LogLevel.DEBUG);
            }
        }}
        }__CLR4_4_11s01s0l9ujsbbr.R.inc(2414);return clean;
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}

    /**
     * Create from a given String for UTC in the format of yyyy-mm-dd HH:mm:ss a
     * java.util.Date class.
     *
     * @param timestamp as Sting
     * @return timestamp as Date
     * @throws java.text.ParseException
     */
    public static Date createDateFromString(final String timestamp)
            throws ParseException {try{__CLR4_4_11s01s0l9ujsbbr.R.inc(2415);
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2416);DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        __CLR4_4_11s01s0l9ujsbbr.R.inc(2417);return dateFormat.parse(timestamp);
    }finally{__CLR4_4_11s01s0l9ujsbbr.R.flushNeeded();}}
}
