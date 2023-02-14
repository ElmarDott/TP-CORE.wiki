/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import com.tngtech.jgiven.junit5.ScenarioTest;
import java.io.File;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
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
public class LoggingServiceScenarioIT extends
        ScenarioTest<LoggingServiceGiven, LoggingServiceAction, LoggingServiceOutcome> {public static class __CLR4_4_1407407ldd9g161{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5228,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(ConfigurationServiceScenarioIT.class);

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_1407407ldd9g161.R.inc(5191);
        __CLR4_4_1407407ldd9g161.R.inc(5192);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
        __CLR4_4_1407407ldd9g161.R.inc(5193);boolean check = true;

        __CLR4_4_1407407ldd9g161.R.inc(5194);LOGGER.log("Assumption terminated. TestSuite execution: " + check, LogLevel.TRACE);
        __CLR4_4_1407407ldd9g161.R.inc(5195);Assumptions.assumeTrue(check);
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_1407407ldd9g161.R.inc(5196);
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_1407407ldd9g161.R.inc(5197);
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_1407407ldd9g161.R.inc(5198);
        __CLR4_4_1407407ldd9g161.R.inc(5199);File config = new File(Constraints.SYSTEM_APP_DIR + "/logback.xml");
        __CLR4_4_1407407ldd9g161.R.inc(5200);if ((((config.exists())&&(__CLR4_4_1407407ldd9g161.R.iget(5201)!=0|true))||(__CLR4_4_1407407ldd9g161.R.iget(5202)==0&false))) {{
            __CLR4_4_1407407ldd9g161.R.inc(5203);config.delete();
        }
        }__CLR4_4_1407407ldd9g161.R.inc(5204);LOGGER.log("TEST CASE TERMINATED. \n", LogLevel.TRACE);
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void testConstructor() {try{__CLR4_4_1407407ldd9g161.R.inc(5205);
        __CLR4_4_1407407ldd9g161.R.inc(5206);assertThat(LoggingService.class, hasValidBeanConstructor());
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}

    @Test
    void scenario_copyConfigurationFile() {try{__CLR4_4_1407407ldd9g161.R.inc(5207);
        __CLR4_4_1407407ldd9g161.R.inc(5208);LOGGER.log("Scenario A: Copy the XML Configuration File", LogLevel.DEBUG);

        __CLR4_4_1407407ldd9g161.R.inc(5209);try {
            // PreCondition
            __CLR4_4_1407407ldd9g161.R.inc(5210);given().application_directory_is_clean()
                    .and().read_configuration_from_classpath();

            // Invariant
            __CLR4_4_1407407ldd9g161.R.inc(5211);when().create_configuration();

            //PostCondition
            __CLR4_4_1407407ldd9g161.R.inc(5212);then().configuration_is_present_in_application_directory();
        } catch (Exception ex) {
            __CLR4_4_1407407ldd9g161.R.inc(5213);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}

    @Test
    void scenario_readConfiguration() {try{__CLR4_4_1407407ldd9g161.R.inc(5214);
        __CLR4_4_1407407ldd9g161.R.inc(5215);LOGGER.log("Scenario B: Read Configuration file.", LogLevel.DEBUG);

        __CLR4_4_1407407ldd9g161.R.inc(5216);try {
            // PreCondition
            __CLR4_4_1407407ldd9g161.R.inc(5217);given().configuration_is_present_in_application_directory();

            // Invariant
            __CLR4_4_1407407ldd9g161.R.inc(5218);when().read_configuration();

            //PostCondition
            __CLR4_4_1407407ldd9g161.R.inc(5219);then().configuration_is_readed();
        } catch (Exception ex) {
            __CLR4_4_1407407ldd9g161.R.inc(5220);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}

    @Test
    void scenario_writeConfiguration() {try{__CLR4_4_1407407ldd9g161.R.inc(5221);
        __CLR4_4_1407407ldd9g161.R.inc(5222);LOGGER.log("Scenario C: Write Configuration file.", LogLevel.DEBUG);

        __CLR4_4_1407407ldd9g161.R.inc(5223);try {
            // PreCondition
            __CLR4_4_1407407ldd9g161.R.inc(5224);given().configuration_is_present_in_application_directory();

            // Invariant
            __CLR4_4_1407407ldd9g161.R.inc(5225);when().write_configuration();

            //PostCondition
            __CLR4_4_1407407ldd9g161.R.inc(5226);then().configuration_is_updated();
        } catch (Exception ex) {
            __CLR4_4_1407407ldd9g161.R.inc(5227);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1407407ldd9g161.R.flushNeeded();}}
}
