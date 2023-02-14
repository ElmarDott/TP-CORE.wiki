/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import com.tngtech.jgiven.Stage;
import java.io.File;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.utils.Constraints;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * JGiven PostConditions for LoggingService Test Scenarios.
 */
@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class LoggingServiceOutcome extends Stage<LoggingServiceOutcome> {public static class __CLR4_4_13zm3zmldd9g15y{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5191,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(LoggingServiceOutcome.class);

    private String configFile = Constraints.SYSTEM_APP_DIR + "/logback.xml";
    private LoggingService loggingService = new LoggingService();

    public LoggingServiceOutcome configuration_is_present_in_application_directory() {try{__CLR4_4_13zm3zmldd9g15y.R.inc(5170);

        __CLR4_4_13zm3zmldd9g15y.R.inc(5171);try {
            __CLR4_4_13zm3zmldd9g15y.R.inc(5172);File config = new File(configFile);
            __CLR4_4_13zm3zmldd9g15y.R.inc(5173);assertTrue(config.exists());
        } catch (Exception ex) {
            __CLR4_4_13zm3zmldd9g15y.R.inc(5174);LOGGER.catchException(ex);
        }
        __CLR4_4_13zm3zmldd9g15y.R.inc(5175);return self();
    }finally{__CLR4_4_13zm3zmldd9g15y.R.flushNeeded();}}

    public LoggingServiceOutcome configuration_is_readed() {try{__CLR4_4_13zm3zmldd9g15y.R.inc(5176);

        __CLR4_4_13zm3zmldd9g15y.R.inc(5177);try {
            __CLR4_4_13zm3zmldd9g15y.R.inc(5178);String config = loggingService.readLogConfiguration(configFile);
            __CLR4_4_13zm3zmldd9g15y.R.inc(5179);assertTrue(config.contains("Logback Configuration Template"));
        } catch (Exception ex) {
            __CLR4_4_13zm3zmldd9g15y.R.inc(5180);LOGGER.catchException(ex);
        }
        __CLR4_4_13zm3zmldd9g15y.R.inc(5181);return self();
    }finally{__CLR4_4_13zm3zmldd9g15y.R.flushNeeded();}}

    public LoggingServiceOutcome configuration_is_updated() {try{__CLR4_4_13zm3zmldd9g15y.R.inc(5182);

        __CLR4_4_13zm3zmldd9g15y.R.inc(5183);try {
            __CLR4_4_13zm3zmldd9g15y.R.inc(5184);String oldConfig = loggingService.readLogConfiguration(configFile);
            __CLR4_4_13zm3zmldd9g15y.R.inc(5185);String newConfig = loggingService.readLogConfiguration(Constraints.SYSTEM_APP_DIR + "/target/logback.xml");

            __CLR4_4_13zm3zmldd9g15y.R.inc(5186);assertTrue(oldConfig.contains("Logback Configuration Template"));
            __CLR4_4_13zm3zmldd9g15y.R.inc(5187);assertTrue(newConfig.contains("com.tngtech.jgiven"));
            __CLR4_4_13zm3zmldd9g15y.R.inc(5188);assertNotEquals(newConfig, oldConfig);

        } catch (Exception ex) {
            __CLR4_4_13zm3zmldd9g15y.R.inc(5189);LOGGER.catchException(ex);
        }
        __CLR4_4_13zm3zmldd9g15y.R.inc(5190);return self();
    }finally{__CLR4_4_13zm3zmldd9g15y.R.flushNeeded();}}
}
