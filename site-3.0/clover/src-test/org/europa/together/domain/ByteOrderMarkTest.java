/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unchecked")
public class ByteOrderMarkTest {static class __CLR4_4_13fz3fzldd9g143{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,4487,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ByteOrderMarkTest.class);

    @Test
    void enumName() {__CLR4_4_13fz3fzldd9g143.R.globalSliceStart(getClass().getName(),4463);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1b8b3t93fz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13fz3fzldd9g143.R.rethrow($CLV_t2$);}finally{__CLR4_4_13fz3fzldd9g143.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ByteOrderMarkTest.enumName",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4463,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1b8b3t93fz(){try{__CLR4_4_13fz3fzldd9g143.R.inc(4463);
        __CLR4_4_13fz3fzldd9g143.R.inc(4464);LOGGER.log("TEST CASE: enumName", LogLevel.DEBUG);

        __CLR4_4_13fz3fzldd9g143.R.inc(4465);assertEquals("NONE",
                ByteOrderMark.NONE.name());

        __CLR4_4_13fz3fzldd9g143.R.inc(4466);assertEquals("UTF_8",
                ByteOrderMark.UTF_8.name());
        __CLR4_4_13fz3fzldd9g143.R.inc(4467);assertEquals("UTF_16LE",
                ByteOrderMark.UTF_16LE.name());
        __CLR4_4_13fz3fzldd9g143.R.inc(4468);assertEquals("UTF_16BE",
                ByteOrderMark.UTF_16BE.name());

        __CLR4_4_13fz3fzldd9g143.R.inc(4469);assertEquals("UTF_32LE",
                ByteOrderMark.UTF_32LE.name());
        __CLR4_4_13fz3fzldd9g143.R.inc(4470);assertEquals("UTF_32BE",
                ByteOrderMark.UTF_32BE.name());
    }finally{__CLR4_4_13fz3fzldd9g143.R.flushNeeded();}}

    @Test
    void getBytes() {__CLR4_4_13fz3fzldd9g143.R.globalSliceStart(getClass().getName(),4471);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_16hgnrw3g7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13fz3fzldd9g143.R.rethrow($CLV_t2$);}finally{__CLR4_4_13fz3fzldd9g143.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ByteOrderMarkTest.getBytes",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4471,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_16hgnrw3g7(){try{__CLR4_4_13fz3fzldd9g143.R.inc(4471);
        __CLR4_4_13fz3fzldd9g143.R.inc(4472);LOGGER.log("TEST CASE: getBytes", LogLevel.DEBUG);

        __CLR4_4_13fz3fzldd9g143.R.inc(4473);assertArrayEquals(new byte[]{},
                ByteOrderMark.NONE.getBytes());

        __CLR4_4_13fz3fzldd9g143.R.inc(4474);assertArrayEquals(new byte[]{(byte) 0xEF, (byte) 0xBB, (byte) 0xBF},
                ByteOrderMark.UTF_8.getBytes());
        __CLR4_4_13fz3fzldd9g143.R.inc(4475);assertArrayEquals(new byte[]{(byte) 0xFF, (byte) 0xFE},
                ByteOrderMark.UTF_16LE.getBytes());
        __CLR4_4_13fz3fzldd9g143.R.inc(4476);assertArrayEquals(new byte[]{(byte) 0xFE, (byte) 0xFF},
                ByteOrderMark.UTF_16BE.getBytes());
        __CLR4_4_13fz3fzldd9g143.R.inc(4477);assertArrayEquals(new byte[]{(byte) 0xFF, (byte) 0xFE, (byte) 0x00, (byte) 0x00},
                ByteOrderMark.UTF_32LE.getBytes());
        __CLR4_4_13fz3fzldd9g143.R.inc(4478);assertArrayEquals(new byte[]{(byte) 0x00, (byte) 0x00, (byte) 0xFE, (byte) 0xFF},
                ByteOrderMark.UTF_32BE.getBytes());
    }finally{__CLR4_4_13fz3fzldd9g143.R.flushNeeded();}}

    @Test
    void enumValues() {__CLR4_4_13fz3fzldd9g143.R.globalSliceStart(getClass().getName(),4479);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kdipuy3gf();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13fz3fzldd9g143.R.rethrow($CLV_t2$);}finally{__CLR4_4_13fz3fzldd9g143.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ByteOrderMarkTest.enumValues",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4479,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kdipuy3gf(){try{__CLR4_4_13fz3fzldd9g143.R.inc(4479);
        __CLR4_4_13fz3fzldd9g143.R.inc(4480);LOGGER.log("TEST CASE: enumValues", LogLevel.DEBUG);

        __CLR4_4_13fz3fzldd9g143.R.inc(4481);assertEquals("NONE",
                ByteOrderMark.NONE.toString());

        __CLR4_4_13fz3fzldd9g143.R.inc(4482);assertEquals("UTF-8",
                ByteOrderMark.UTF_8.toString());
        __CLR4_4_13fz3fzldd9g143.R.inc(4483);assertEquals("UTF-16LE",
                ByteOrderMark.UTF_16LE.toString());
        __CLR4_4_13fz3fzldd9g143.R.inc(4484);assertEquals("UTF-16BE",
                ByteOrderMark.UTF_16BE.toString());

        __CLR4_4_13fz3fzldd9g143.R.inc(4485);assertEquals("UTF-32LE",
                ByteOrderMark.UTF_32LE.toString());
        __CLR4_4_13fz3fzldd9g143.R.inc(4486);assertEquals("UTF-32BE",
                ByteOrderMark.UTF_32BE.toString());
    }finally{__CLR4_4_13fz3fzldd9g143.R.flushNeeded();}}
}
