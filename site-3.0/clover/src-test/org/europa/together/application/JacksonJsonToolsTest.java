/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import org.europa.together.business.JsonTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.JacksonObjectTest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"/applicationContext.xml"})

public class JacksonJsonToolsTest {static class __CLR4_4_12f22f2l9ujsbeh{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,3179,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(JacksonJsonToolsTest.class);

    @Autowired
    private JsonTools<JacksonObjectTest> jsonTools;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3134);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3135);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3136);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3137);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3138);
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3139);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3140);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void serializeObjectToJson() throws Exception {__CLR4_4_12f22f2l9ujsbeh.R.globalSliceStart(getClass().getName(),3141);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vfe6dz2f9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12f22f2l9ujsbeh.R.rethrow($CLV_t2$);}finally{__CLR4_4_12f22f2l9ujsbeh.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JacksonJsonToolsTest.serializeObjectToJson",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3141,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vfe6dz2f9() throws Exception{try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3141);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3142);LOGGER.log("TEST CASE: serializeObjectToJson", LogLevel.DEBUG);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3143);JacksonObjectTest domainObject = new JacksonObjectTest();
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3144);domainObject.setId("identifier");
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3145);domainObject.setKey("key");
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3146);domainObject.setValue(12345);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3147);domainObject.setActivation(true);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3148);String json = "{\"id\":\"identifier\",\"key\":\"key\",\"value\":12345,\"activation\":true}";
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3149);assertEquals(json, jsonTools.serializeAsJsonObject(domainObject));
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @Test
    void failSerializeObjectToJson() throws Exception {__CLR4_4_12f22f2l9ujsbeh.R.globalSliceStart(getClass().getName(),3150);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15akd5h2fi();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12f22f2l9ujsbeh.R.rethrow($CLV_t2$);}finally{__CLR4_4_12f22f2l9ujsbeh.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JacksonJsonToolsTest.failSerializeObjectToJson",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3150,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15akd5h2fi() throws Exception{try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3150);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3151);LOGGER.log("TEST CASE: failSerializeObjectToJson", LogLevel.DEBUG);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3152);assertNotNull(jsonTools.serializeAsJsonObject(null));
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3153);assertNotNull(jsonTools.serializeAsJsonObject(new JacksonObjectTest()));
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3154);LOGGER.log(new JacksonObjectTest().toString(), LogLevel.DEBUG);
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @Test
    void deserializeJsonToObject() throws Exception {__CLR4_4_12f22f2l9ujsbeh.R.globalSliceStart(getClass().getName(),3155);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1iqe67c2fn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12f22f2l9ujsbeh.R.rethrow($CLV_t2$);}finally{__CLR4_4_12f22f2l9ujsbeh.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JacksonJsonToolsTest.deserializeJsonToObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3155,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1iqe67c2fn() throws Exception{try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3155);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3156);LOGGER.log("TEST CASE: deserializeJsonToObject", LogLevel.DEBUG);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3157);JacksonObjectTest domainObject = new JacksonObjectTest();
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3158);domainObject.setId("identifier");
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3159);domainObject.setKey("key");
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3160);domainObject.setValue(12345);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3161);domainObject.setActivation(true);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3162);String json = "{\"id\":\"identifier\",\"key\":\"key\",\"value\":12345,\"activation\":true}";
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3163);JacksonObjectTest deserializion = jsonTools.deserializeJsonAsObject(json, JacksonObjectTest.class);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3164);assertEquals("JacksonObjectTest{id=identifier, key=key, value=12345, activation=true}",
                deserializion.toString());
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @Test
    void failDeserializeJsonToObject() throws Exception {__CLR4_4_12f22f2l9ujsbeh.R.globalSliceStart(getClass().getName(),3165);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1bbnt5i2fx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12f22f2l9ujsbeh.R.rethrow($CLV_t2$);}finally{__CLR4_4_12f22f2l9ujsbeh.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JacksonJsonToolsTest.failDeserializeJsonToObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3165,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1bbnt5i2fx() throws Exception{try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3165);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3166);LOGGER.log("TEST CASE: failDeserializeJsonToObject", LogLevel.DEBUG);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3167);String json = "{\"xx\":\"identifier01\",\"key\":\"key\",\"value\":'123',\"activation\":false}";
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3168);assertThrows(Exception.class, () -> {
            __CLR4_4_12f22f2l9ujsbeh.R.inc(3169);jsonTools.deserializeJsonAsObject(json, JacksonObjectTest.class);
        });
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @Test
    void deserializeJsonAsObjectList() throws Exception {__CLR4_4_12f22f2l9ujsbeh.R.globalSliceStart(getClass().getName(),3170);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_112rszn2g2();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12f22f2l9ujsbeh.R.rethrow($CLV_t2$);}finally{__CLR4_4_12f22f2l9ujsbeh.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JacksonJsonToolsTest.deserializeJsonAsObjectList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3170,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_112rszn2g2() throws Exception{try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3170);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3171);LOGGER.log("TEST CASE: deserializeJsonAsObjectList", LogLevel.DEBUG);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3172);String json = "["
                + "{\"id\":\"identifier00\",\"key\":\"low.number\",\"value\":12345,\"activation\":true}, "
                + "{\"id\":\"identifier01\",\"key\":\"high.number\",\"value\":67890,\"activation\":false}, "
                + "{\"id\":\"identifier02\",\"key\":\"amount\",\"value\":100,\"activation\":false}, "
                + "{\"id\":\"identifier03\",\"key\":\"key\",\"value\":99099,\"activation\":true}"
                + "]";
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3173);assertEquals(4, jsonTools.deserializeJsonAsList(json).size());
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}

    @Test
    void failDeserializeJsonAsObjectList() throws Exception {__CLR4_4_12f22f2l9ujsbeh.R.globalSliceStart(getClass().getName(),3174);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ut5anz2g6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12f22f2l9ujsbeh.R.rethrow($CLV_t2$);}finally{__CLR4_4_12f22f2l9ujsbeh.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JacksonJsonToolsTest.failDeserializeJsonAsObjectList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3174,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ut5anz2g6() throws Exception{try{__CLR4_4_12f22f2l9ujsbeh.R.inc(3174);
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3175);LOGGER.log("TEST CASE: failDeserializeJsonAsObjectList", LogLevel.DEBUG);

        __CLR4_4_12f22f2l9ujsbeh.R.inc(3176);String json = "{"
                + "{\"id\":\"identifier00\",\"key\":\"low.number\",\"value\":12345,\"activation\":true}"
                + "{\"id\":\"identifier01\",\"key\":\"high.number\",\"value\":67890,\"activation\":false}"
                + "}";
        __CLR4_4_12f22f2l9ujsbeh.R.inc(3177);assertThrows(Exception.class, () -> {
            __CLR4_4_12f22f2l9ujsbeh.R.inc(3178);jsonTools.deserializeJsonAsList(json);
        });
    }finally{__CLR4_4_12f22f2l9ujsbeh.R.flushNeeded();}}
}
