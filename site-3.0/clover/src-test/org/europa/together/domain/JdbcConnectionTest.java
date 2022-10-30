/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.lang.reflect.Constructor;
import org.europa.together.application.JdbcActions;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unchecked")
public class JdbcConnectionTest {static class __CLR4_4_13jz3jzl9ujsbht{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,4631,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(JdbcConnectionTest.class);
    private static DatabaseActions actions = new JdbcActions();

    @Test
    void privateConstructor() throws Exception {__CLR4_4_13jz3jzl9ujsbht.R.globalSliceStart(getClass().getName(),4607);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a3s1eq3jz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13jz3jzl9ujsbht.R.rethrow($CLV_t2$);}finally{__CLR4_4_13jz3jzl9ujsbht.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.JdbcConnectionTest.privateConstructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4607,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a3s1eq3jz() throws Exception{try{__CLR4_4_13jz3jzl9ujsbht.R.inc(4607);
        __CLR4_4_13jz3jzl9ujsbht.R.inc(4608);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_13jz3jzl9ujsbht.R.inc(4609);Constructor<JdbcConnection> clazz
                = JdbcConnection.class.getDeclaredConstructor();
        __CLR4_4_13jz3jzl9ujsbht.R.inc(4610);clazz.setAccessible(true);
        __CLR4_4_13jz3jzl9ujsbht.R.inc(4611);assertThrows(Exception.class, () -> {
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4612);JdbcConnection call = clazz.newInstance();
        });
    }finally{__CLR4_4_13jz3jzl9ujsbht.R.flushNeeded();}}

    @Test
    void jdbcMetData() {__CLR4_4_13jz3jzl9ujsbht.R.globalSliceStart(getClass().getName(),4613);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vnoooe3k5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13jz3jzl9ujsbht.R.rethrow($CLV_t2$);}finally{__CLR4_4_13jz3jzl9ujsbht.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.JdbcConnectionTest.jdbcMetData",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4613,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vnoooe3k5(){try{__CLR4_4_13jz3jzl9ujsbht.R.inc(4613);
        __CLR4_4_13jz3jzl9ujsbht.R.inc(4614);LOGGER.log("TEST CASE: getJdbcMetaData", LogLevel.DEBUG);

        __CLR4_4_13jz3jzl9ujsbht.R.inc(4615);try {
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4616);DatabaseActions actions = new JdbcActions();
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4617);actions.connect("test");
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4618);JdbcConnection metaData = actions.getJdbcMetaData();

            __CLR4_4_13jz3jzl9ujsbht.R.inc(4619);LOGGER.log(metaData.toString(), LogLevel.DEBUG);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4620);assertNotNull(metaData.CATALOG);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4621);assertNotNull(metaData.DBMS_NAME);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4622);assertNotNull(metaData.DBMS_VERSION);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4623);assertNotNull(metaData.DRIVER_NAME);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4624);assertNotNull(metaData.DRIVER_VERSION);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4625);assertNotNull(metaData.JDBC_VERSION);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4626);assertNotNull(metaData.IP);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4627);assertNotNull(metaData.PORT);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4628);assertNotNull(metaData.URL);
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4629);assertNotNull(metaData.USER);
        } catch (Exception ex) {
            __CLR4_4_13jz3jzl9ujsbht.R.inc(4630);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_13jz3jzl9ujsbht.R.flushNeeded();}}
}
