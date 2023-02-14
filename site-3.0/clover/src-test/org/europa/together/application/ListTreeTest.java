/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import java.util.List;
import org.europa.together.business.Logger;
import org.europa.together.business.TreeWalker;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.TreeNode;
import org.europa.together.utils.StringUtils;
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
public class ListTreeTest {static class __CLR4_4_12od2odldd9g12a{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,3777,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ListTreeTest.class);

    @Autowired
    private TreeWalker<Boolean> treeWalker;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12od2odldd9g12a.R.inc(3469);
        __CLR4_4_12od2odldd9g12a.R.inc(3470);Assumptions.assumeTrue(true);

        __CLR4_4_12od2odldd9g12a.R.inc(3471);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12od2odldd9g12a.R.inc(3472);
        __CLR4_4_12od2odldd9g12a.R.inc(3473);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12od2odldd9g12a.R.inc(3474);
        __CLR4_4_12od2odldd9g12a.R.inc(3475);treeWalker.addRoot(new TreeNode<Boolean>("Root Node"));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12od2odldd9g12a.R.inc(3476);
        __CLR4_4_12od2odldd9g12a.R.inc(3477);treeWalker.clear();
        __CLR4_4_12od2odldd9g12a.R.inc(3478);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3479);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x2on();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3479,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x2on(){try{__CLR4_4_12od2odldd9g12a.R.inc(3479);
        __CLR4_4_12od2odldd9g12a.R.inc(3480);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3481);assertThat(ListTree.class, hasValidBeanConstructor());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void addRoot() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3482);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1sph43u2oq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.addRoot",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3482,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1sph43u2oq() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3482);
        __CLR4_4_12od2odldd9g12a.R.inc(3483);LOGGER.log("TEST CASE: addRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3484);TreeNode<Boolean> root = new TreeNode<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3485);root.setNodeName("ROOT");
        __CLR4_4_12od2odldd9g12a.R.inc(3486);TreeWalker<Boolean> walker = new ListTree<Boolean>(root);

        __CLR4_4_12od2odldd9g12a.R.inc(3487);assertEquals("ROOT", walker.getRoot().getNodeName());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failAddRootTwice() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3488);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ji6p622ow();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failAddRootTwice",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3488,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ji6p622ow(){try{__CLR4_4_12od2odldd9g12a.R.inc(3488);
        __CLR4_4_12od2odldd9g12a.R.inc(3489);LOGGER.log("TEST CASE: failAddRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3490);TreeNode<Boolean> root = new TreeNode<>("ROOT");
        __CLR4_4_12od2odldd9g12a.R.inc(3491);TreeWalker<Boolean> walker = new ListTree<Boolean>(root);

        __CLR4_4_12od2odldd9g12a.R.inc(3492);assertFalse(walker.addRoot(root));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void getRoot() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3493);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ovpzkx2p1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.getRoot",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3493,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ovpzkx2p1() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3493);
        __CLR4_4_12od2odldd9g12a.R.inc(3494);LOGGER.log("TEST CASE: getRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3495);TreeWalker<Boolean> walker
                = new ListTree<Boolean>(new TreeNode<Boolean>("Root Node"));

        __CLR4_4_12od2odldd9g12a.R.inc(3496);TreeNode<Boolean> root = walker.getRoot();

        __CLR4_4_12od2odldd9g12a.R.inc(3497);assertEquals("Root Node", walker.getRoot().getNodeName());
        __CLR4_4_12od2odldd9g12a.R.inc(3498);assertEquals("-1", walker.getRoot().getParent());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failGetRootNotExist() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3499);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1p1ej2z2p7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failGetRootNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3499,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1p1ej2z2p7(){try{__CLR4_4_12od2odldd9g12a.R.inc(3499);
        __CLR4_4_12od2odldd9g12a.R.inc(3500);LOGGER.log("TEST CASE: failGetRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3501);TreeWalker<Boolean> walker = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3502);assertNull(walker.getRoot());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void countNodes() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3503);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1drspgp2pb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.countNodes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3503,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1drspgp2pb() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3503);
        __CLR4_4_12od2odldd9g12a.R.inc(3504);LOGGER.log("TEST CASE: countNodes", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3505);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3506);assertEquals(12, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void countNodesEmptyTree() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3507);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1vrmj8w2pf();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.countNodesEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3507,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1vrmj8w2pf(){try{__CLR4_4_12od2odldd9g12a.R.inc(3507);
        __CLR4_4_12od2odldd9g12a.R.inc(3508);LOGGER.log("TEST CASE: countNodes", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3509);assertEquals(0, new ListTree<Boolean>().countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void addNode() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3510);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1b74mom2pi();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.addNode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3510,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1b74mom2pi() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3510);
        __CLR4_4_12od2odldd9g12a.R.inc(3511);LOGGER.log("TEST CASE: addNode", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3512);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3513);TreeNode<Boolean> node = new TreeNode<>("06.1");
        __CLR4_4_12od2odldd9g12a.R.inc(3514);node.setParent(
                treeWalker.getElementByName("06").get(0).getUuid()
        );
        __CLR4_4_12od2odldd9g12a.R.inc(3515);treeWalker.addNode(node);

        __CLR4_4_12od2odldd9g12a.R.inc(3516);assertEquals(13, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failAddEmptyNode() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3517);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ec265p2pp();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failAddEmptyNode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3517,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ec265p2pp() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3517);
        __CLR4_4_12od2odldd9g12a.R.inc(3518);LOGGER.log("TEST CASE: failAddEmptyNode", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3519);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3520);assertFalse(treeWalker.addNode(null));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failAddNodeOfSameNameAndParent() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3521);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1or6w052pt();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failAddNodeOfSameNameAndParent",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3521,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1or6w052pt() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3521);
        __CLR4_4_12od2odldd9g12a.R.inc(3522);LOGGER.log("TEST CASE: failAddNodeOfSameNameAndParent", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3523);TreeWalker<Boolean> walker = new ListTree<Boolean>();

        __CLR4_4_12od2odldd9g12a.R.inc(3524);TreeNode<Boolean> root = new TreeNode<>("Root");
        __CLR4_4_12od2odldd9g12a.R.inc(3525);TreeNode<Boolean> node_01 = new TreeNode<>("Node");
        __CLR4_4_12od2odldd9g12a.R.inc(3526);node_01.setParent(root.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3527);TreeNode<Boolean> node_02 = new TreeNode<>("Node");
        __CLR4_4_12od2odldd9g12a.R.inc(3528);node_02.setParent(root.getUuid());

        __CLR4_4_12od2odldd9g12a.R.inc(3529);assertTrue(walker.addRoot(root));
        __CLR4_4_12od2odldd9g12a.R.inc(3530);assertTrue(walker.addNode(node_01));
        __CLR4_4_12od2odldd9g12a.R.inc(3531);assertFalse(walker.addNode(node_02));

        __CLR4_4_12od2odldd9g12a.R.inc(3532);assertEquals(2, walker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failAddNodeOfSameUuid() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3533);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1wgo4xo2q5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failAddNodeOfSameUuid",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3533,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1wgo4xo2q5() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3533);
        __CLR4_4_12od2odldd9g12a.R.inc(3534);LOGGER.log("TEST CASE: failAddNodeOfSameUuid", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3535);TreeWalker<Boolean> walker = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3536);TreeNode<Boolean> node_01 = new TreeNode<>("01");
        __CLR4_4_12od2odldd9g12a.R.inc(3537);TreeNode<Boolean> node_02 = node_01.copy(node_01);
        __CLR4_4_12od2odldd9g12a.R.inc(3538);node_02.setNodeName("02");

        __CLR4_4_12od2odldd9g12a.R.inc(3539);assertEquals(node_01.getUuid(), node_02.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3540);assertEquals("01", node_01.getNodeName());
        __CLR4_4_12od2odldd9g12a.R.inc(3541);assertTrue(walker.addNode(node_01));
        __CLR4_4_12od2odldd9g12a.R.inc(3542);assertEquals("02", node_02.getNodeName());
        __CLR4_4_12od2odldd9g12a.R.inc(3543);assertFalse(walker.addNode(node_02));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void getLeafCount() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3544);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1qfylqa2qg();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.getLeafCount",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3544,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1qfylqa2qg() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3544);
        __CLR4_4_12od2odldd9g12a.R.inc(3545);LOGGER.log("TEST CASE: getLeafCount", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3546);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3547);assertEquals(5, treeWalker.getLeafs().size());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void isLeaf() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3548);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1jp2e3z2qk();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.isLeaf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3548,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1jp2e3z2qk() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3548);
        __CLR4_4_12od2odldd9g12a.R.inc(3549);LOGGER.log("TEST CASE: isLeaf", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3550);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3551);assertTrue(treeWalker.isLeaf(
                treeWalker.getElementByName("11").get(0))
        );
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failIsLeaf() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3552);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1bn42dv2qo();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failIsLeaf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3552,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1bn42dv2qo() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3552);
        __CLR4_4_12od2odldd9g12a.R.inc(3553);LOGGER.log("TEST CASE: failIsLeaf", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3554);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3555);assertFalse(treeWalker.isLeaf(
                treeWalker.getElementByName("01").get(0))
        );
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void getNodeByUuid() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3556);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1rn3o332qs();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.getNodeByUuid",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3556,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1rn3o332qs() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3556);
        __CLR4_4_12od2odldd9g12a.R.inc(3557);LOGGER.log("TEST CASE: getNodeByUuid", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3558);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3559);String uuid = this.treeWalker.getTree().get(5).getUuid();
        __CLR4_4_12od2odldd9g12a.R.inc(3560);TreeNode<Boolean> fetched = treeWalker.getNodeByUuid(uuid);

        __CLR4_4_12od2odldd9g12a.R.inc(3561);assertEquals(uuid, fetched.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3562);assertEquals("05", fetched.getNodeName());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failIsLeafByEmptyTree() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3563);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17gwd2t2qz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failIsLeafByEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3563,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17gwd2t2qz(){try{__CLR4_4_12od2odldd9g12a.R.inc(3563);
        __CLR4_4_12od2odldd9g12a.R.inc(3564);LOGGER.log("TEST CASE: failIsLeafByEmptyTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3565);TreeWalker<Boolean> emptyTree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3566);assertFalse(emptyTree.isLeaf(new TreeNode<Boolean>("mock")));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failGetNodeByUuidByEmptyTree() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3567);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1u6ekhd2r3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failGetNodeByUuidByEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3567,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1u6ekhd2r3(){try{__CLR4_4_12od2odldd9g12a.R.inc(3567);
        __CLR4_4_12od2odldd9g12a.R.inc(3568);LOGGER.log("TEST CASE: failGetNodeByUuidByEmptyTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3569);TreeWalker<Boolean> emptyTree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3570);assertNull(emptyTree.getNodeByUuid("uuid"));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failGetNodeByUuidByUuidNotExist() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3571);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1or4u5l2r7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failGetNodeByUuidByUuidNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3571,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1or4u5l2r7() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3571);
        __CLR4_4_12od2odldd9g12a.R.inc(3572);LOGGER.log("TEST CASE: failGetNodeByUuidByUuidNotExist", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3573);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3574);assertNull(treeWalker.getNodeByUuid("NotExist"));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void isNodeElementOfTree() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3575);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1suh89g2rb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.isNodeElementOfTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3575,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1suh89g2rb() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3575);
        __CLR4_4_12od2odldd9g12a.R.inc(3576);LOGGER.log("TEST CASE: isNodeElementOfTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3577);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3578);TreeNode<Boolean> node = treeWalker.getElementByName("07").get(0);
        __CLR4_4_12od2odldd9g12a.R.inc(3579);assertTrue(treeWalker.isElementOfTree(node));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failNodeIsElementOfTree() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3580);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xu28cy2rg();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failNodeIsElementOfTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3580,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xu28cy2rg(){try{__CLR4_4_12od2odldd9g12a.R.inc(3580);
        __CLR4_4_12od2odldd9g12a.R.inc(3581);LOGGER.log("TEST CASE: failNodeIsElementOfTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3582);assertFalse(new ListTree<Boolean>().isElementOfTree(new TreeNode<>("mock")));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failRemoveNode() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3583);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17wd25n2rj();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failRemoveNode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3583,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17wd25n2rj() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3583);
        __CLR4_4_12od2odldd9g12a.R.inc(3584);LOGGER.log("TEST CASE: failRemoveNode", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3585);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3586);assertFalse(treeWalker.removeNode(treeWalker.getTree().get(0)));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void isNameUnique() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3587);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13trfqr2rn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.isNameUnique",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3587,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13trfqr2rn() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3587);
        __CLR4_4_12od2odldd9g12a.R.inc(3588);LOGGER.log("TEST CASE: isNameUnique", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3589);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3590);assertEquals(1, treeWalker.isNameUnique("05"));
        __CLR4_4_12od2odldd9g12a.R.inc(3591);assertEquals(0, treeWalker.isNameUnique("00"));

        __CLR4_4_12od2odldd9g12a.R.inc(3592);TreeNode<Boolean> node = new TreeNode<>("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3593);node.setParent(treeWalker.getTree().get(3).getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3594);treeWalker.addNode(node);

        __CLR4_4_12od2odldd9g12a.R.inc(3595);assertEquals(2, treeWalker.isNameUnique("05"));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failIsNameUniqueByEmptyTree() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3596);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1luvadz2rw();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failIsNameUniqueByEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3596,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1luvadz2rw(){try{__CLR4_4_12od2odldd9g12a.R.inc(3596);
        __CLR4_4_12od2odldd9g12a.R.inc(3597);LOGGER.log("TEST CASE: failIsNameUniqueByEmptyTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3598);TreeWalker<Boolean> emptyTree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3599);assertEquals(0, emptyTree.isNameUnique("node"));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void getElementsByName() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3600);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1v27nu2s0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.getElementsByName",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3600,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1v27nu2s0() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3600);
        __CLR4_4_12od2odldd9g12a.R.inc(3601);LOGGER.log("TEST CASE: getElementsByName", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3602);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3603);TreeNode<Boolean> nodeA = new TreeNode<>("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3604);nodeA.setParent(treeWalker.getTree().get(3).getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3605);treeWalker.addNode(nodeA);
        __CLR4_4_12od2odldd9g12a.R.inc(3606);TreeNode<Boolean> nodeB = new TreeNode<>("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3607);nodeB.setParent(treeWalker.getTree().get(8).getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3608);treeWalker.addNode(nodeB);
        __CLR4_4_12od2odldd9g12a.R.inc(3609);TreeNode<Boolean> nodeC = new TreeNode<>("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3610);nodeC.setParent(treeWalker.getTree().get(2).getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3611);treeWalker.addNode(nodeC);

        __CLR4_4_12od2odldd9g12a.R.inc(3612);List<TreeNode<Boolean>> elements = treeWalker.getElementByName("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3613);assertEquals(4, elements.size());

        __CLR4_4_12od2odldd9g12a.R.inc(3614);assertEquals("05", elements.get(0).getNodeName());
        __CLR4_4_12od2odldd9g12a.R.inc(3615);assertEquals("05", elements.get(1).getNodeName());
        __CLR4_4_12od2odldd9g12a.R.inc(3616);assertEquals("05", elements.get(2).getNodeName());
        __CLR4_4_12od2odldd9g12a.R.inc(3617);assertEquals("05", elements.get(3).getNodeName());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void getElementByNameNotExist() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3618);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ocj3nx2si();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.getElementByNameNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3618,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ocj3nx2si() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3618);
        __CLR4_4_12od2odldd9g12a.R.inc(3619);LOGGER.log("TEST CASE: getElementsByNameNotExist", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3620);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3621);assertTrue(treeWalker.getElementByName("foo").isEmpty());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void getElementByNameInEmptyTree() {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3622);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ngl6e32sm();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.getElementByNameInEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3622,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ngl6e32sm(){try{__CLR4_4_12od2odldd9g12a.R.inc(3622);
        __CLR4_4_12od2odldd9g12a.R.inc(3623);LOGGER.log("TEST CASE: getElementsByNameInEmptyTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3624);TreeWalker<Boolean> emptyTree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3625);assertTrue(emptyTree.getElementByName("foo").isEmpty());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void pruneRoot() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3626);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xc9ysz2sq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.pruneRoot",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3626,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xc9ysz2sq() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3626);
        __CLR4_4_12od2odldd9g12a.R.inc(3627);LOGGER.log("TEST CASE: pruneRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3628);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3629);treeWalker.prune(treeWalker.getRoot());

        __CLR4_4_12od2odldd9g12a.R.inc(3630);assertEquals(0, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void pruneLeaf() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3631);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19smump2sv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.pruneLeaf",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3631,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19smump2sv() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3631);
        __CLR4_4_12od2odldd9g12a.R.inc(3632);LOGGER.log("TEST CASE: pruneLeaf", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3633);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3634);TreeNode<Boolean> cuttingNode = treeWalker.getElementByName("11").get(0);
        __CLR4_4_12od2odldd9g12a.R.inc(3635);assertTrue(treeWalker.isLeaf(cuttingNode));
        __CLR4_4_12od2odldd9g12a.R.inc(3636);assertEquals(12, treeWalker.countNodes());

        __CLR4_4_12od2odldd9g12a.R.inc(3637);treeWalker.prune(cuttingNode);
        __CLR4_4_12od2odldd9g12a.R.inc(3638);assertEquals(11, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void pruneElementIsNotInTree() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3639);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1h3hglb2t3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.pruneElementIsNotInTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3639,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1h3hglb2t3() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3639);
        __CLR4_4_12od2odldd9g12a.R.inc(3640);LOGGER.log("TEST CASE: pruneElementIsNotInTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3641);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3642);assertEquals(12, treeWalker.countNodes());

        __CLR4_4_12od2odldd9g12a.R.inc(3643);treeWalker.addNode(new TreeNode<Boolean>("the lonley outsider"));
        __CLR4_4_12od2odldd9g12a.R.inc(3644);assertEquals(13, treeWalker.countNodes());
        __CLR4_4_12od2odldd9g12a.R.inc(3645);assertFalse(treeWalker.validateTree(treeWalker.getTree()));

        __CLR4_4_12od2odldd9g12a.R.inc(3646);treeWalker.prune(treeWalker.getElementByName("the lonley outsider").get(0));
        __CLR4_4_12od2odldd9g12a.R.inc(3647);assertEquals(12, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void prune() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3648);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kg6n5d2tc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.prune",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3648,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kg6n5d2tc() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3648);
        __CLR4_4_12od2odldd9g12a.R.inc(3649);LOGGER.log("TEST CASE: prune", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3650);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3651);treeWalker.prune(treeWalker.getElementByName("01").get(0));
        __CLR4_4_12od2odldd9g12a.R.inc(3652);assertEquals(8, treeWalker.countNodes());
        __CLR4_4_12od2odldd9g12a.R.inc(3653);LOGGER.log("\n" + treeWalker.toString(), LogLevel.TRACE);
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failPruneByEmptyTree() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3654);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1h78b692ti();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failPruneByEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3654,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1h78b692ti() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3654);
        __CLR4_4_12od2odldd9g12a.R.inc(3655);LOGGER.log("TEST CASE: failPruneByEmptyTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3656);TreeWalker<Boolean> emptyTree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3657);assertEquals(0, emptyTree.countNodes());
        __CLR4_4_12od2odldd9g12a.R.inc(3658);assertThrows(Exception.class, () -> {
            __CLR4_4_12od2odldd9g12a.R.inc(3659);emptyTree.prune(new TreeNode<Boolean>("cut me"));
        });
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failPruneByEmptyNode() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3660);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11eh1lf2to();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failPruneByEmptyNode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3660,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11eh1lf2to() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3660);
        __CLR4_4_12od2odldd9g12a.R.inc(3661);LOGGER.log("TEST CASE: failPruneByEmptyNode", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3662);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3663);assertThrows(Exception.class, () -> {
            __CLR4_4_12od2odldd9g12a.R.inc(3664);treeWalker.prune(null);
        });
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void merge() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3665);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1esalj32tt();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.merge",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3665,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1esalj32tt() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3665);
        __CLR4_4_12od2odldd9g12a.R.inc(3666);LOGGER.log("TEST CASE: merge", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3667);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3668);TreeNode<Boolean> mergeID = treeWalker.getElementByName("03").get(0);
        __CLR4_4_12od2odldd9g12a.R.inc(3669);treeWalker.merge(mergeID.getUuid(), appendTree());
        __CLR4_4_12od2odldd9g12a.R.inc(3670);LOGGER.log("\n" + treeWalker.toString(), LogLevel.TRACE);

        __CLR4_4_12od2odldd9g12a.R.inc(3671);assertEquals(16, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failMerge() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3672);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_196xcqp2u0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failMerge",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3672,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_196xcqp2u0() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3672);
        __CLR4_4_12od2odldd9g12a.R.inc(3673);LOGGER.log("TEST CASE: failMerge", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3674);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3675);treeWalker.merge("node", null);
        __CLR4_4_12od2odldd9g12a.R.inc(3676);assertEquals(12, treeWalker.countNodes());

        __CLR4_4_12od2odldd9g12a.R.inc(3677);treeWalker.merge("node", new ListTree<Boolean>());
        __CLR4_4_12od2odldd9g12a.R.inc(3678);assertEquals(12, treeWalker.countNodes());
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void passValidateTree() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3679);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_17jc7qk2u7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.passValidateTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3679,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_17jc7qk2u7() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3679);
        __CLR4_4_12od2odldd9g12a.R.inc(3680);LOGGER.log("TEST CASE: passValidateTree", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3681);buildTree();

        __CLR4_4_12od2odldd9g12a.R.inc(3682);List<TreeNode<Boolean>> tree = treeWalker.getTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3683);assertTrue(treeWalker.validateTree(tree));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failValidateByEmptyTree() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3684);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_118uqbd2uc();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failValidateByEmptyTree",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3684,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_118uqbd2uc() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3684);
        __CLR4_4_12od2odldd9g12a.R.inc(3685);LOGGER.log("TEST CASE: failValidateByTreeRemoveNode", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3686);TreeWalker<Boolean> emptyTree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3687);assertFalse(emptyTree.validateTree(emptyTree.getTree()));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failValidateTreeRemoveNode() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3688);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1cgqrmp2ug();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failValidateTreeRemoveNode",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3688,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1cgqrmp2ug() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3688);
        __CLR4_4_12od2odldd9g12a.R.inc(3689);LOGGER.log("TEST CASE: failValidateTreeRemoveNode", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3690);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3691);assertFalse(treeWalker.removeNode(treeWalker.getElementByName("05").get(0)));
        __CLR4_4_12od2odldd9g12a.R.inc(3692);assertTrue(treeWalker.validateTree(treeWalker.getTree()));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failValidateTreeNodeWithEmptyParent() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3693);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xagays2ul();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failValidateTreeNodeWithEmptyParent",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3693,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xagays2ul() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3693);
        __CLR4_4_12od2odldd9g12a.R.inc(3694);LOGGER.log("TEST CASE: failValidateTreeNodeWithEmptyParent", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3695);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3696);TreeNode<Boolean> lost_01 = new TreeNode<>("lost");
        __CLR4_4_12od2odldd9g12a.R.inc(3697);treeWalker.addNode(lost_01);

        __CLR4_4_12od2odldd9g12a.R.inc(3698);assertFalse(treeWalker.validateTree(treeWalker.getTree()));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failValidateTreeNodeWithDisconnectedParent() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3699);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19q5ul62ur();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failValidateTreeNodeWithDisconnectedParent",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3699,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19q5ul62ur() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3699);
        __CLR4_4_12od2odldd9g12a.R.inc(3700);LOGGER.log("TEST CASE: failValidateTreeNodeWithDisconnectedParent", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3701);buildTree();
        __CLR4_4_12od2odldd9g12a.R.inc(3702);TreeNode<Boolean> lost_01 = new TreeNode<>("diconnected");
        __CLR4_4_12od2odldd9g12a.R.inc(3703);lost_01.setParent(StringUtils.generateUUID());
        __CLR4_4_12od2odldd9g12a.R.inc(3704);treeWalker.addNode(lost_01);

        __CLR4_4_12od2odldd9g12a.R.inc(3705);TreeNode<Boolean> lost_02 = new TreeNode<>("sub node 01");
        __CLR4_4_12od2odldd9g12a.R.inc(3706);lost_02.setParent(lost_01.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3707);treeWalker.addNode(lost_02);
        __CLR4_4_12od2odldd9g12a.R.inc(3708);TreeNode<Boolean> lost_03 = new TreeNode<>("sub node 02");
        __CLR4_4_12od2odldd9g12a.R.inc(3709);lost_03.setParent(lost_01.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3710);treeWalker.addNode(lost_03);

        __CLR4_4_12od2odldd9g12a.R.inc(3711);assertFalse(treeWalker.validateTree(treeWalker.getTree()));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failValidateTreeHasNoRoot() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3712);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1wvo4fm2v4();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failValidateTreeHasNoRoot",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3712,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1wvo4fm2v4() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3712);
        __CLR4_4_12od2odldd9g12a.R.inc(3713);LOGGER.log("TEST CASE: failValidateTreeHasNoRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3714);treeWalker.clear();

        __CLR4_4_12od2odldd9g12a.R.inc(3715);TreeWalker<Boolean> tree = new ListTree<Boolean>();
        __CLR4_4_12od2odldd9g12a.R.inc(3716);TreeNode<Boolean> n_01 = new TreeNode<>("01");
        __CLR4_4_12od2odldd9g12a.R.inc(3717);tree.addNode(n_01);
        __CLR4_4_12od2odldd9g12a.R.inc(3718);TreeNode<Boolean> n_04 = new TreeNode<>("04");
        __CLR4_4_12od2odldd9g12a.R.inc(3719);n_04.setParent(n_01.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3720);tree.addNode(n_04);
        __CLR4_4_12od2odldd9g12a.R.inc(3721);TreeNode<Boolean> n_05 = new TreeNode<>("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3722);n_05.setParent(n_01.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3723);tree.addNode(n_05);

        __CLR4_4_12od2odldd9g12a.R.inc(3724);assertFalse(treeWalker.validateTree(tree.getTree()));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    @Test
    void failValidateTreeHasMulitpleRoot() throws Exception {__CLR4_4_12od2odldd9g12a.R.globalSliceStart(getClass().getName(),3725);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1c0hget2vh();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12od2odldd9g12a.R.rethrow($CLV_t2$);}finally{__CLR4_4_12od2odldd9g12a.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.ListTreeTest.failValidateTreeHasMulitpleRoot",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3725,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1c0hget2vh() throws Exception{try{__CLR4_4_12od2odldd9g12a.R.inc(3725);
        __CLR4_4_12od2odldd9g12a.R.inc(3726);LOGGER.log("TEST CASE: failValidateTreeHasMulitpleRoot", LogLevel.DEBUG);

        __CLR4_4_12od2odldd9g12a.R.inc(3727);TreeNode<Boolean> node = new TreeNode<>("second ROOT");
        __CLR4_4_12od2odldd9g12a.R.inc(3728);node.setParent("-1");
        __CLR4_4_12od2odldd9g12a.R.inc(3729);treeWalker.addNode(node);

        __CLR4_4_12od2odldd9g12a.R.inc(3730);assertFalse(treeWalker.validateTree(treeWalker.getTree()));
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    private void buildTree() throws Exception {try{__CLR4_4_12od2odldd9g12a.R.inc(3731);
        //P:0
        __CLR4_4_12od2odldd9g12a.R.inc(3732);TreeNode<Boolean> n_01 = new TreeNode<>("01");
        __CLR4_4_12od2odldd9g12a.R.inc(3733);n_01.setParent(treeWalker.getRoot().getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3734);treeWalker.addNode(n_01);
        __CLR4_4_12od2odldd9g12a.R.inc(3735);TreeNode<Boolean> n_02 = new TreeNode<>("02");
        __CLR4_4_12od2odldd9g12a.R.inc(3736);n_02.setParent(treeWalker.getRoot().getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3737);treeWalker.addNode(n_02);
        __CLR4_4_12od2odldd9g12a.R.inc(3738);TreeNode<Boolean> n_03 = new TreeNode<>("03");
        __CLR4_4_12od2odldd9g12a.R.inc(3739);n_03.setParent(treeWalker.getRoot().getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3740);treeWalker.addNode(n_03);
        //P:1
        __CLR4_4_12od2odldd9g12a.R.inc(3741);TreeNode<Boolean> n_04 = new TreeNode<>("04");
        __CLR4_4_12od2odldd9g12a.R.inc(3742);n_04.setParent(n_01.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3743);treeWalker.addNode(n_04);
        __CLR4_4_12od2odldd9g12a.R.inc(3744);TreeNode<Boolean> n_05 = new TreeNode<>("05");
        __CLR4_4_12od2odldd9g12a.R.inc(3745);n_05.setParent(n_01.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3746);treeWalker.addNode(n_05);
        //P:2
        __CLR4_4_12od2odldd9g12a.R.inc(3747);TreeNode<Boolean> n_06 = new TreeNode<>("06");
        __CLR4_4_12od2odldd9g12a.R.inc(3748);n_06.setParent(n_02.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3749);treeWalker.addNode(n_06);
        //P:3
        __CLR4_4_12od2odldd9g12a.R.inc(3750);TreeNode<Boolean> n_07 = new TreeNode<>("07");
        __CLR4_4_12od2odldd9g12a.R.inc(3751);n_07.setParent(n_03.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3752);treeWalker.addNode(n_07);
        //P:5
        __CLR4_4_12od2odldd9g12a.R.inc(3753);TreeNode<Boolean> n_08 = new TreeNode<>("08");
        __CLR4_4_12od2odldd9g12a.R.inc(3754);n_08.setParent(n_05.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3755);treeWalker.addNode(n_08);
        //P:7
        __CLR4_4_12od2odldd9g12a.R.inc(3756);TreeNode<Boolean> n_09 = new TreeNode<>("09");
        __CLR4_4_12od2odldd9g12a.R.inc(3757);n_09.setParent(n_07.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3758);treeWalker.addNode(n_09);
        __CLR4_4_12od2odldd9g12a.R.inc(3759);TreeNode<Boolean> n_10 = new TreeNode<>("10");
        __CLR4_4_12od2odldd9g12a.R.inc(3760);n_10.setParent(n_07.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3761);treeWalker.addNode(n_10);
        //P:9
        __CLR4_4_12od2odldd9g12a.R.inc(3762);TreeNode<Boolean> n_11 = new TreeNode<>("11");
        __CLR4_4_12od2odldd9g12a.R.inc(3763);n_11.setParent(n_09.getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3764);treeWalker.addNode(n_11);
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}

    private TreeWalker<Boolean> appendTree() throws Exception {try{__CLR4_4_12od2odldd9g12a.R.inc(3765);
        __CLR4_4_12od2odldd9g12a.R.inc(3766);TreeWalker<Boolean> append = new ListTree<Boolean>(new TreeNode<>("sub tree"));
        //P:0
        __CLR4_4_12od2odldd9g12a.R.inc(3767);TreeNode<Boolean> n_01 = new TreeNode<>("S-01");
        __CLR4_4_12od2odldd9g12a.R.inc(3768);n_01.setParent(append.getRoot().getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3769);append.addNode(n_01);
        __CLR4_4_12od2odldd9g12a.R.inc(3770);TreeNode<Boolean> n_02 = new TreeNode<>("S-02");
        __CLR4_4_12od2odldd9g12a.R.inc(3771);n_02.setParent(append.getRoot().getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3772);append.addNode(n_02);
        __CLR4_4_12od2odldd9g12a.R.inc(3773);TreeNode<Boolean> n_03 = new TreeNode<>("S-03");
        __CLR4_4_12od2odldd9g12a.R.inc(3774);n_03.setParent(append.getRoot().getUuid());
        __CLR4_4_12od2odldd9g12a.R.inc(3775);append.addNode(n_03);

        __CLR4_4_12od2odldd9g12a.R.inc(3776);return append;
    }finally{__CLR4_4_12od2odldd9g12a.R.flushNeeded();}}
}
