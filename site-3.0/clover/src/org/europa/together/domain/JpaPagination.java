/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Be always aware, when using listAll() because some database tables with a
 * giant amount of rows will slow down your application dramatically. The
 * JpaPagination is designed to limit your result set. It avoid a slow
 * performing OFFSET and implement instead the seek method.
 * <br>
 * To secure a correct result set, the results aer by default sorted by the
 * primary key of the database table in an ascending manner. This behavior can
 * be changed.
 * <br>
 * Its necessary to define the Primary Key from the Domain Object and not from
 * the database table name.
 */
public class JpaPagination {public static class __CLR4_4_11e31e3ldd9g0wc{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1850,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    /**
     * Ascending sorting order of the whole result set.
     */
    public static final String ORDER_ASC = "ASC";
    /**
     * Descending sorting order of the whole result set.
     */
    public static final String ORDER_DESC = "DESC";
    /**
     * Define if the pagination goes ahead.
     */
    public static final String PAGING_FOREWARD = "FW";
    /**
     * Define if the pgination goes backwards.
     */
    public static final String PAGING_BACKWARD = "BW";

    private String sorting;
    private String paging;
    private int pageSize;
    private String primaryKey;
    private String pageBreak;
    private String additionalOrdering;
    private Map<String, String> filterStringCriteria = new HashMap<>();
    private Map<String, Boolean> filterBooleanCriteria = new HashMap<>();
    private Map<String, Integer> filterIntegerCriteria = new HashMap<>();
    private Map<String, Float> filterFloatCriteria = new HashMap<>();
    private Map<String, Date> filterDateCriteria = new HashMap<>();

    /**
     * Default Constructor.
     */
    public JpaPagination() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1803);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1804);this.pageSize = 0;
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1805);this.sorting = ORDER_ASC;
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1806);this.paging = PAGING_FOREWARD;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Allow to set the PrimaryKey (PK) of the database table. Be aware, that
     * the PK is not the colum name of the table. The PK is defined by Domain
     * Object is used.
     *
     * @param primaryKey as String
     */
    public JpaPagination(final String primaryKey) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1807);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1808);this.primaryKey = primaryKey;
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1809);this.pageSize = 0;
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1810);this.sorting = ORDER_ASC;
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1811);this.paging = PAGING_FOREWARD;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    @Override
    public String toString() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1812);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1813);return "JpaPagination{"
                + "sorting=" + sorting
                + ", paging=" + paging
                + ", pageSize=" + pageSize
                + ", primaryKey=" + primaryKey
                + ", pageBreak=" + pageBreak
                + ", additionalOrdering=" + additionalOrdering
                + ", filterStringCriteria=" + this.filterStringCriteria
                + ", filterBooleanCriteria=" + this.filterBooleanCriteria
                + ", filterIntegerCriteria=" + this.filterIntegerCriteria
                + ", filterFloatCriteria=" + this.filterFloatCriteria
                + ", filterDateCriteria=" + this.filterDateCriteria
                + '}';
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter / Setter">
    /**
     * get the amount of elements will be placed on a page.
     *
     * @return pageSize as Integer
     */
    public int getPageSize() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1814);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1815);return pageSize;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Define the amount of elements will be placed on a page.
     *
     * @param limit as Integer
     */
    public void setPageSize(final int limit) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1816);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1817);this.pageSize = limit;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get if the sorting is DESC or ASC.
     *
     * @return sorting as String
     */
    public String getSorting() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1818);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1819);return sorting;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Define if the sorting is DESC or ASC.
     *
     * @param ordering as String
     */
    public void setSorting(final String ordering) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1820);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1821);this.sorting = ordering;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get the direction (forward or backward) of the paging.
     *
     * @return paging as String
     */
    public String getPaging() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1822);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1823);return paging;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Define the direction (forward or backward) of the paging.
     *
     * @param direction as String
     */
    public void setPaging(final String direction) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1824);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1825);this.paging = direction;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get the defined primarey key of the Domain Object.
     *
     * @return primaryKey as String
     */
    public String getPrimaryKey() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1826);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1827);return primaryKey;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Set the primarey key of the Domain Object.
     *
     * @param primaryKey as String
     */
    public void setPrimaryKey(final String primaryKey) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1828);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1829);this.primaryKey = primaryKey;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get the pivot element, where the page break occur.
     *
     * @return peageBreak as String
     */
    public String getPageBreak() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1830);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1831);return pageBreak;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Define the pivot element, where the page break occur.
     *
     * @param pageBreak as String
     */
    public void setPageBreak(final String pageBreak) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1832);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1833);this.pageBreak = pageBreak;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get the 2 nd parameter, besides the primarey key for ordering the result
     * set.
     *
     * @return additionalOrdering as String
     */
    public String getAdditionalOrdering() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1834);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1835);return additionalOrdering;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Set the 2 nd parameter, besides the primarey key for ordering the result
     * set.
     *
     * @param additionalOrdering as String
     */
    public void setAdditionalOrdering(final String additionalOrdering) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1836);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1837);this.additionalOrdering = additionalOrdering;
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get all <b>String</b> based filters &gt;KEY, Value&lt; to reduce the
     * result set.
     *
     * @return filterStringCriteria as Map
     */
    public Map<String, String> getFilterStringCriteria() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1838);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1839);return Map.copyOf(filterStringCriteria);
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Set all <b>String</b> based filters &gt;KEY, Value&lt; to reduce the
     * result set.
     *
     * @param filterStringCriteria as Map
     */
    public void setFilterStringCriteria(final Map<String, String> filterStringCriteria) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1840);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1841);this.filterStringCriteria.putAll(filterStringCriteria);
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get all <b>Boolean</b> based filters &gt;KEY, Value&lt; to reduce the
     * result set.
     *
     * @return filterBooleanCriteria as Map
     */
    public Map<String, Boolean> getFilterBooleanCriteria() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1842);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1843);return Map.copyOf(filterBooleanCriteria);
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Set all <b>Boolean</b> based filters &gt;KEY, Value&lt; to reduce the
     * result set.
     *
     * @param filterBooleanCriteria as Map
     */
    public void setFilterBooleanCriteria(final Map<String, Boolean> filterBooleanCriteria) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1844);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1845);this.filterBooleanCriteria.putAll(filterBooleanCriteria);
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Get all <b>Integer</b> based filters &gt;KEY, Value&lt; to reduce the
     * result set.
     *
     * @return filterIntegerCriteria as Map
     */
    public Map<String, Integer> getFilterIntegerCriteria() {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1846);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1847);return Map.copyOf(filterIntegerCriteria);
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}

    /**
     * Set all <b>Integer</b> based filters &gt;KEY, Value&lt; to reduce the
     * result set.
     *
     * @param filterIntegerCriteria as Map
     */
    public void setFilterIntegerCriteria(final Map<String, Integer> filterIntegerCriteria) {try{__CLR4_4_11e31e3ldd9g0wc.R.inc(1848);
        __CLR4_4_11e31e3ldd9g0wc.R.inc(1849);this.filterIntegerCriteria.putAll(filterIntegerCriteria);
    }finally{__CLR4_4_11e31e3ldd9g0wc.R.flushNeeded();}}
    //</editor-fold>
}
