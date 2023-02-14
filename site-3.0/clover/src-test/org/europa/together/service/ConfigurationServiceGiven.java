/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import com.tngtech.jgiven.Stage;
import java.sql.ResultSet;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import static org.europa.together.service.ConfigurationServiceScenarioIT.CONNECTION;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * JGiven PreConditions for ConfigurationService Test Scenarios.
 */
@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class ConfigurationServiceGiven extends Stage<ConfigurationServiceGiven> {public static class __CLR4_4_13wb3wbldd9g15k{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5063,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(ConfigurationServiceGiven.class);
    private static final String SQL_FILE
            = "org/europa/together/sql/configuration-test.sql";

    public ConfigurationServiceGiven service_has_database_connection() {try{__CLR4_4_13wb3wbldd9g15k.R.inc(5051);
        __CLR4_4_13wb3wbldd9g15k.R.inc(5052);try {
            __CLR4_4_13wb3wbldd9g15k.R.inc(5053);assertTrue(CONNECTION.connect("test"));
        } catch (Exception ex) {
            __CLR4_4_13wb3wbldd9g15k.R.inc(5054);LOGGER.catchException(ex);
        }
        __CLR4_4_13wb3wbldd9g15k.R.inc(5055);return self();
    }finally{__CLR4_4_13wb3wbldd9g15k.R.flushNeeded();}}

    public ConfigurationServiceGiven database_is_populated() {try{__CLR4_4_13wb3wbldd9g15k.R.inc(5056);
        __CLR4_4_13wb3wbldd9g15k.R.inc(5057);try {
            __CLR4_4_13wb3wbldd9g15k.R.inc(5058);assertTrue(CONNECTION.executeSqlFromClasspath(SQL_FILE));
            __CLR4_4_13wb3wbldd9g15k.R.inc(5059);ResultSet results
                    = CONNECTION.executeQuery("SELECT * FROM app_config WHERE modul_name='Module_A';");
            __CLR4_4_13wb3wbldd9g15k.R.inc(5060);assertEquals(10, CONNECTION.countResultSets(results));

        } catch (Exception ex) {
            __CLR4_4_13wb3wbldd9g15k.R.inc(5061);LOGGER.catchException(ex);
        }
        __CLR4_4_13wb3wbldd9g15k.R.inc(5062);return self();
    }finally{__CLR4_4_13wb3wbldd9g15k.R.flushNeeded();}}
}
