/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unchecked")
public class VersionTest {static class __CLR4_4_13re3rel9ujsbik{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,5011,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(VersionTest.class);

    @Test
    void failCreateDomainObject() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4874);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1dmrxwc3re();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.failCreateDomainObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4874,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1dmrxwc3re() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4874);
        __CLR4_4_13re3rel9ujsbik.R.inc(4875);LOGGER.log("TEST CASE: failCreateDomainObject", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4876);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4877);Version version = new Version("x.y.z");
        });
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void getVersion_Major() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4878);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vp9bwd3ri();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.getVersion_Major",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4878,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vp9bwd3ri() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4878);
        __CLR4_4_13re3rel9ujsbik.R.inc(4879);LOGGER.log("TEST CASE: getVersion-Major", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4880);Version version = new Version("1");
        __CLR4_4_13re3rel9ujsbik.R.inc(4881);assertEquals(1, version.getMajor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4882);assertEquals(-1, version.getPatch());
        __CLR4_4_13re3rel9ujsbik.R.inc(4883);assertEquals(-1, version.getMinor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4884);assertEquals("1", version.getVersion());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void failGetVersion_Majorl() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4885);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fuxah33rp();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.failGetVersion_Majorl",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4885,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fuxah33rp() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4885);
        __CLR4_4_13re3rel9ujsbik.R.inc(4886);LOGGER.log("TEST CASE: failGetVersion-Major", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4887);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4888);Version version = new Version(null);
        });
        __CLR4_4_13re3rel9ujsbik.R.inc(4889);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4890);Version version = new Version("");
        });
        __CLR4_4_13re3rel9ujsbik.R.inc(4891);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4892);Version version = new Version("0");
        });
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void failGetVersion_Minor() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4893);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1yz4qdf3rx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.failGetVersion_Minor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4893,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1yz4qdf3rx() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4893);
        __CLR4_4_13re3rel9ujsbik.R.inc(4894);LOGGER.log("TEST CASE: failGetVersion-Minor", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4895);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4896);Version version = new Version("1.x");
        });
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void failGetVersion_Patch() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4897);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ogcl743s1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.failGetVersion_Patch",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4897,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ogcl743s1() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4897);
        __CLR4_4_13re3rel9ujsbik.R.inc(4898);LOGGER.log("TEST CASE: failGetVersion-Patch", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4899);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4900);Version version = new Version("1.0.x");
        });
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void failGetVersion_MajorWithLabel() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4901);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1eylqo53s5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.failGetVersion_MajorWithLabel",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4901,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1eylqo53s5() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4901);
        __CLR4_4_13re3rel9ujsbik.R.inc(4902);LOGGER.log("TEST CASE: failGetVersion-MajorWithLabel", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4903);assertThrows(Exception.class, () -> {
            __CLR4_4_13re3rel9ujsbik.R.inc(4904);Version version = new Version("1-TEST");
        });
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void getVersion_Minor() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4905);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11f6xoh3s9();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.getVersion_Minor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4905,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11f6xoh3s9() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4905);
        __CLR4_4_13re3rel9ujsbik.R.inc(4906);LOGGER.log("TEST CASE: getVersion-Minor", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4907);Version version = new Version("1.2543");
        __CLR4_4_13re3rel9ujsbik.R.inc(4908);assertEquals(1, version.getMajor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4909);assertEquals(2543, version.getMinor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4910);assertEquals(-1, version.getPatch());
        __CLR4_4_13re3rel9ujsbik.R.inc(4911);assertEquals("", version.getLabel());
        __CLR4_4_13re3rel9ujsbik.R.inc(4912);assertEquals("1.2543", version.getVersion());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void getVersion_MinorWithLabel() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4913);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12w1lrx3sh();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.getVersion_MinorWithLabel",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4913,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12w1lrx3sh() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4913);
        __CLR4_4_13re3rel9ujsbik.R.inc(4914);LOGGER.log("TEST CASE: getVersion-MinorWithLabel", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4915);Version version = new Version("5.12-SNAPSHOT");
        __CLR4_4_13re3rel9ujsbik.R.inc(4916);assertEquals(5, version.getMajor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4917);assertEquals(12, version.getMinor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4918);assertEquals(-1, version.getPatch());
        __CLR4_4_13re3rel9ujsbik.R.inc(4919);assertEquals("SNAPSHOT", version.getLabel());
        __CLR4_4_13re3rel9ujsbik.R.inc(4920);assertEquals("5.12-SNAPSHOT", version.getVersion());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void getVersion_Patch() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4921);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_193l7hu3sp();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.getVersion_Patch",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4921,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_193l7hu3sp() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4921);
        __CLR4_4_13re3rel9ujsbik.R.inc(4922);LOGGER.log("TEST CASE: getVersion-Patch", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4923);Version version = new Version("2.11.71");
        __CLR4_4_13re3rel9ujsbik.R.inc(4924);assertEquals(2, version.getMajor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4925);assertEquals(11, version.getMinor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4926);assertEquals(71, version.getPatch());
        __CLR4_4_13re3rel9ujsbik.R.inc(4927);assertEquals("", version.getLabel());
        __CLR4_4_13re3rel9ujsbik.R.inc(4928);assertEquals("2.11.71", version.getVersion());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void getVersion_PatchWithLabel() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4929);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1217knq3sx();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.getVersion_PatchWithLabel",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4929,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1217knq3sx() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4929);
        __CLR4_4_13re3rel9ujsbik.R.inc(4930);LOGGER.log("TEST CASE: getVersion-PatchWithLabel", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4931);Version version = new Version("1.8.41-RELEASE");
        __CLR4_4_13re3rel9ujsbik.R.inc(4932);assertEquals(1, version.getMajor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4933);assertEquals(8, version.getMinor());
        __CLR4_4_13re3rel9ujsbik.R.inc(4934);assertEquals(41, version.getPatch());
        __CLR4_4_13re3rel9ujsbik.R.inc(4935);assertEquals("RELEASE", version.getLabel());
        __CLR4_4_13re3rel9ujsbik.R.inc(4936);assertEquals("1.8.41-RELEASE", version.getVersion());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void processHashCode() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4937);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_12vd0hd3t5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.processHashCode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4937,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_12vd0hd3t5() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4937);
        __CLR4_4_13re3rel9ujsbik.R.inc(4938);LOGGER.log("TEST CASE: processHashCode", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4939);Version version_1 = new Version("1.4.2");
        __CLR4_4_13re3rel9ujsbik.R.inc(4940);assertEquals(7, version_1.hashCode());

        __CLR4_4_13re3rel9ujsbik.R.inc(4941);Version version_2 = new Version("1.4");
        __CLR4_4_13re3rel9ujsbik.R.inc(4942);assertEquals(4, version_2.hashCode());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isEqualByMajor() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4943);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1k3uug13tb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isEqualByMajor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4943,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1k3uug13tb() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4943);
        __CLR4_4_13re3rel9ujsbik.R.inc(4944);LOGGER.log("TEST CASE: isEqualByMajor", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4945);assertTrue(new Version("1.0").equals(new Version("1.0.0")));
        __CLR4_4_13re3rel9ujsbik.R.inc(4946);assertTrue(new Version("1.0.0").equals(new Version("1.0")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isNotEqualByMajor() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4947);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xf9asi3tf();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isNotEqualByMajor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4947,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xf9asi3tf() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4947);
        __CLR4_4_13re3rel9ujsbik.R.inc(4948);LOGGER.log("TEST CASE: isNotEqualByMajor", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4949);assertFalse(new Version("2.0.0").equals(new Version("1.0.0")));
        __CLR4_4_13re3rel9ujsbik.R.inc(4950);assertFalse(new Version("2.0").equals(new Version("1.0")));
        __CLR4_4_13re3rel9ujsbik.R.inc(4951);assertFalse(new Version("2.0.1").equals(new Version("1.0.1")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isEqualByMinor() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4952);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1a67jrv3tk();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isEqualByMinor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4952,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1a67jrv3tk() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4952);
        __CLR4_4_13re3rel9ujsbik.R.inc(4953);LOGGER.log("TEST CASE: isEqualByMinor", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4954);assertTrue(new Version("3.9").equals(new Version("3.9")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isNotEqualByMinor() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4955);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1356wkm3tn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isNotEqualByMinor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4955,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1356wkm3tn() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4955);
        __CLR4_4_13re3rel9ujsbik.R.inc(4956);LOGGER.log("TEST CASE: isNotEqualByMinor", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4957);assertFalse(new Version("1.0").equals(new Version("1.1")));
        __CLR4_4_13re3rel9ujsbik.R.inc(4958);assertFalse(new Version("1.0.0").equals(new Version("1.1.0")));
        __CLR4_4_13re3rel9ujsbik.R.inc(4959);assertFalse(new Version("1.1.0").equals(new Version("1.1.1")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isEqualByPatch() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4960);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kozoy63ts();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isEqualByPatch",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4960,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kozoy63ts() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4960);
        __CLR4_4_13re3rel9ujsbik.R.inc(4961);LOGGER.log("TEST CASE: isEqualByPatch", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4962);assertTrue(new Version("2.0.1").equals(new Version("2.0.1")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isNotEqualByPatch() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4963);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17dl8lp3tv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isNotEqualByPatch",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4963,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17dl8lp3tv() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4963);
        __CLR4_4_13re3rel9ujsbik.R.inc(4964);LOGGER.log("TEST CASE: isNotEqualByPatch", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4965);assertFalse(new Version("2.0.1").equals(new Version("2.0.2")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isEqualByDiffrentLabel() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4966);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19j85k43ty();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isEqualByDiffrentLabel",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4966,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19j85k43ty() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4966);
        __CLR4_4_13re3rel9ujsbik.R.inc(4967);LOGGER.log("TEST CASE: isEqualNyDiffrentLabel", LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(4968);assertTrue(new Version("1.2.3-LABLE").equals(new Version("1.2.3-SNAPSHOT")));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void isNotEqual() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4969);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1k1hdua3u1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.isNotEqual",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4969,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1k1hdua3u1() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4969);
        __CLR4_4_13re3rel9ujsbik.R.inc(4970);LOGGER.log("TEST CASE: isNotEqual", LogLevel.DEBUG);

        //by themself
        __CLR4_4_13re3rel9ujsbik.R.inc(4971);Version x = new Version("1.1.1");
        __CLR4_4_13re3rel9ujsbik.R.inc(4972);assertEquals(x, x);

        //by null
        __CLR4_4_13re3rel9ujsbik.R.inc(4973);assertFalse(new Version("1.0").equals(null));

        //by wrong object
        __CLR4_4_13re3rel9ujsbik.R.inc(4974);assertFalse(new Version("1.0").equals(Integer.valueOf(10)));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void compare() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4975);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18ktj783u7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.compare",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4975,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18ktj783u7() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4975);
        __CLR4_4_13re3rel9ujsbik.R.inc(4976);LOGGER.log("TEST CASE: compare", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(4977);Version a = new Version("1.0");
        __CLR4_4_13re3rel9ujsbik.R.inc(4978);Version b = new Version("2.0");
        __CLR4_4_13re3rel9ujsbik.R.inc(4979);Version z = new Version("1.0");
        __CLR4_4_13re3rel9ujsbik.R.inc(4980);assertEquals(1, b.compareTo(a));
        __CLR4_4_13re3rel9ujsbik.R.inc(4981);assertEquals(-1, a.compareTo(b));
        __CLR4_4_13re3rel9ujsbik.R.inc(4982);assertEquals(0, a.compareTo(z));

        __CLR4_4_13re3rel9ujsbik.R.inc(4983);Version c = new Version("1.0");
        __CLR4_4_13re3rel9ujsbik.R.inc(4984);Version d = new Version("1.1");
        __CLR4_4_13re3rel9ujsbik.R.inc(4985);Version y = new Version("1.0");
        __CLR4_4_13re3rel9ujsbik.R.inc(4986);assertEquals(1, d.compareTo(c));
        __CLR4_4_13re3rel9ujsbik.R.inc(4987);assertEquals(-1, c.compareTo(d));
        __CLR4_4_13re3rel9ujsbik.R.inc(4988);assertEquals(0, c.compareTo(y));

        __CLR4_4_13re3rel9ujsbik.R.inc(4989);Version e = new Version("1.0.1");
        __CLR4_4_13re3rel9ujsbik.R.inc(4990);Version f = new Version("1.0.2");
        __CLR4_4_13re3rel9ujsbik.R.inc(4991);Version x = new Version("1.0.1");
        __CLR4_4_13re3rel9ujsbik.R.inc(4992);Version g = new Version("1.0.1-TEST");
        __CLR4_4_13re3rel9ujsbik.R.inc(4993);Version h = new Version("1.0.1-LABEL");
        __CLR4_4_13re3rel9ujsbik.R.inc(4994);assertEquals(1, f.compareTo(e));
        __CLR4_4_13re3rel9ujsbik.R.inc(4995);assertEquals(-1, e.compareTo(f));
        __CLR4_4_13re3rel9ujsbik.R.inc(4996);assertEquals(0, e.compareTo(x));
        __CLR4_4_13re3rel9ujsbik.R.inc(4997);assertEquals(0, g.compareTo(h));
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}

    @Test
    void sort() throws Exception {__CLR4_4_13re3rel9ujsbik.R.globalSliceStart(getClass().getName(),4998);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ke307v3uu();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13re3rel9ujsbik.R.rethrow($CLV_t2$);}finally{__CLR4_4_13re3rel9ujsbik.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.VersionTest.sort",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4998,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ke307v3uu() throws Exception{try{__CLR4_4_13re3rel9ujsbik.R.inc(4998);
        __CLR4_4_13re3rel9ujsbik.R.inc(4999);LOGGER.log("TEST CASE: sort", LogLevel.DEBUG);

        __CLR4_4_13re3rel9ujsbik.R.inc(5000);List<Version> list = new ArrayList<>();
        __CLR4_4_13re3rel9ujsbik.R.inc(5001);list.add(new Version("3.1.2"));
        __CLR4_4_13re3rel9ujsbik.R.inc(5002);list.add(new Version("1.2"));
        __CLR4_4_13re3rel9ujsbik.R.inc(5003);list.add(new Version("3.2.2"));
        __CLR4_4_13re3rel9ujsbik.R.inc(5004);list.add(new Version("1.1.2"));
        __CLR4_4_13re3rel9ujsbik.R.inc(5005);list.add(new Version("1.2.0"));
        __CLR4_4_13re3rel9ujsbik.R.inc(5006);list.add(new Version("1.2.1"));

        __CLR4_4_13re3rel9ujsbik.R.inc(5007);String sortdist = "[Version{1.1.2}, Version{1.2}, Version{1.2.0}, Version{1.2.1}, Version{3.1.2}, Version{3.2.2}]";

        __CLR4_4_13re3rel9ujsbik.R.inc(5008);Collections.sort(list);
        __CLR4_4_13re3rel9ujsbik.R.inc(5009);LOGGER.log(list.toString(), LogLevel.DEBUG);
        __CLR4_4_13re3rel9ujsbik.R.inc(5010);assertEquals(sortdist, list.toString());
    }finally{__CLR4_4_13re3rel9ujsbik.R.flushNeeded();}}
}
