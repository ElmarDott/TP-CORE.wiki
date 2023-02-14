/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.utils;

import java.time.ZonedDateTime;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;

/**
 * A simple RexEx Validator.<br>
 * ### REGEX VALIDATION PATTERN<br>
 * ### * = 0 or more quantifier<br>
 * ### + = 1 or more quantifier<br>
 * ### ? = 0 or 1 quantifier
 */
public final class Validator {public static class __CLR4_4_11v61v6ldd9g0y9{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,2508,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(Validator.class);

    /**
     * Constructor.
     */
    private Validator() {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2418);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2419);throw new UnsupportedOperationException();
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}

    /**
     * Printable ASCII character: a-z A-Z.
     */
    public static final String ASCII_CHARACTER = "[a-zA-Z ]+";

    /**
     * Boolean. 0/1 true/false TRUE/FALSE
     */
    public static final String BOOLEAN = "(0|1)|(t|T)(r|R)(u|U)(e|E)|(f|F)(a|A)(l|L)(s|S)(e|E)";

    /**
     * Digits form 0-9.
     */
    public static final String DIGIT = "[0-9 ]+";

    /**
     * Floating point.
     */
    public static final String FLOATING_POINT = "-?[0-9 ]+(.[0-9]+)?";

    /**
     * Letters a-z A-Z upper case and lower case. No digits, space or special
     * characters.
     */
    public static final String LETTERS = "[a-zA-Z]+";

    /**
     * RGB Color schema in HEX: #000000 to #ffffff.
     */
    public static final String RGB_COLOR
            = "#[0-9a-fA-F]{3,3}([0-9a-fA-F]{3,3})?";

    /**
     * Text.
     */
    public static final String TEXT
            = "(\\w|\\s|\\d|[\u00ac&\u00a7$@\u20ac# ?!.,;_\u00c2$\u00c2\u00e2~<>:=_+*/%\\-\\(\\)\\{\\}\\[\\]])*";

    /**
     * Time in 24 hour format: 00:00 to 23:59.
     */
    public static final String TIME_24H
            = "((0[0-9])|(1[0-9])|(2[0-3])):((0[0-9])|([1-5][0-9]))";

    /**
     * IP Adress (Version 4) with optional port e. g.: 127.0.0.1:80
     * (1-255).(0-255).(0-255).(0-255):(1-65535)
     */
    public static final String IP4_ADDRESS
            = "(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\." // 1
            + "(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\." // 2
            + "(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\." // 3
            + "(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])" //    4
            // Optinal Port
            + "(:[1-5]?[0-9]{0,4}" //           1-59.999
            + "|:6[0-4][0-9][0-9][0-9]" // 60.000-64.999
            + "|:65[0-4][0-9][0-9]" //     65.000-65.499
            + "|:655[0-2][0-9]" //         65.500-65.529
            + "|:6553[0-5])?"; //          65.530-65.535

    /**
     * Test if a email address in the typical format, like:<br>
     * _a-zA-Z0-9-(.)_a-zA-Z0-9-(@)[a-zA-Z0-9-]*(.)a-zA-Z{2}.
     */
    public static final String E_MAIL_ADDRESS = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
            + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

    /**
     * Version number based on semantic versioning. Major.Minor.Patch-SNAPSHOT :
     * 1.0; 1.0-SNAPSHOT; 1.0.0-SNAPSHOT :: 000.000.000-ABCDEFGHIJ
     */
    public static final String SEMANTIC_VERSION_NUMBER
            = "[1-9][0-9]*"
            + "(\\.[0-9]|\\.[1-9][0-9]*)?"
            + "(\\.[0-9]|\\.[1-9][0-9]*)?"
            + "(-?[A-Za-z]){0,10}";

    /**
     * Check if the variable test inside the range of the borders min and max.
     * The borders and all numbers between are allowed values for the variable.
     *
     * @param test as Integer
     * @param min as Integer
     * @param max as Integer
     * @return true on success
     */
    public static boolean isIntegerInRange(final int test, final int min, final int max) {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2420);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2421);boolean check = false;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2422);if ((((test >= min && test <= max)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2423)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2424)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2425);check = true;
        } }else {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2426);LOGGER.log("Integer: " + test + " is not between [" + min + "," + max + "]",
                    LogLevel.WARN);
        }
        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2427);return check;
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}

    /**
     * Check if is a given date after the given boundary. If the check date
     * equal to the after boundary, the validation will fail.<br>
     * Sample:
     * <code>Validator.isDateAfter(new DateTime(), new DateTime(2015, 12, 31, 23, 59));</code>
     * Validate to TRUE because: now() is after 2015
     *
     * @param check as DateTime
     * @param after as DateTime
     * @return true on success
     */
    public static boolean isDateAfter(final ZonedDateTime check, final ZonedDateTime after) {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2428);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2429);boolean success = false;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2430);if ((((check != null && after != null)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2431)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2432)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2433);success = check.isAfter(after);
        }
        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2434);return success;
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}

    /**
     * Check if is a given date before the given boundary. If the check date
     * equal to the before boundary, the validation will fail.<br>
     * Sample:
     * <code>Validator.isDateBefore(new DateTime(2015, 12, 31, 23, 59), new DateTime());</code>
     * Validate to TRUE because: 2015 is before now()
     *
     * @param check as DateTime
     * @param before as DateTime
     * @return true on success
     */
    public static boolean isDateBefore(final ZonedDateTime check, final ZonedDateTime before) {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2435);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2436);boolean success = false;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2437);if ((((check != null && before != null)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2438)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2439)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2440);success = check.isBefore(before);
        }
        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2441);return success;
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}

    /**
     * Test if a given date is inside a range between a min and max. The
     * boundaries are inside the range.
     *
     * @param check as DateTime
     * @param min as DateTime
     * @param max as DateTime
     * @return true on success
     */
    public static boolean isDateInRange(
            final ZonedDateTime check, final ZonedDateTime min, final ZonedDateTime max) {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2442);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2443);boolean success = false;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2444);if ((((check != null && min != null && max != null)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2445)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2446)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2447);if ((((isDateBefore(check, max) && isDateAfter(check, min))&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2448)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2449)==0&false))) {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2450);success = true;
            } }else {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2451);LOGGER.log("Date: " + check.toString() + " is not in range.", LogLevel.WARN);
            }
        }}
        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2452);return success;
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}

    /**
     * Test if a 10 or 13 digit ISBN number is valid.
     *
     * @param isbn as String
     * @return true on success
     */
    public static boolean isIsbn(final String isbn)
            throws NumberFormatException {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2453);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2454);boolean success = false;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2455);final int value09 = 9;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2456);final int value10 = 10;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2457);final int value11 = 11;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2458);final int value13 = 13;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2459);int tmp = 0;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2460);String check = isbn.replaceAll("-", "");
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2461);int size = check.length();
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2462);if ((((StringUtils.isEmpty(isbn) || size != value10 && size != value13)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2463)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2464)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2465);throw new NumberFormatException(
                    "The format has not the correct lenght of a valid ISBN.");
        }

        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2466);for (int i = 0; (((i < size)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2467)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2468)==0&false)); i++) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2469);String element = check.substring(i, i + 1);

            __CLR4_4_11v61v6ldd9g0y9.R.inc(2470);int digit;
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2471);if ((((size == value10 && i == value09 && element.equalsIgnoreCase("x"))&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2472)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2473)==0&false))) {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2474);digit = value10;
            } }else {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2475);digit = Integer.parseInt(element);
            }

            }__CLR4_4_11v61v6ldd9g0y9.R.inc(2476);if ((((size == value10)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2477)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2478)==0&false))) {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2479);tmp += digit * (value10 - i);
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2480);LOGGER.log("(ISBN-10 SUM: " + tmp, LogLevel.DEBUG);
            } }else {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2481);if ((((i % 2 == 0)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2482)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2483)==0&false))) {{
                    __CLR4_4_11v61v6ldd9g0y9.R.inc(2484);tmp += digit;
                } }else {{
                    __CLR4_4_11v61v6ldd9g0y9.R.inc(2485);tmp += digit * 3;
                }
                }__CLR4_4_11v61v6ldd9g0y9.R.inc(2486);LOGGER.log("(ISBN-13 SUM: " + tmp, LogLevel.DEBUG);
            }
        }}

        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2487);if ((((size == value10)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2488)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2489)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2490);if ((((tmp % value11 == 0)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2491)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2492)==0&false))) {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2493);success = true;
            }
        }} }else {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2494);if ((((tmp % value10 == 0)&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2495)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2496)==0&false))) {{
                __CLR4_4_11v61v6ldd9g0y9.R.inc(2497);success = true;
            }
        }}
        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2498);return success;
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}

    /**
     * Validate a String against an regular expression and return true if the
     * String matches the RegEx.
     *
     * @param content as String
     * @param regEx as String
     * @return true on success
     */
    public static boolean validate(final String content, final String regEx) {try{__CLR4_4_11v61v6ldd9g0y9.R.inc(2499);
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2500);boolean test = false;
        __CLR4_4_11v61v6ldd9g0y9.R.inc(2501);if ((((content.matches(regEx))&&(__CLR4_4_11v61v6ldd9g0y9.R.iget(2502)!=0|true))||(__CLR4_4_11v61v6ldd9g0y9.R.iget(2503)==0&false))) {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2504);test = true;
        } }else {{
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2505);String msg = "validate('" + regEx + "') did not match " + content;
            __CLR4_4_11v61v6ldd9g0y9.R.inc(2506);LOGGER.log(msg, LogLevel.WARN);
        }
        }__CLR4_4_11v61v6ldd9g0y9.R.inc(2507);return test;
    }finally{__CLR4_4_11v61v6ldd9g0y9.R.flushNeeded();}}
}
