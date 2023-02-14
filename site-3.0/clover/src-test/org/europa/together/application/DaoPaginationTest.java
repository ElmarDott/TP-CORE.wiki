/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.business.PaginationTestDAO;
import org.europa.together.domain.JpaPagination;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.PaginationTestDO;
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
public class DaoPaginationTest {static class __CLR4_4_1245245ldd9g10d{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,2866,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(DaoPaginationTest.class);

    private static final String FLUSH_TABLE
            = "TRUNCATE TABLE " + PaginationTestDO.TABLE_NAME + ";";
    private static final String FILE
            = "org/europa/together/sql/pagination-test.sql";

    @Autowired
    private PaginationTestDAO paginationTestDAO;

    private static DatabaseActions jdbcActions = new JdbcActions();

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_1245245ldd9g10d.R.inc(2741);
        __CLR4_4_1245245ldd9g10d.R.inc(2742);Assumptions.assumeTrue(jdbcActions.connect("test"));

        __CLR4_4_1245245ldd9g10d.R.inc(2743);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
        __CLR4_4_1245245ldd9g10d.R.inc(2744);jdbcActions.executeSqlFromClasspath(FILE);
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @AfterAll
    static void tearDown() throws Exception {try{__CLR4_4_1245245ldd9g10d.R.inc(2745);
        __CLR4_4_1245245ldd9g10d.R.inc(2746);jdbcActions.executeQuery(FLUSH_TABLE);
        __CLR4_4_1245245ldd9g10d.R.inc(2747);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_1245245ldd9g10d.R.inc(2748);
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() throws Exception {try{__CLR4_4_1245245ldd9g10d.R.inc(2749);
        __CLR4_4_1245245ldd9g10d.R.inc(2750);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void emptyListAll() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2751);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ghvgrh24f();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.emptyListAll",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2751,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ghvgrh24f() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2751);
        __CLR4_4_1245245ldd9g10d.R.inc(2752);LOGGER.log("TEST CASE: emptyListAllAsc", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2753);jdbcActions.executeQuery(FLUSH_TABLE);
        __CLR4_4_1245245ldd9g10d.R.inc(2754);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2755);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        //restore DB before test in the case the tests fail
        __CLR4_4_1245245ldd9g10d.R.inc(2756);jdbcActions.executeSqlFromClasspath(FILE);

        __CLR4_4_1245245ldd9g10d.R.inc(2757);assertNotNull(result);
        __CLR4_4_1245245ldd9g10d.R.inc(2758);assertEquals(0, result.size());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void listAllAsc() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2759);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1mn2yfp24n();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.listAllAsc",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2759,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1mn2yfp24n() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2759);
        __CLR4_4_1245245ldd9g10d.R.inc(2760);LOGGER.log("TEST CASE: listAllAsc", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2761);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2762);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2763);assertEquals(101, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2764);assertEquals("88888888-0000-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2765);assertEquals("88888888-0100-4444-4444-cccccccccc", result.get(result.size() - 1).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void listAllDesc() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2766);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_138f7rv24u();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.listAllDesc",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2766,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_138f7rv24u() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2766);
        __CLR4_4_1245245ldd9g10d.R.inc(2767);LOGGER.log("TEST CASE: listAllDesc", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2768);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2769);pivotElement.setSorting(JpaPagination.ORDER_DESC);
        __CLR4_4_1245245ldd9g10d.R.inc(2770);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2771);assertEquals(101, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2772);assertEquals("88888888-0100-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2773);assertEquals("88888888-0000-4444-4444-cccccccccc", result.get(result.size() - 1).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void limitAsc() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2774);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1p96a7x252();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.limitAsc",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2774,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1p96a7x252() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2774);
        __CLR4_4_1245245ldd9g10d.R.inc(2775);LOGGER.log("TEST CASE: limitAsc", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2776);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2777);pivotElement.setPageSize(35);
        __CLR4_4_1245245ldd9g10d.R.inc(2778);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2779);assertEquals(35, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2780);assertEquals("88888888-0000-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2781);assertEquals("88888888-0034-4444-4444-cccccccccc", result.get(result.size() - 1).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void limitDesc() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2782);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1d86b3n25a();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.limitDesc",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2782,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1d86b3n25a() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2782);
        __CLR4_4_1245245ldd9g10d.R.inc(2783);LOGGER.log("TEST CASE: limitDesc", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2784);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2785);pivotElement.setPageSize(3);
        __CLR4_4_1245245ldd9g10d.R.inc(2786);pivotElement.setSorting(JpaPagination.ORDER_DESC);
        __CLR4_4_1245245ldd9g10d.R.inc(2787);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2788);assertEquals(3, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2789);assertEquals("88888888-0100-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2790);assertEquals("88888888-0098-4444-4444-cccccccccc", result.get(result.size() - 1).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void pageAhead() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2791);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1l44y9l25j();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.pageAhead",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2791,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1l44y9l25j() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2791);
        __CLR4_4_1245245ldd9g10d.R.inc(2792);LOGGER.log("TEST CASE: pageAhead", LogLevel.DEBUG);

        //start element for pagination
        __CLR4_4_1245245ldd9g10d.R.inc(2793);String primareyKey = "88888888-0027-4444-4444-cccccccccc";

        __CLR4_4_1245245ldd9g10d.R.inc(2794);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2795);pivotElement.setPageSize(5);
        __CLR4_4_1245245ldd9g10d.R.inc(2796);pivotElement.setPageBreak(primareyKey);
        __CLR4_4_1245245ldd9g10d.R.inc(2797);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2798);assertEquals(5, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2799);assertEquals(primareyKey, result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2800);assertEquals("88888888-0031-4444-4444-cccccccccc", result.get(4).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void pageBackwards() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2801);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ze3p2w25t();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.pageBackwards",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2801,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ze3p2w25t() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2801);
        __CLR4_4_1245245ldd9g10d.R.inc(2802);LOGGER.log("TEST CASE: pageBackwards", LogLevel.DEBUG);

        //start element for pagination
        __CLR4_4_1245245ldd9g10d.R.inc(2803);String primareyKey = "88888888-0027-4444-4444-cccccccccc";

        __CLR4_4_1245245ldd9g10d.R.inc(2804);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2805);pivotElement.setPageSize(5);
        __CLR4_4_1245245ldd9g10d.R.inc(2806);pivotElement.setPageBreak(primareyKey);
        __CLR4_4_1245245ldd9g10d.R.inc(2807);pivotElement.setPaging(JpaPagination.PAGING_BACKWARD);
        __CLR4_4_1245245ldd9g10d.R.inc(2808);pivotElement.setSorting(JpaPagination.ORDER_DESC);
        __CLR4_4_1245245ldd9g10d.R.inc(2809);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2810);assertEquals(5, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2811);assertEquals(primareyKey, result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2812);assertEquals("88888888-0023-4444-4444-cccccccccc", result.get(4).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void fetchEndOfList() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2813);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1lfr803265();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.fetchEndOfList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2813,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1lfr803265() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2813);
        __CLR4_4_1245245ldd9g10d.R.inc(2814);LOGGER.log("TEST CASE: fetchEndOfList", LogLevel.DEBUG);

        //start element for pagination
        __CLR4_4_1245245ldd9g10d.R.inc(2815);String primareyKey = "88888888-0081-4444-4444-cccccccccc";

        __CLR4_4_1245245ldd9g10d.R.inc(2816);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2817);pivotElement.setPageSize(27);
        __CLR4_4_1245245ldd9g10d.R.inc(2818);pivotElement.setPageBreak(primareyKey);
        __CLR4_4_1245245ldd9g10d.R.inc(2819);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2820);assertEquals(20, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2821);assertEquals(primareyKey, result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2822);assertEquals("88888888-0100-4444-4444-cccccccccc", result.get(19).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void fetchLessResultsThanAPage() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2823);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1sypqbx26f();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.fetchLessResultsThanAPage",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2823,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1sypqbx26f() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2823);
        __CLR4_4_1245245ldd9g10d.R.inc(2824);LOGGER.log("TEST CASE: fetchLessResultsThanAPage", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2825);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2826);pivotElement.setPageSize(150);
        __CLR4_4_1245245ldd9g10d.R.inc(2827);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2828);assertEquals(101, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2829);assertEquals("88888888-0000-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2830);assertEquals("88888888-0100-4444-4444-cccccccccc", result.get(100).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void simpleResultFilterWhitoutPagination() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2831);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1xv6n8426n();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.simpleResultFilterWhitoutPagination",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2831,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1xv6n8426n() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2831);
        __CLR4_4_1245245ldd9g10d.R.inc(2832);LOGGER.log("TEST CASE: simpleResultFilterWhitoutPagination", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2833);Map<String, String> filters = new HashMap<>();
        __CLR4_4_1245245ldd9g10d.R.inc(2834);filters.put("modulName", "default");

        __CLR4_4_1245245ldd9g10d.R.inc(2835);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2836);pivotElement.setFilterStringCriteria(filters);

        __CLR4_4_1245245ldd9g10d.R.inc(2837);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2838);assertEquals(26, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2839);assertEquals("88888888-0050-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2840);assertEquals("88888888-0075-4444-4444-cccccccccc", result.get(25).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void simpleResultFilterWithPagination() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2841);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1n272sy26x();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.simpleResultFilterWithPagination",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2841,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1n272sy26x() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2841);
        __CLR4_4_1245245ldd9g10d.R.inc(2842);LOGGER.log("TEST CASE: simpleResultFilterWithPagination", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2843);Map<String, String> filters = new HashMap<>();
        __CLR4_4_1245245ldd9g10d.R.inc(2844);filters.put("modulName", "default");

        __CLR4_4_1245245ldd9g10d.R.inc(2845);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2846);pivotElement.setFilterStringCriteria(filters);
        __CLR4_4_1245245ldd9g10d.R.inc(2847);pivotElement.setPageSize(8);
        __CLR4_4_1245245ldd9g10d.R.inc(2848);pivotElement.setPageBreak("88888888-0057-4444-4444-cccccccccc");

        __CLR4_4_1245245ldd9g10d.R.inc(2849);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2850);assertEquals(8, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2851);assertEquals("88888888-0057-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2852);assertEquals("88888888-0064-4444-4444-cccccccccc", result.get(7).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}

    @Test
    void complexResultFilterWithPagination() throws Exception {__CLR4_4_1245245ldd9g10d.R.globalSliceStart(getClass().getName(),2853);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1jfmcl0279();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_1245245ldd9g10d.R.rethrow($CLV_t2$);}finally{__CLR4_4_1245245ldd9g10d.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.DaoPaginationTest.complexResultFilterWithPagination",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),2853,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1jfmcl0279() throws Exception{try{__CLR4_4_1245245ldd9g10d.R.inc(2853);
        __CLR4_4_1245245ldd9g10d.R.inc(2854);LOGGER.log("TEST CASE: complexResultFilterWithPagination", LogLevel.DEBUG);

        __CLR4_4_1245245ldd9g10d.R.inc(2855);Map<String, String> filters = new HashMap<>();
        __CLR4_4_1245245ldd9g10d.R.inc(2856);filters.put("modulName", "test");
        __CLR4_4_1245245ldd9g10d.R.inc(2857);filters.put("configurationSet", "AAA");

        __CLR4_4_1245245ldd9g10d.R.inc(2858);JpaPagination pivotElement = new JpaPagination("uuid");
        __CLR4_4_1245245ldd9g10d.R.inc(2859);pivotElement.setFilterStringCriteria(filters);
        __CLR4_4_1245245ldd9g10d.R.inc(2860);pivotElement.setPageSize(8);
        __CLR4_4_1245245ldd9g10d.R.inc(2861);pivotElement.setPageBreak("88888888-0005-4444-4444-cccccccccc");

        __CLR4_4_1245245ldd9g10d.R.inc(2862);List<PaginationTestDO> result = paginationTestDAO.listAllElements(pivotElement);

        __CLR4_4_1245245ldd9g10d.R.inc(2863);assertEquals(5, result.size());
        __CLR4_4_1245245ldd9g10d.R.inc(2864);assertEquals("88888888-0005-4444-4444-cccccccccc", result.get(0).getUuid());
        __CLR4_4_1245245ldd9g10d.R.inc(2865);assertEquals("88888888-0009-4444-4444-cccccccccc", result.get(4).getUuid());
    }finally{__CLR4_4_1245245ldd9g10d.R.flushNeeded();}}
}
