/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

public class JacksonObjectTest {static class __CLR4_4_13jh3jhldd9g14f{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,4607,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private String id;
    private String key;
    private int value;
    private boolean activation;

    @Override
    public String toString() {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4589);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4590);return "JacksonObjectTest{" + "id=" + id
                + ", key=" + key
                + ", value=" + value
                + ", activation=" + activation
                + '}';
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public String getId() {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4591);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4592);return id;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public void setId(String id) {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4593);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4594);this.id = id;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public String getKey() {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4595);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4596);return key;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public void setKey(String key) {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4597);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4598);this.key = key;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public int getValue() {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4599);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4600);return value;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public void setValue(int value) {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4601);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4602);this.value = value;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public boolean isActivation() {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4603);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4604);return activation;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}

    public void setActivation(boolean activation) {try{__CLR4_4_13jh3jhldd9g14f.R.inc(4605);
        __CLR4_4_13jh3jhldd9g14f.R.inc(4606);this.activation = activation;
    }finally{__CLR4_4_13jh3jhldd9g14f.R.flushNeeded();}}
}
