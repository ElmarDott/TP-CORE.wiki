/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.util.ArrayList;
import java.util.List;
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.JpaPagination;
import org.europa.together.domain.LogLevel;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class ConfigurationHbmDAOTest {static class __CLR4_4_11xo1xoldd9g0zz{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,2741,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ConfigurationHbmDAOTest.class);

    private static final String FLUSH_TABLE
            = "TRUNCATE TABLE " + ConfigurationDO.TABLE_NAME + ";";
    private static final String FILE
            = "org/europa/together/sql/configuration-test.sql";

    @Autowired
    private ConfigurationDAO configurationDAO;

    private ConfigurationDO configDO;
    private static DatabaseActions jdbcActions = new JdbcActions();

    public ConfigurationHbmDAOTest() {try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2508);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2509);configDO = new ConfigurationDO();
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2510);configDO.setUuid("QWERTZ");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2511);configDO.setKey("key");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2512);configDO.setValue("no value");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2513);configDO.setDefaultValue("DEFAULT");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2514);configDO.setConfigurationSet("confSet");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2515);configDO.setModulName("MOD");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2516);configDO.setVersion("1.0");
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2517);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2518);Assumptions.assumeTrue(jdbcActions.connect("test"));

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2519);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2520);jdbcActions.executeSqlFromClasspath(FILE);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2521);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2522);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2523);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2524);jdbcActions.executeSqlFromClasspath(FILE);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() throws Exception {try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2525);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2526);jdbcActions.executeQuery(FLUSH_TABLE);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2527);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2528);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x1y8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2528,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x1y8(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2528);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2529);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2530);assertThat(ConfigurationHbmDAO.class, hasValidBeanConstructor());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void countEntries() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2531);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1j6na941yb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.countEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2531,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1j6na941yb(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2531);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2532);LOGGER.log("TEST CASE: countEntries", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2533);assertEquals(14, configurationDAO.countAllElements());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void listAll() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2534);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1drccfq1ye();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.listAll",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2534,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1drccfq1ye(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2534);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2535);LOGGER.log("TEST CASE: listAll", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2536);JpaPagination seekElement = new JpaPagination("uuid");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2537);seekElement.setPageSize(25);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2538);List<ConfigurationDO> result = configurationDAO.listAllElements(seekElement);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2539);assertEquals(14, result.size());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getPrimaryKeyOfObject() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2540);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1nsu7n41yk();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getPrimaryKeyOfObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2540,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1nsu7n41yk(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2540);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2541);LOGGER.log("TEST CASE: getPrimaryKeyOfObject", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2542);assertEquals("QWERTZ", configurationDAO.getPrimaryKeyOfObject(configDO));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failGetPrimaryKeyOfObject() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2543);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1l3g13i1yn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failGetPrimaryKeyOfObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2543,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1l3g13i1yn(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2543);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2544);LOGGER.log("TEST CASE: failGetPrimaryKeyOfObject", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2545);assertNull(configurationDAO.getPrimaryKeyOfObject(null));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void find() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2546);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1sfy5nk1yq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.find",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2546,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1sfy5nk1yq(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2546);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2547);LOGGER.log("TEST CASE: find", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2548);ConfigurationDO config = configurationDAO.find("88888888-4444-4444-4444-cccccccccc");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2549);assertEquals("key", config.getKey());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void findNotExist() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2550);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1z3j2hw1yu();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.findNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2550,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1z3j2hw1yu(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2550);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2551);LOGGER.log("TEST CASE: findNotExist", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2552);assertNull(configurationDAO.find("NotExist"));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failFind() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2553);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1o1gwiq1yx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failFind",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2553,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1o1gwiq1yx() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2553);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2554);LOGGER.log("TEST CASE: failFind", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2555);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2556);configurationDAO.find(null);
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void create() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2557);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_173nel1z1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.create",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2557,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_173nel1z1() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2557);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2558);LOGGER.log("TEST CASE: create", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2559);configurationDAO.create(configDO);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2560);assertEquals(configDO, configurationDAO.find("QWERTZ"));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failCreate() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2561);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vja3wf1z5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failCreate",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2561,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vja3wf1z5() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2561);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2562);LOGGER.log("TEST CASE: failCreate", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2563);assertFalse(configurationDAO.create(null));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void update() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2564);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qnz4kw1z8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.update",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2564,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qnz4kw1z8() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2564);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2565);LOGGER.log("TEST CASE: update", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2566);assertTrue(configurationDAO.create(configDO));
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2567);configDO.setValue("changed value");

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2568);configurationDAO.update("QWERTZ", configDO);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2569);assertEquals("changed value", configurationDAO.find("QWERTZ").getValue());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void updateNotExist() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2570);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1y4prhw1ze();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.updateNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2570,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1y4prhw1ze() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2570);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2571);LOGGER.log("TEST CASE: updateNotExist", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2572);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2573);configurationDAO.update("NotExist", configDO);
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failUpdate() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2574);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14o7bwy1zi();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failUpdate",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2574,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14o7bwy1zi() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2574);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2575);LOGGER.log("TEST CASE: failUpdate", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2576);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2577);configurationDAO.update(null, configDO);
        });
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2578);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2579);configurationDAO.update("", null);
        });
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2580);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2581);configurationDAO.update(null, null);
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void delete() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2582);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xnzr821zq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.delete",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2582,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xnzr821zq() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2582);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2583);LOGGER.log("TEST CASE: delete", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2584);configurationDAO.create(configDO);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2585);assertNotNull(configurationDAO.find("QWERTZ"));

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2586);configurationDAO.delete(configDO.getUuid());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2587);assertNull(configurationDAO.find(configDO.getUuid()));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void deleteNotExist() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2588);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1cewr9y1zw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.deleteNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2588,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1cewr9y1zw() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2588);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2589);LOGGER.log("TEST CASE: deleteNotExist", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2590);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2591);configurationDAO.delete("notExist");
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failDelete() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2592);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12btaq8200();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failDelete",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2592,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12btaq8200() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2592);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2593);LOGGER.log("TEST CASE: failDelete", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2594);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2595);configurationDAO.delete(null);
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void serilizeJsonasObject() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2596);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1knuh75204();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.serilizeJsonasObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2596,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1knuh75204() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2596);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2597);LOGGER.log("TEST CASE: serilizeAsJson", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2598);String json
                = "{\"uuid\":\"QWERTZ\",\"key\":\"key\",\"value\":\"no value\",\"defaultValue\":\"DEFAULT\",\"modulName\":\"MOD\",\"version\":\"1.0\",\"configurationSet\":\"confSet\",\"deprecated\":false,\"mandatory\":false,\"comment\":null}";
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2599);assertEquals(json, configurationDAO.serializeAsJson(configDO));
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void deserializeJsonAsObject() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2600);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1jgrse9208();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.deserializeJsonAsObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2600,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1jgrse9208() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2600);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2601);LOGGER.log("TEST CASE: deserilizeJsonAsObject", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2602);String json
                = "{\"uuid\":\"QWERTZ\",\"key\":\"key\",\"value\":\"no value\",\"defaultValue\":\"DEFAULT\",\"modulName\":\"MOD\",\"version\":\"1.0\",\"configurationSet\":\"confSet\",\"deprecated\":false,\"mandatory\":false,\"comment\":null}";
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2603);ConfigurationDO deserialize
                = configurationDAO.deserializeJsonAsObject(json, ConfigurationDO.class);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2604);assertEquals(configDO, deserialize);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void deserializeJsonAsObjectList() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2605);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_112rszn20d();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.deserializeJsonAsObjectList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2605,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_112rszn20d() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2605);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2606);LOGGER.log("TEST CASE: deserializeJsonAsObjectList", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2607);String json
                = "["
                + "{\"uuid\":\"QWERTZ\",\"key\":\"key\",\"value\":\"no value\",\"defaultValue\":\"DEFAULT\",\"modulName\":\"MOD\",\"version\":\"1.0\",\"configurationSet\":\"confSet\",\"deprecated\":false,\"mandatory\":false,\"comment\":null}"
                + "]";
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2608);assertEquals(1, configurationDAO.deserializeJsonAsList(json).size());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getConfigurationByKey() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2609);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_176qnan20h();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getConfigurationByKey",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2609,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_176qnan20h(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2609);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2610);LOGGER.log("TEST CASE: getConfigurationByKey", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2611);ConfigurationDO config = configurationDAO.getConfigurationByKey("key", "Module_A", "2.0.1");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2612);assertEquals("Y.1", config.getValue());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getConfigurationByKeyNoExist() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2613);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fqjf9120l();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getConfigurationByKeyNoExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2613,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fqjf9120l() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2613);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2614);LOGGER.log("TEST CASE: getConfigurationByKeyNoExist", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2615);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2616);configurationDAO.getConfigurationByKey("noope", "Module", "1");
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getValueByKey() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2617);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1uxhdqk20p();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getValueByKey",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2617,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1uxhdqk20p(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2617);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2618);LOGGER.log("TEST CASE: getValueByKey", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2619);String value = configurationDAO.getValueByKey("key", "Module_A", "2.0.1");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2620);assertEquals("Y.1", value);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getValueByKeyNoExist() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2621);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1d75fu820t();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getValueByKeyNoExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2621,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1d75fu820t() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2621);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2622);LOGGER.log("TEST CASE: getValueByKeyNoExist", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2623);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2624);configurationDAO.getValueByKey("key", "Module", "1");
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getValueByKeyFallbackToDefault() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2625);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1edaplu20x();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getValueByKeyFallbackToDefault",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2625,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1edaplu20x(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2625);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2626);LOGGER.log("TEST CASE: getValueByKeyFallbackToDefault", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2627);String value = configurationDAO.getValueByKey("key", "Module", "1.0.1");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2628);assertEquals("default entry", value);
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void restoreKeyToDefault() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2629);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1koy8lg211();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.restoreKeyToDefault",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2629,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1koy8lg211() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2629);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2630);LOGGER.log("TEST CASE: restoreKeyToDefault", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2631);ConfigurationDO before = configurationDAO.getConfigurationByKey("key", "Module_A", "2.0");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2632);assertEquals("6ff62a22-9820-406d-b55a-a86fa1c5a033", before.getUuid());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2633);assertEquals("Y.1", before.getValue());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2634);assertEquals("Y", before.getDefaultValue());

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2635);configurationDAO.restoreKeyToDefault(before);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2636);ConfigurationDO after = configurationDAO.getConfigurationByKey("key", "Module_A", "2.0");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2637);assertEquals("6ff62a22-9820-406d-b55a-a86fa1c5a033", after.getUuid());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2638);assertEquals("Y", after.getValue());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2639);assertEquals("Y", after.getDefaultValue());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failRestoreKeyToDefault() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2640);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15nt8aq21c();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failRestoreKeyToDefault",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2640,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15nt8aq21c() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2640);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2641);LOGGER.log("TEST CASE: failRestoreKeyToDefault", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2642);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2643);ConfigurationDO entry = new ConfigurationDO();
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2644);entry.setKey("NOT-EXIST");
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2645);entry.setModulName("no-module");
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2646);configurationDAO.restoreKeyToDefault(entry);
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getAllSetEntries() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2647);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1r6bd1c21j();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getAllSetEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2647,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1r6bd1c21j(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2647);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2648);LOGGER.log("TEST CASE: getAllSetEntries", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2649);List<ConfigurationDO> set
                = configurationDAO.getAllConfigurationSetEntries("Module_A", "1.0", "Set_1");

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2650);assertEquals(3, set.size());

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2651);for (ConfigurationDO entry : set) {{
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2652);if ((((entry.getUuid().equals("7127260b-ded6-4fab-a7d8-e09fd91bc2bc"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2653)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2654)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2655);assertEquals("a", entry.getDefaultValue());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2656);if ((((entry.getUuid().equals("2fedf7e2-ef5e-41da-a82f-eb22e40a02b7"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2657)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2658)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2659);assertEquals("b", entry.getDefaultValue());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2660);if ((((entry.getUuid().equals("e2a14186-4d63-4596-b8f0-419ca095830f"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2661)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2662)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2663);assertEquals("c", entry.getDefaultValue());
            }
        }}
    }}finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getHistoryOfAEntry() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2664);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15chhv7220();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getHistoryOfAEntry",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2664,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15chhv7220(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2664);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2665);LOGGER.log("TEST CASE: getHistoryOfAEntry", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2666);List<ConfigurationDO> set
                = configurationDAO.getHistoryOfAEntry("Module_A", "key", "none");

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2667);assertEquals(6, set.size());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2668);for (ConfigurationDO entry : set) {{
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2669);if ((((entry.getUuid().equals("69173a15-185f-4338-ab49-5de2c704d029"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2670)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2671)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2672);assertEquals("1.0", entry.getVersion());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2673);if ((((entry.getUuid().equals("b82ea5d2-f682-4309-b229-f6fe835bf69c"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2674)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2675)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2676);assertEquals("1.1", entry.getVersion());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2677);if ((((entry.getUuid().equals("1e6c8151-831c-4eae-97fb-3c60846ba2a0"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2678)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2679)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2680);assertEquals("1.2", entry.getVersion());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2681);if ((((entry.getUuid().equals("1a59f6fd-0300-40b1-ad41-5b77e3766b50"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2682)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2683)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2684);assertEquals("1.3", entry.getVersion());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2685);if ((((entry.getUuid().equals("6ff62a22-9820-406d-b55a-a86fa1c5a033"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2686)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2687)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2688);assertEquals("2.0", entry.getVersion());
            }
            }__CLR4_4_11xo1xoldd9g0zz.R.inc(2689);if ((((entry.getUuid().equals("1de21a70-591b-4af8-8706-fc5581e90b0a"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2690)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2691)==0&false))) {{
                __CLR4_4_11xo1xoldd9g0zz.R.inc(2692);assertEquals("2.0.1", entry.getVersion());
            }
        }}
    }}finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void updateConfigurationEntries() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2693);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1oddekq22t();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.updateConfigurationEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2693,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1oddekq22t() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2693);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2694);LOGGER.log("TEST CASE: updateConfigurationEntries", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2695);List<ConfigurationDO> set
                = configurationDAO.getAllConfigurationSetEntries("Module_B", "1.0", "Set_2");

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2696);LOGGER.log(set.get(0).toString(), LogLevel.DEBUG);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2697);LOGGER.log(set.get(1).toString(), LogLevel.DEBUG);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2698);LOGGER.log(set.get(2).toString(), LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2699);assertEquals(3, set.size());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2700);ConfigurationDO a = set.get(0);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2701);ConfigurationDO b = set.get(1);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2702);ConfigurationDO c = set.get(2);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2703);assertEquals("d", a.getDefaultValue());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2704);assertEquals("f", b.getDefaultValue());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2705);assertEquals("e", c.getDefaultValue());

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2706);a.setValue("a_01");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2707);b.setValue("a_02");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2708);c.setValue("a_03");

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2709);List<ConfigurationDO> newSet = new ArrayList<>();
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2710);newSet.add(a);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2711);newSet.add(b);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2712);newSet.add(c);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2713);configurationDAO.updateConfigurationEntries(newSet);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2714);assertEquals("a_01", configurationDAO.find(a.getUuid()).getValue());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2715);assertEquals("a_02", configurationDAO.find(b.getUuid()).getValue());
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2716);assertEquals("a_03", configurationDAO.find(c.getUuid()).getValue());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void failUpdateConfigurationEntries() throws Exception {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2717);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19czmdk23h();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.failUpdateConfigurationEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2717,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19czmdk23h() throws Exception{try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2717);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2718);LOGGER.log("TEST CASE: failUpdateConfigurationEntries", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2719);ConfigurationDO entry = new ConfigurationDO();
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2720);entry.setKey("NOT-EXIST");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2721);entry.setModulName("no-module");

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2722);List<ConfigurationDO> set = new ArrayList<>();
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2723);set.add(entry);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2724);assertThrows(Exception.class, () -> {
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2725);configurationDAO.updateConfigurationEntries(set);
        });
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getDeprecatedEntries() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2726);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15r8f0u23q();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getDeprecatedEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2726,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15r8f0u23q(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2726);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2727);LOGGER.log("TEST CASE: getDeprecatedEntries", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2728);List<ConfigurationDO> result = configurationDAO.getAllDeprecatedEntries();
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2729);assertEquals(2, result.size());

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2730);if ((((result.get(0).getUuid().equals("1de21a70-591b-4af8-8706-fc5581e90b0a"))&&(__CLR4_4_11xo1xoldd9g0zz.R.iget(2731)!=0|true))||(__CLR4_4_11xo1xoldd9g0zz.R.iget(2732)==0&false))) {{
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2733);assertEquals("1de21a70-591b-4af8-8706-fc5581e90b0a", result.get(0).getUuid());
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2734);assertEquals("6ff62a22-9820-406d-b55a-a86fa1c5a033", result.get(1).getUuid());
        } }else {{
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2735);assertEquals("1de21a70-591b-4af8-8706-fc5581e90b0a", result.get(1).getUuid());
            __CLR4_4_11xo1xoldd9g0zz.R.inc(2736);assertEquals("6ff62a22-9820-406d-b55a-a86fa1c5a033", result.get(0).getUuid());
        }
    }}finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}

    @Test
    void getAllModuleEntries() {__CLR4_4_11xo1xoldd9g0zz.R.globalSliceStart(getClass().getName(),2737);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_169tzi8241();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_11xo1xoldd9g0zz.R.rethrow($CLV_t2$);}finally{__CLR4_4_11xo1xoldd9g0zz.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ConfigurationHbmDAOTest.getAllModuleEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2737,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_169tzi8241(){try{__CLR4_4_11xo1xoldd9g0zz.R.inc(2737);
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2738);LOGGER.log("TEST CASE: getAllModuleEntries", LogLevel.DEBUG);

        __CLR4_4_11xo1xoldd9g0zz.R.inc(2739);List<ConfigurationDO> set = configurationDAO.getAllModuleEntries("Module_A");
        __CLR4_4_11xo1xoldd9g0zz.R.inc(2740);assertEquals(10, set.size());
    }finally{__CLR4_4_11xo1xoldd9g0zz.R.flushNeeded();}}
}
