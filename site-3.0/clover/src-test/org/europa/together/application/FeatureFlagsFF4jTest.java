/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import org.europa.together.business.DatabaseActions;
import org.europa.together.business.FeatureFlags;
import org.europa.together.business.Logger;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.LogLevel;
import org.ff4j.FF4j;
import org.ff4j.core.Feature;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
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
public class FeatureFlagsFF4jTest {static class __CLR4_4_127m27ml9ujsbdy{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,2937,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(FeatureFlagsFF4jTest.class);

    private static final String FLUSH_TABLE
            = "TRUNCATE TABLE " + ConfigurationDO.TABLE_NAME + ";";
    private static final String FILE
            = "org/europa/together/sql/ff-configuration.sql";
    private static final String PROPERTIES
            = "org/europa/together/configuration/jdbc.properties";

    @Autowired
    private FeatureFlags featureFlags;

    private static DatabaseActions jdbcActions = new JdbcActions();
    private Feature feature;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_127m27ml9ujsbdy.R.inc(2866);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2867);Assumptions.assumeTrue(jdbcActions.connect("test"));

        __CLR4_4_127m27ml9ujsbdy.R.inc(2868);jdbcActions.executeSqlFromClasspath(FILE);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2869);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @AfterAll
    static void tearDown() throws Exception {try{__CLR4_4_127m27ml9ujsbdy.R.inc(2870);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2871);jdbcActions.executeQuery(FLUSH_TABLE);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2872);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_127m27ml9ujsbdy.R.inc(2873);
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() throws Exception {try{__CLR4_4_127m27ml9ujsbdy.R.inc(2874);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2875);jdbcActions.executeSqlFromClasspath("schema-drop.sql");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2876);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}
    //</editor-fold>

    public FeatureFlagsFF4jTest() {try{__CLR4_4_127m27ml9ujsbdy.R.inc(2877);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2878);feature = new Feature("TEST");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2879);feature.setDescription("Temporary test feature.");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2880);feature.setGroup("none");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2881);feature.setEnable(true);
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void failConnectDatabase() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2882);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_113orgy282();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.failConnectDatabase",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2882,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_113orgy282() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2882);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2883);LOGGER.log("TEST CASE: failConnectDatabase", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2884);jdbcActions.executeQuery(FLUSH_TABLE);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2885);assertThrows(Exception.class, () -> {
            __CLR4_4_127m27ml9ujsbdy.R.inc(2886);featureFlags.getFeatureStore(PROPERTIES);
        });
        __CLR4_4_127m27ml9ujsbdy.R.inc(2887);jdbcActions.executeSqlFromClasspath(FILE);
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void deactivatedFeatureStore() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2888);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tc7ia288();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.deactivatedFeatureStore",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2888,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tc7ia288() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2888);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2889);LOGGER.log("TEST CASE: deactivatedFeatureStore", LogLevel.DEBUG);

        //deactivate feature store in DB
        __CLR4_4_127m27ml9ujsbdy.R.inc(2890);jdbcActions.executeQuery("UPDATE " + ConfigurationDO.TABLE_NAME
                + " SET CONF_VALUE = false WHERE IDX = '776e0858-dac5-47c5-95f3-ca79234dc129';");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2891);assertThrows(Exception.class, () -> {
            __CLR4_4_127m27ml9ujsbdy.R.inc(2892);featureFlags.getFeatureStore(PROPERTIES);
        });
        //activate feature store in DB
        __CLR4_4_127m27ml9ujsbdy.R.inc(2893);jdbcActions.executeQuery("UPDATE " + ConfigurationDO.TABLE_NAME
                + " SET CONF_VALUE = true WHERE IDX = '776e0858-dac5-47c5-95f3-ca79234dc129';");
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void activateFeatureFlags() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2894);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1252k5n28e();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.activateFeatureFlags",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2894,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1252k5n28e() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2894);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2895);LOGGER.log("TEST CASE: activateFeatureFlags", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2896);FF4j ff4j = featureFlags.getFeatureStore(PROPERTIES);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2897);ff4j.createSchema();

        __CLR4_4_127m27ml9ujsbdy.R.inc(2898);assertTrue(ff4j.isEnableAudit());
        __CLR4_4_127m27ml9ujsbdy.R.inc(2899);assertFalse(ff4j.isAutocreate());
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void addFeature() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2900);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11gg0g428k();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.addFeature",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2900,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11gg0g428k() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2900);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2901);LOGGER.log("TEST CASE: addFeature", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2902);featureFlags.getFeatureStore(PROPERTIES).createSchema();
        __CLR4_4_127m27ml9ujsbdy.R.inc(2903);featureFlags.addFeature(this.feature);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2904);assertNotNull(featureFlags.getFeature("TEST"));
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void updateFeature() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2905);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16qljzg28p();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.updateFeature",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2905,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16qljzg28p() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2905);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2906);LOGGER.log("TEST CASE: updateFeature", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2907);featureFlags.getFeatureStore(PROPERTIES).createSchema();
        __CLR4_4_127m27ml9ujsbdy.R.inc(2908);featureFlags.addFeature(this.feature);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2909);Feature changedFeature = featureFlags.getFeature("TEST");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2910);changedFeature.setGroup("changes");

        __CLR4_4_127m27ml9ujsbdy.R.inc(2911);featureFlags.updateFeature(changedFeature);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2912);assertNotEquals(feature, featureFlags.getFeature("TEST"));
        __CLR4_4_127m27ml9ujsbdy.R.inc(2913);assertEquals(1, featureFlags.listAllFeatures().size());
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void updateFeatureNotExist() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2914);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1og7pbc28y();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.updateFeatureNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2914,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1og7pbc28y() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2914);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2915);LOGGER.log("TEST CASE: updateFeatureNotExist", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2916);featureFlags.getFeatureStore(PROPERTIES).createSchema();
        __CLR4_4_127m27ml9ujsbdy.R.inc(2917);featureFlags.addFeature(this.feature);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2918);Feature changedFeature = featureFlags.getFeature("TEST");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2919);changedFeature.setUid("UPDATE");

        __CLR4_4_127m27ml9ujsbdy.R.inc(2920);featureFlags.updateFeature(changedFeature);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2921);assertEquals(2, featureFlags.listAllFeatures().size());
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void deleteFeature() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2922);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_155bwpa296();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.deleteFeature",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2922,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_155bwpa296() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2922);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2923);LOGGER.log("TEST CASE: deleteFeature", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2924);featureFlags.getFeatureStore(PROPERTIES).createSchema();
        __CLR4_4_127m27ml9ujsbdy.R.inc(2925);featureFlags.addFeature(this.feature);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2926);assertNotNull(featureFlags.getFeature("TEST"));

        __CLR4_4_127m27ml9ujsbdy.R.inc(2927);featureFlags.removeFeature("TEST");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2928);assertEquals(0, featureFlags.listAllFeatures().size());
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}

    @Test
    void activateDeactivateFeature() throws Exception {__CLR4_4_127m27ml9ujsbdy.R.globalSliceStart(getClass().getName(),2929);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a8ei5m29d();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_127m27ml9ujsbdy.R.rethrow($CLV_t2$);}finally{__CLR4_4_127m27ml9ujsbdy.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.FeatureFlagsFF4jTest.activateDeactivateFeature",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2929,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a8ei5m29d() throws Exception{try{__CLR4_4_127m27ml9ujsbdy.R.inc(2929);
        __CLR4_4_127m27ml9ujsbdy.R.inc(2930);LOGGER.log("TEST CASE: activateDeactivateFeature", LogLevel.DEBUG);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2931);featureFlags.getFeatureStore(PROPERTIES).createSchema();
        __CLR4_4_127m27ml9ujsbdy.R.inc(2932);featureFlags.addFeature(this.feature);

        __CLR4_4_127m27ml9ujsbdy.R.inc(2933);featureFlags.deactivateFeature("TEST");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2934);assertFalse(featureFlags.check("TEST"));

        __CLR4_4_127m27ml9ujsbdy.R.inc(2935);featureFlags.activateFeature("TEST");
        __CLR4_4_127m27ml9ujsbdy.R.inc(2936);assertTrue(featureFlags.check("TEST"));
    }finally{__CLR4_4_127m27ml9ujsbdy.R.flushNeeded();}}
}
