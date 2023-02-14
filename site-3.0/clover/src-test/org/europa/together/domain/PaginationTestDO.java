/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.europa.together.utils.StringUtils;

@Entity
@Table(name = "PAGINATION_TEST")
public class PaginationTestDO implements Serializable {static class __CLR4_4_13o83o8ldd9g14u{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,4798,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 9999L;

    /**
     * The name of the used database table for this domain object.
     */
    public static final String TABLE_NAME = "PAGINATION_TEST";

    @Id //validate uuid
    @Column(name = "IDX")
    private String uuid;

    @Column(name = "INT_VALUE")
    private Integer int_number;

    @Column(name = "FLOAT_VALUE")
    private Float float_number;

    @Column(name = "DATE_VALUE")
    private Date currentDate;

    @Column(name = "CONF_KEY")
    private String key;

    @Column(name = "CONF_VALUE")
    private String value;

    @Column(name = "MODUL_NAME")
    private String modulName;

    @Column(name = "CONF_SET")
    private String configurationSet;

    @Column(name = "DEPRECATED")
    private boolean deprecated;

    /**
     * Constructor.
     */
    public PaginationTestDO() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4760);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4761);this.uuid = StringUtils.generateUUID();
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter / Setter">
    public String getUuid() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4762);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4763);return uuid;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setUuid(String uuid) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4764);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4765);this.uuid = uuid;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public Integer getInt_number() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4766);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4767);return int_number;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setInt_number(Integer int_number) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4768);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4769);this.int_number = int_number;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public Float getFloat_number() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4770);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4771);return float_number;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setFloat_number(Float float_number) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4772);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4773);this.float_number = float_number;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public Date getCurrentDate() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4774);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4775);return currentDate;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setCurrentDate(Date currentDate) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4776);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4777);this.currentDate = currentDate;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public String getKey() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4778);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4779);return key;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setKey(String key) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4780);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4781);this.key = key;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public String getValue() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4782);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4783);return value;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setValue(String value) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4784);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4785);this.value = value;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public String getModulName() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4786);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4787);return modulName;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setModulName(String modulName) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4788);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4789);this.modulName = modulName;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public String getConfigurationSet() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4790);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4791);return configurationSet;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setConfigurationSet(String configurationSet) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4792);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4793);this.configurationSet = configurationSet;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public boolean isDeprecated() {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4794);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4795);return deprecated;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}

    public void setDeprecated(boolean deprecated) {try{__CLR4_4_13o83o8ldd9g14u.R.inc(4796);
        __CLR4_4_13o83o8ldd9g14u.R.inc(4797);this.deprecated = deprecated;
    }finally{__CLR4_4_13o83o8ldd9g14u.R.flushNeeded();}}
    //</editor-fold>
}
