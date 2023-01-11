/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.sql.ResultSet;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.domain.JdbcConnection;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})
public class JdbcActionsTest {static class __CLR4_4_12ma2mal9ujsbf2{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,3469,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(JdbcActionsTest.class);

    private final String sql_create
            = "CREATE TABLE IF NOT EXISTS test (column_01 int, column_02 char(255));";
    private final String sql_drop = "DROP TABLE IF EXISTS test;";

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3394);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3395);Assumptions.assumeTrue(true);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3396);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3397);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3398);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3399);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3400);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3401);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3402);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x2mi();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3402,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x2mi(){try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3402);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3403);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3404);assertThat(JdbcActions.class, hasValidBeanConstructor());
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void connect() {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3405);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ap6k1d2ml();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.connect",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3405,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ap6k1d2ml(){try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3405);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3406);LOGGER.log("TEST CASE: connect", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3407);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3408);assertTrue(dbms.connect("test"));
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void failConnect() {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3409);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xn74c32mp();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.failConnect",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3409,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xn74c32mp(){try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3409);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3410);LOGGER.log("TEST CASE: failConnect", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3411);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3412);assertFalse(dbms.connect(Constraints.SYSTEM_APP_DIR
                + "/target/test-classes/"
                + "org/europa/together/properties/jdbc-test-fail.properties"));
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void fallbackLoadProperties() {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3413);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1nr2lsu2mt();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.fallbackLoadProperties",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3413,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1nr2lsu2mt(){try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3413);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3414);LOGGER.log("TEST CASE: fallbackLoadProperties", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3415);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3416);assertTrue(dbms.connect(null));
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void executeQuery() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3417);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1muc69y2mx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.executeQuery",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3417,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1muc69y2mx() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3417);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3418);LOGGER.log("TEST CASE: executeQuery", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3419);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3420);dbms.connect("test");

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3421);assertNull(dbms.executeQuery(sql_drop));
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3422);assertNull(dbms.executeQuery(sql_create));
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3423);dbms.executeQuery(sql_drop);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void failExecuteQuery() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3424);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_161rww82n4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.failExecuteQuery",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3424,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_161rww82n4() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3424);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3425);LOGGER.log("TEST CASE: failExecuteQuery", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3426);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3427);dbms.connect("test");
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3428);assertThrows(Exception.class, () -> {
            __CLR4_4_12ma2mal9ujsbf2.R.inc(3429);dbms.executeQuery("SELECT * FROM foo;");
        });
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void failExecuteQueryNoConnection() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3430);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1413r492na();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.failExecuteQueryNoConnection",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3430,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1413r492na() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3430);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3431);LOGGER.log("TEST CASE: failExecuteQuery", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3432);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3433);assertNull(dbms.executeQuery("SELECT * FROM foo;"));
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void executeSqlFileFromClasspath() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3434);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11v3s6d2ne();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.executeSqlFileFromClasspath",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3434,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11v3s6d2ne() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3434);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3435);LOGGER.log("TEST CASE: executeSqlFileFromClasspath", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3436);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3437);dbms.connect("test");
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3438);dbms.executeQuery(sql_drop);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3439);String file = "org/europa/together/sql/test.sql";
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3440);assertTrue(dbms.executeSqlFromClasspath(file));
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3441);dbms.executeQuery(sql_drop);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void sqlFileNotFound() {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3442);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1y68ulc2nm();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.sqlFileNotFound",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3442,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1y68ulc2nm(){try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3442);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3443);LOGGER.log("TEST CASE: sqlFileNotFound", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3444);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3445);dbms.connect("test");
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3446);String file = "org/europa/together/sql/file-not-exist.sql";
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3447);assertFalse(dbms.executeSqlFromClasspath(file));
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void getResultSet() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3448);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_14j2oxi2ns();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.getResultSet",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3448,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_14j2oxi2ns() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3448);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3449);LOGGER.log("TEST CASE: getResultSet", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3450);String SQL_FILE
                = "org/europa/together/sql/test.sql";
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3451);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3452);dbms.connect("test");

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3453);assertTrue(dbms.executeSqlFromClasspath(SQL_FILE));

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3454);ResultSet results = dbms.executeQuery("SELECT * FROM test;");
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3455);assertEquals(1, dbms.countResultSets(results));

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3456);dbms.executeQuery(sql_drop);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void getJdbcMetaData() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3457);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1b3rf152o1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.getJdbcMetaData",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3457,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1b3rf152o1() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3457);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3458);LOGGER.log("TEST CASE: getJdbcMetaData", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3459);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3460);dbms.connect("test");
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3461);JdbcConnection metaData = dbms.getJdbcMetaData();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3462);LOGGER.log(metaData.toString(), LogLevel.DEBUG);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3463);assertNotNull(metaData);
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}

    @Test
    void failGetJdbcMetaData() throws Exception {__CLR4_4_12ma2mal9ujsbf2.R.globalSliceStart(getClass().getName(),3464);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1aq5be12o8();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12ma2mal9ujsbf2.R.rethrow($CLV_t2$);}finally{__CLR4_4_12ma2mal9ujsbf2.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JdbcActionsTest.failGetJdbcMetaData",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3464,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1aq5be12o8() throws Exception{try{__CLR4_4_12ma2mal9ujsbf2.R.inc(3464);
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3465);LOGGER.log("TEST CASE: failGetJdbcMetaData", LogLevel.DEBUG);

        __CLR4_4_12ma2mal9ujsbf2.R.inc(3466);DatabaseActions dbms = new JdbcActions();
        __CLR4_4_12ma2mal9ujsbf2.R.inc(3467);assertThrows(Exception.class, () -> {
            __CLR4_4_12ma2mal9ujsbf2.R.inc(3468);dbms.getJdbcMetaData();
        });
    }finally{__CLR4_4_12ma2mal9ujsbf2.R.flushNeeded();}}
}
