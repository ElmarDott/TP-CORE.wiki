/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import static com.google.code.beanmatchers.BeanMatchers.*;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.utils.StringUtils;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unchecked")
public class TreeNodeTest {static class __CLR4_4_13pa3pal9ujsbib{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,4874,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(TreeNodeTest.class);

    @Test
    void createDomainObject() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4798);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1gepwt63pa();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.createDomainObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4798,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1gepwt63pa(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4798);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4799);LOGGER.log("TEST CASE: createDomainObject", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4800);assertThat(TreeNode.class, hasValidBeanConstructor());
        __CLR4_4_13pa3pal9ujsbib.R.inc(4801);assertThat(TreeNode.class, hasValidBeanHashCodeFor("nodeName"));
        __CLR4_4_13pa3pal9ujsbib.R.inc(4802);assertThat(TreeNode.class, hasValidBeanEqualsFor("nodeName"));
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void correctBeanConstruction() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4803);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hro7vy3pf();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.correctBeanConstruction",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4803,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hro7vy3pf(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4803);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4804);LOGGER.log("TEST CASE: correctBeanConstruction", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4805);TreeNode<String> node_00 = new TreeNode<>();
        __CLR4_4_13pa3pal9ujsbib.R.inc(4806);assertNotNull(node_00.getUuid());

        __CLR4_4_13pa3pal9ujsbib.R.inc(4807);TreeNode<String> node_01 = new TreeNode<>("Node");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4808);assertNotNull(node_01.getUuid());
        __CLR4_4_13pa3pal9ujsbib.R.inc(4809);assertEquals("Node", node_01.getNodeName());
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void createDomainObjectBySetter() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4810);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19un96s3pm();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.createDomainObjectBySetter",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4810,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19un96s3pm(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4810);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4811);LOGGER.log("TEST CASE: createDomainObjectBySetter", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4812);TreeNode<Integer> parent = new TreeNode<>();
        __CLR4_4_13pa3pal9ujsbib.R.inc(4813);TreeNode<Integer> node = new TreeNode<>();
        __CLR4_4_13pa3pal9ujsbib.R.inc(4814);node.setNodeName("name");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4815);node.setValue(100);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4816);node.setParent(parent.getUuid());

        __CLR4_4_13pa3pal9ujsbib.R.inc(4817);assertEquals("name", node.getNodeName());
        __CLR4_4_13pa3pal9ujsbib.R.inc(4818);assertEquals(100, node.getValue());
        __CLR4_4_13pa3pal9ujsbib.R.inc(4819);assertEquals(parent.getUuid(), node.getParent());
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void createDomainObjectWithDifferentValueObjects() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4820);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tg6bi3pw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.createDomainObjectWithDifferentValueObjects",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4820,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tg6bi3pw(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4820);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4821);LOGGER.log("TEST CASE: createDomainObjectWithDifferentValueObjects", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4822);TreeNode<Integer> parent = new TreeNode<>();
        __CLR4_4_13pa3pal9ujsbib.R.inc(4823);parent.setValue(404);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4824);TreeNode<String> node = new TreeNode<>();
        __CLR4_4_13pa3pal9ujsbib.R.inc(4825);node.setNodeName("name");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4826);node.setValue("String Object instead of the parent Integer");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4827);node.setParent(parent.getUuid());

        __CLR4_4_13pa3pal9ujsbib.R.inc(4828);assertTrue(parent.getValue() instanceof Integer);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4829);assertTrue(node.getValue() instanceof String);
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void generateToString() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4830);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18h5sfc3q6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.generateToString",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4830,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18h5sfc3q6(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4830);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4831);LOGGER.log("TEST CASE: generateToString", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4832);TreeNode<String> node = new TreeNode<>("NODE");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4833);node.setValue("string value.");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4834);String out = node.toString();
        __CLR4_4_13pa3pal9ujsbib.R.inc(4835);LOGGER.log("toString() " + out, LogLevel.DEBUG);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4836);assertEquals(out, node.toString());
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void equalByCopy() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4837);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1c1i1vr3qd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.equalByCopy",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4837,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1c1i1vr3qd(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4837);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4838);LOGGER.log("TEST CASE: equalByCopy", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4839);TreeNode<String> node_01 = new TreeNode<>("cloend");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4840);node_01.setParent(StringUtils.generateUUID());
        __CLR4_4_13pa3pal9ujsbib.R.inc(4841);node_01.setValue("string value");

        __CLR4_4_13pa3pal9ujsbib.R.inc(4842);TreeNode<String> node_02 = node_01.copy(node_01);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4843);assertEquals(node_01, node_02);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4844);assertEquals(node_01.getValue(), node_02.getValue());
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void notEqualByCopyAndManipulate() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4845);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_18ayi7p3ql();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.notEqualByCopyAndManipulate",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4845,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_18ayi7p3ql(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4845);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4846);LOGGER.log("TEST CASE: notEqualByCopyAndManipulate", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4847);TreeNode<String> node_01 = new TreeNode<>("node x");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4848);node_01.setNodeName("node 1");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4849);node_01.setParent(StringUtils.generateUUID());

        __CLR4_4_13pa3pal9ujsbib.R.inc(4850);TreeNode<String> node_02 = node_01.copy(node_01);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4851);node_02.setNodeName("node 2");

        __CLR4_4_13pa3pal9ujsbib.R.inc(4852);LOGGER.log("Node: " + node_02.toString(), LogLevel.DEBUG);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4853);LOGGER.log("Node: " + node_01.toString(), LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4854);assertNotEquals(node_01, node_02);
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void equalByDiffrentUuid() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4855);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1gbftez3qv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.equalByDiffrentUuid",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4855,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1gbftez3qv(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4855);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4856);LOGGER.log("TEST CASE: equalByDiffrentUuid", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4857);TreeNode<Boolean> a = new TreeNode<>("");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4858);TreeNode<Boolean> b = new TreeNode<>("");

        __CLR4_4_13pa3pal9ujsbib.R.inc(4859);assertTrue(a.equals(b));
        __CLR4_4_13pa3pal9ujsbib.R.inc(4860);assertEquals(a, b);
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void notEqualBySameRootAndDiffrentName() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4861);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1axlpuv3r1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.notEqualBySameRootAndDiffrentName",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4861,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1axlpuv3r1(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4861);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4862);LOGGER.log("TEST CASE: notEqualDefaultCompare", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4863);TreeNode<Boolean> root = new TreeNode<>("root");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4864);TreeNode<Boolean> node_01 = new TreeNode<>("node A");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4865);node_01.setParent(root.getUuid());
        __CLR4_4_13pa3pal9ujsbib.R.inc(4866);TreeNode<Boolean> node_02 = new TreeNode<>("node B");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4867);node_02.setParent(root.getUuid());

        __CLR4_4_13pa3pal9ujsbib.R.inc(4868);assertNotEquals(node_01, node_02);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4869);assertFalse(node_01.equals(node_02));
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

    @Test
    void notEqualByNull() {__CLR4_4_13pa3pal9ujsbib.R.globalSliceStart(getClass().getName(),4870);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1yt9c4a3ra();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13pa3pal9ujsbib.R.rethrow($CLV_t2$);}finally{__CLR4_4_13pa3pal9ujsbib.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.TreeNodeTest.notEqualByNull",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4870,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1yt9c4a3ra(){try{__CLR4_4_13pa3pal9ujsbib.R.inc(4870);
        __CLR4_4_13pa3pal9ujsbib.R.inc(4871);LOGGER.log("TEST CASE: notEqualByNull", LogLevel.DEBUG);

        __CLR4_4_13pa3pal9ujsbib.R.inc(4872);TreeNode<?> node_01 = new TreeNode<>("node A");
        __CLR4_4_13pa3pal9ujsbib.R.inc(4873);assertFalse(node_01.equals(null));
    }finally{__CLR4_4_13pa3pal9ujsbib.R.flushNeeded();}}

}
