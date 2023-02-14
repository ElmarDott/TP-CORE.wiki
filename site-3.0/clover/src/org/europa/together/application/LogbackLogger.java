/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.File;
import java.util.Arrays;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import org.slf4j.LoggerFactory;

/**
 * Implementation of the Logger as Wrapper for SLF4j and logback Framework.
 */
//@Repository
@java.lang.SuppressWarnings({"fallthrough"}) public class LogbackLogger implements Logger {public static class __CLR4_4_1t2t2ldd9g0se{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1109,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 1L;
    private final String configurationFile = Constraints.SYSTEM_APP_DIR + "/logback.xml";
    private Class<?> instance = null;
    private org.slf4j.Logger logger = null;

    /**
     * Create an instance of the logging class. THe configuration file will be
     * searched in the Directory, where the application is running.<br>
     *
     * @see Logger.SYSTEM_APP_DIR /logback.xml If is no configuration present at
     * this position, the logger use the default configuration in the classpath,
     * with the console appender.
     *
     * @param instance The instance of the logged CLASS
     */
    public LogbackLogger(final Class<?> instance) {try{__CLR4_4_1t2t2ldd9g0se.R.inc(1046);
        __CLR4_4_1t2t2ldd9g0se.R.inc(1047);this.instance = instance;

        //FALLBACK
        __CLR4_4_1t2t2ldd9g0se.R.inc(1048);if ((((new File(configurationFile).exists())&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1049)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1050)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1051);System.setProperty("configurationFile", configurationFile);
        }
    }}finally{__CLR4_4_1t2t2ldd9g0se.R.flushNeeded();}}

    @Override
    public LogLevel log(final String message, final LogLevel level) {try{__CLR4_4_1t2t2ldd9g0se.R.inc(1052);
        __CLR4_4_1t2t2ldd9g0se.R.inc(1053);instanceLogger();
        boolean __CLB4_4_1_bool0=false;__CLR4_4_1t2t2ldd9g0se.R.inc(1054);switch (level) {
            case TRACE:if (!__CLB4_4_1_bool0) {__CLR4_4_1t2t2ldd9g0se.R.inc(1055);__CLB4_4_1_bool0=true;}
                __CLR4_4_1t2t2ldd9g0se.R.inc(1056);logger.trace(message);
                __CLR4_4_1t2t2ldd9g0se.R.inc(1057);break;
            case DEBUG:if (!__CLB4_4_1_bool0) {__CLR4_4_1t2t2ldd9g0se.R.inc(1058);__CLB4_4_1_bool0=true;}
                __CLR4_4_1t2t2ldd9g0se.R.inc(1059);logger.debug(message);
                __CLR4_4_1t2t2ldd9g0se.R.inc(1060);break;
            case INFO:if (!__CLB4_4_1_bool0) {__CLR4_4_1t2t2ldd9g0se.R.inc(1061);__CLB4_4_1_bool0=true;}
                __CLR4_4_1t2t2ldd9g0se.R.inc(1062);logger.info(message);
                __CLR4_4_1t2t2ldd9g0se.R.inc(1063);break;
            case WARN:if (!__CLB4_4_1_bool0) {__CLR4_4_1t2t2ldd9g0se.R.inc(1064);__CLB4_4_1_bool0=true;}
                __CLR4_4_1t2t2ldd9g0se.R.inc(1065);logger.warn(message);
                __CLR4_4_1t2t2ldd9g0se.R.inc(1066);break;
            default:if (!__CLB4_4_1_bool0) {__CLR4_4_1t2t2ldd9g0se.R.inc(1067);__CLB4_4_1_bool0=true;}
                __CLR4_4_1t2t2ldd9g0se.R.inc(1068);logger.error(message);
                __CLR4_4_1t2t2ldd9g0se.R.inc(1069);break;
        }
        __CLR4_4_1t2t2ldd9g0se.R.inc(1070);return level;
    }finally{__CLR4_4_1t2t2ldd9g0se.R.flushNeeded();}}

    @Override
    public LogLevel getConfiguredLogLevel() {try{__CLR4_4_1t2t2ldd9g0se.R.inc(1071);
        __CLR4_4_1t2t2ldd9g0se.R.inc(1072);instanceLogger();
        __CLR4_4_1t2t2ldd9g0se.R.inc(1073);LogLevel level = null;
        __CLR4_4_1t2t2ldd9g0se.R.inc(1074);if ((((logger.isErrorEnabled())&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1075)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1076)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1077);level = LogLevel.ERROR;
        }
        }__CLR4_4_1t2t2ldd9g0se.R.inc(1078);if ((((logger.isWarnEnabled())&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1079)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1080)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1081);level = LogLevel.WARN;
        }
        }__CLR4_4_1t2t2ldd9g0se.R.inc(1082);if ((((logger.isInfoEnabled())&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1083)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1084)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1085);level = LogLevel.INFO;
        }
        }__CLR4_4_1t2t2ldd9g0se.R.inc(1086);if ((((logger.isDebugEnabled())&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1087)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1088)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1089);level = LogLevel.DEBUG;
        }
        }__CLR4_4_1t2t2ldd9g0se.R.inc(1090);if ((((logger.isTraceEnabled())&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1091)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1092)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1093);level = LogLevel.TRACE;
        }
        }__CLR4_4_1t2t2ldd9g0se.R.inc(1094);return level;
    }finally{__CLR4_4_1t2t2ldd9g0se.R.flushNeeded();}}

    @Override
    public String catchException(final Exception ex) {try{__CLR4_4_1t2t2ldd9g0se.R.inc(1095);
        __CLR4_4_1t2t2ldd9g0se.R.inc(1096);instanceLogger();
        __CLR4_4_1t2t2ldd9g0se.R.inc(1097);String exceptionType = ex.getClass().getSimpleName();
        __CLR4_4_1t2t2ldd9g0se.R.inc(1098);logger.error(exceptionType + ": " + ex.getMessage());
        __CLR4_4_1t2t2ldd9g0se.R.inc(1099);if ((((exceptionType.equals("NullPointerException"))&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1100)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1101)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1102);logger.error(Arrays.toString(ex.getStackTrace()));
        }
        }__CLR4_4_1t2t2ldd9g0se.R.inc(1103);return ex.getMessage();
    }finally{__CLR4_4_1t2t2ldd9g0se.R.flushNeeded();}}

    private void instanceLogger() {try{__CLR4_4_1t2t2ldd9g0se.R.inc(1104);
        __CLR4_4_1t2t2ldd9g0se.R.inc(1105);if ((((logger == null)&&(__CLR4_4_1t2t2ldd9g0se.R.iget(1106)!=0|true))||(__CLR4_4_1t2t2ldd9g0se.R.iget(1107)==0&false))) {{
            __CLR4_4_1t2t2ldd9g0se.R.inc(1108);logger = LoggerFactory.getILoggerFactory().getLogger(instance.getName());
        }
    }}finally{__CLR4_4_1t2t2ldd9g0se.R.flushNeeded();}}
}
