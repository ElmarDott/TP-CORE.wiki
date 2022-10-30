/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import com.tngtech.jgiven.junit5.ScenarioTest;
import java.sql.SQLException;
import org.europa.together.application.JdbcActions;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class ConfigurationServiceScenarioIT extends
        ScenarioTest<ConfigurationServiceGiven, ConfigurationServiceAction, ConfigurationServiceOutcome> {public static class __CLR4_4_13xd3xdl9ujsbj2{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,5117,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(ConfigurationServiceScenarioIT.class);
    public static DatabaseActions CONNECTION = new JdbcActions();

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5089);
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5090);Assumptions.assumeTrue(CONNECTION.connect("test"));

        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5091);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5092);
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5093);try {
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5094);CONNECTION.executeQuery("TRUNCATE TABLE app_config;");
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5095);LOGGER.log("TEST SUITE TERMINATED.", LogLevel.TRACE);
        } catch (Exception ex) {
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5096);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5097);
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() throws SQLException {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5098);
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5099);CONNECTION.executeQuery("TRUNCATE TABLE app_config;");
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5100);LOGGER.log("TEST CASE TERMINATED. \n", LogLevel.TRACE);
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void testConstructor() {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5101);
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5102);assertThat(ConfigurationService.class, hasValidBeanConstructor());
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}

    @Test
    void scenario_resetModuleToDefault() {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5103);
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5104);LOGGER.log("Scenario A: Reset a full module to the default entries.", LogLevel.DEBUG);

        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5105);try {
            // PreCondition
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5106);given().service_has_database_connection()
                    .and().database_is_populated();

            // Invariant
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5107);when().reset_module_to_default();

            //PostCondition
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5108);then().check_default_entries();
        } catch (Exception ex) {
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5109);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}

    @Test
    void scenario_filterMandatoryFieldsOfConfigSet() {try{__CLR4_4_13xd3xdl9ujsbj2.R.inc(5110);
        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5111);LOGGER.log("Scenario B: Filter the mandatory fields of a config set.", LogLevel.DEBUG);

        __CLR4_4_13xd3xdl9ujsbj2.R.inc(5112);try {
            // PreCondition
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5113);given().service_has_database_connection()
                    .and().database_is_populated();

            // Invariant
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5114);when().filter_mandatory_fields_of_configSet();

            //PostCondition
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5115);then().check_mandantory_entries();
        } catch (Exception ex) {
            __CLR4_4_13xd3xdl9ujsbj2.R.inc(5116);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_13xd3xdl9ujsbj2.R.flushNeeded();}}
}
