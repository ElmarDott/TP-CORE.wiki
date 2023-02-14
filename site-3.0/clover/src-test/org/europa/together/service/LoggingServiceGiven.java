/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import com.tngtech.jgiven.Stage;
import java.io.File;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * JGiven PreConditions for LoggingService Test Scenarios.
 */
@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class LoggingServiceGiven extends Stage<LoggingServiceGiven> {public static class __CLR4_4_13yu3yuldd9g15v{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5170,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(LoggingServiceGiven.class);

    private final String configFile = Constraints.SYSTEM_APP_DIR + "/logback.xml";

    public LoggingServiceGiven read_configuration_from_classpath() {try{__CLR4_4_13yu3yuldd9g15v.R.inc(5142);
        __CLR4_4_13yu3yuldd9g15v.R.inc(5143);try {
            __CLR4_4_13yu3yuldd9g15v.R.inc(5144);assertNotNull(this.getClass().getClassLoader().getResourceAsStream("logback.xml"));
            __CLR4_4_13yu3yuldd9g15v.R.inc(5145);LOGGER.log("logback.xml in classpath present.", LogLevel.DEBUG);
        } catch (Exception ex) {
            __CLR4_4_13yu3yuldd9g15v.R.inc(5146);LOGGER.catchException(ex);
        }
        __CLR4_4_13yu3yuldd9g15v.R.inc(5147);return self();
    }finally{__CLR4_4_13yu3yuldd9g15v.R.flushNeeded();}}

    public LoggingServiceGiven application_directory_is_clean() {try{__CLR4_4_13yu3yuldd9g15v.R.inc(5148);
        __CLR4_4_13yu3yuldd9g15v.R.inc(5149);try {
            __CLR4_4_13yu3yuldd9g15v.R.inc(5150);File config = new File(configFile);

            __CLR4_4_13yu3yuldd9g15v.R.inc(5151);if ((((config != null)&&(__CLR4_4_13yu3yuldd9g15v.R.iget(5152)!=0|true))||(__CLR4_4_13yu3yuldd9g15v.R.iget(5153)==0&false))) {{
                __CLR4_4_13yu3yuldd9g15v.R.inc(5154);assertFalse(config.exists());

            } }else {{
                __CLR4_4_13yu3yuldd9g15v.R.inc(5155);LOGGER.log("Directory is not clean. Configuration file logback.xml detected.", LogLevel.DEBUG);
                __CLR4_4_13yu3yuldd9g15v.R.inc(5156);assertTrue(false);
            }

        }} catch (Exception ex) {
            __CLR4_4_13yu3yuldd9g15v.R.inc(5157);LOGGER.catchException(ex);
        }
        __CLR4_4_13yu3yuldd9g15v.R.inc(5158);return self();
    }finally{__CLR4_4_13yu3yuldd9g15v.R.flushNeeded();}}

    public LoggingServiceGiven configuration_is_present_in_application_directory() {try{__CLR4_4_13yu3yuldd9g15v.R.inc(5159);

        __CLR4_4_13yu3yuldd9g15v.R.inc(5160);try {
            __CLR4_4_13yu3yuldd9g15v.R.inc(5161);if ((((new File(configFile).exists())&&(__CLR4_4_13yu3yuldd9g15v.R.iget(5162)!=0|true))||(__CLR4_4_13yu3yuldd9g15v.R.iget(5163)==0&false))) {{
                __CLR4_4_13yu3yuldd9g15v.R.inc(5164);assertTrue(true);
            } }else {{
                __CLR4_4_13yu3yuldd9g15v.R.inc(5165);LoggingService loggingService = new LoggingService();
                __CLR4_4_13yu3yuldd9g15v.R.inc(5166);loggingService.createLogConfiguration();
                __CLR4_4_13yu3yuldd9g15v.R.inc(5167);assertTrue(new File(configFile).exists());
            }
        }} catch (Exception ex) {
            __CLR4_4_13yu3yuldd9g15v.R.inc(5168);LOGGER.catchException(ex);
        }
        __CLR4_4_13yu3yuldd9g15v.R.inc(5169);return self();
    }finally{__CLR4_4_13yu3yuldd9g15v.R.flushNeeded();}}

}
