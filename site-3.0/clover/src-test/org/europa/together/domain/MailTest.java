/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import java.util.ArrayList;
import java.util.List;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.utils.Constraints;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unchecked")
public class MailTest {static class __CLR4_4_13kz3kzldd9g14q{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,4760,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(MailTest.class);

    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes";

    @Test
    void constructor() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4643);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x3kz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4643,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x3kz(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4643);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4644);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4645);assertThat(Mail.class, hasValidBeanConstructor());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void getDefaultMimeType() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4646);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1owbqxs3l2();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.getDefaultMimeType",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4646,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1owbqxs3l2(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4646);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4647);LOGGER.log("TEST CASE: getDefaultMimeType", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4648);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4649);assertEquals("plain", mail.getMimeType());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void setHtmlMimeType() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4650);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1df6tvm3l6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.setHtmlMimeType",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4650,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1df6tvm3l6(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4650);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4651);LOGGER.log("TEST CASE: setHtmlMimeType", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4652);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4653);mail.setMimeTypeToHTML();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4654);assertEquals("html", mail.getMimeType());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void setPlainMimeType() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4655);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1i83s8t3lb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.setPlainMimeType",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4655,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1i83s8t3lb(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4655);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4656);LOGGER.log("TEST CASE: setPlainMimeType", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4657);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4658);mail.setMimeTypeToHTML();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4659);mail.setMimeTypeToText();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4660);assertEquals("plain", mail.getMimeType());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void recipients() throws Exception {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4661);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1g3r6nz3lh();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.recipients",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4661,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1g3r6nz3lh() throws Exception{try{__CLR4_4_13kz3kzldd9g14q.R.inc(4661);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4662);LOGGER.log("TEST CASE: recipients", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4663);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4664);LOGGER.log("Inital empty recipient list.", LogLevel.DEBUG);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4665);assertEquals(0, mail.getRecipentList().size());

        __CLR4_4_13kz3kzldd9g14q.R.inc(4666);mail.addRecipent("user_01@sample.org");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4667);assertEquals(1, mail.getRecipentList().size());
        __CLR4_4_13kz3kzldd9g14q.R.inc(4668);assertEquals("user_01@sample.org", mail.getRecipentList().get(0).getAddress());

        __CLR4_4_13kz3kzldd9g14q.R.inc(4669);mail.addRecipent("user_02@sample.org");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4670);assertEquals(2, mail.getRecipentList().size());
        __CLR4_4_13kz3kzldd9g14q.R.inc(4671);assertEquals("user_02@sample.org", mail.getRecipentList().get(1).getAddress());

        __CLR4_4_13kz3kzldd9g14q.R.inc(4672);LOGGER.log("Clear recipient list.", LogLevel.DEBUG);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4673);mail.clearRecipents();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4674);assertEquals(0, mail.getRecipentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void addRecipentDetectDoubleEntries() throws Exception {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4675);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1pquq4y3lv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.addRecipentDetectDoubleEntries",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4675,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1pquq4y3lv() throws Exception{try{__CLR4_4_13kz3kzldd9g14q.R.inc(4675);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4676);LOGGER.log("TEST CASE: addRecipentDetectDoubleEntries", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4677);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4678);mail.addRecipent("success@domain.test");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4679);mail.addRecipent("success@domain.test");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4680);mail.addRecipent("no_mail@domain.eu");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4681);mail.addRecipent("no_mail@domain.eu");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4682);assertEquals(2, mail.getRecipentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void addRecipentValidationFail() throws Exception {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4683);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1f7yej13m3();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.addRecipentValidationFail",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4683,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1f7yej13m3() throws Exception{try{__CLR4_4_13kz3kzldd9g14q.R.inc(4683);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4684);LOGGER.log("TEST CASE: addRecipentValidationFail", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4685);Mail mail = new Mail();

        __CLR4_4_13kz3kzldd9g14q.R.inc(4686);assertThrows(Exception.class, () -> {
            __CLR4_4_13kz3kzldd9g14q.R.inc(4687);assertFalse(mail.addRecipent("@domain"));
        });
        __CLR4_4_13kz3kzldd9g14q.R.inc(4688);assertThrows(Exception.class, () -> {
            __CLR4_4_13kz3kzldd9g14q.R.inc(4689);assertFalse(mail.addRecipent("no_mail.domain"));
        });
        __CLR4_4_13kz3kzldd9g14q.R.inc(4690);assertThrows(Exception.class, () -> {
            __CLR4_4_13kz3kzldd9g14q.R.inc(4691);assertFalse(mail.addRecipent("success@domain"));
        });
        __CLR4_4_13kz3kzldd9g14q.R.inc(4692);assertThrows(Exception.class, () -> {
            __CLR4_4_13kz3kzldd9g14q.R.inc(4693);assertFalse(mail.addRecipent("fail"));
        });
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void addRecipientList() throws Exception {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4694);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_181hr5p3me();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.addRecipientList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4694,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_181hr5p3me() throws Exception{try{__CLR4_4_13kz3kzldd9g14q.R.inc(4694);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4695);LOGGER.log("TEST CASE: addRecipientList", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4696);List<String> recipients = new ArrayList<>();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4697);recipients.add("test@sample.com");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4698);recipients.add("test_01@sample.com");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4699);recipients.add("test_02@sample.com");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4700);recipients.add("test_03@sample.com");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4701);recipients.add("test@sample.com");

        __CLR4_4_13kz3kzldd9g14q.R.inc(4702);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4703);mail.addRecipientList(recipients);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4704);assertEquals(4, mail.getRecipentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void content() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4705);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1bk63ds3mp();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.content",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4705,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1bk63ds3mp(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4705);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4706);LOGGER.log("TEST CASE: content", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4707);String content = "<h1>E Mail>/h1><p>this is the content of the email.";
        __CLR4_4_13kz3kzldd9g14q.R.inc(4708);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4709);mail.setMessage(content);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4710);assertEquals(content, mail.getMessage());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void subject() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4711);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1iiphbn3mv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.subject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4711,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1iiphbn3mv(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4711);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4712);LOGGER.log("TEST CASE: subject", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4713);String subject = "E-MAil Topic";
        __CLR4_4_13kz3kzldd9g14q.R.inc(4714);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4715);mail.setSubject(subject);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4716);assertEquals(subject, mail.getSubject());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void attachments() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4717);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_15iqh9z3n1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.attachments",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4717,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_15iqh9z3n1(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4717);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4718);LOGGER.log("TEST CASE: attachments", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4719);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4720);LOGGER.log("Inital empty attachment list.", LogLevel.DEBUG);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4721);assertEquals(0, mail.getAttachmentList().size());

        __CLR4_4_13kz3kzldd9g14q.R.inc(4722);mail.addAttachment(DIRECTORY + "/Attachment.pdf");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4723);assertEquals(1, mail.getAttachmentList().size());

        __CLR4_4_13kz3kzldd9g14q.R.inc(4724);mail.addAttachment(DIRECTORY + "/TestFile");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4725);assertEquals(2, mail.getAttachmentList().size());

        __CLR4_4_13kz3kzldd9g14q.R.inc(4726);LOGGER.log("Clear attachment list.", LogLevel.DEBUG);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4727);mail.clearAttachments();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4728);assertEquals(0, mail.getAttachmentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void failAddEmptyAttachment() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4729);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1ycg08c3nd();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.failAddEmptyAttachment",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4729,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1ycg08c3nd(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4729);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4730);LOGGER.log("TEST CASE: failAddEmptyAttachment", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4731);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4732);assertFalse(mail.addAttachment(DIRECTORY + "/empty.attachment"));
        __CLR4_4_13kz3kzldd9g14q.R.inc(4733);assertEquals(0, mail.getAttachmentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void failAddNotExistingAttachment() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4734);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1uxtee33ni();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.failAddNotExistingAttachment",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4734,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1uxtee33ni(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4734);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4735);LOGGER.log("TEST CASE: failAddNotExistingAttachment", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4736);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4737);assertFalse(mail.addAttachment(DIRECTORY + "/FileNotExist.pdf"));
        __CLR4_4_13kz3kzldd9g14q.R.inc(4738);assertEquals(0, mail.getAttachmentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void attachmentSize() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4739);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19te83v3nn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.attachmentSize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4739,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19te83v3nn(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4739);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4740);LOGGER.log("TEST CASE: attachmentSize", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4741);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4742);assertEquals(-1, mail.getAttachmentSize());
        __CLR4_4_13kz3kzldd9g14q.R.inc(4743);mail.setAttachmentSize(100);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4744);assertEquals(100, mail.getAttachmentSize());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void addAttachmentLimitSize() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4745);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hn9t413nt();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.addAttachmentLimitSize",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4745,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hn9t413nt(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4745);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4746);LOGGER.log("TEST CASE: addAttachmentLimitSize", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4747);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4748);mail.setAttachmentSize(100);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4749);assertFalse(mail.addAttachment(DIRECTORY + "/Attachment.pdf"));
        __CLR4_4_13kz3kzldd9g14q.R.inc(4750);assertTrue(mail.addAttachment(DIRECTORY + "/TestFile"));
        __CLR4_4_13kz3kzldd9g14q.R.inc(4751);assertEquals(1, mail.getAttachmentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}

    @Test
    void addAttachmentList() {__CLR4_4_13kz3kzldd9g14q.R.globalSliceStart(getClass().getName(),4752);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_160un4n3o0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13kz3kzldd9g14q.R.rethrow($CLV_t2$);}finally{__CLR4_4_13kz3kzldd9g14q.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.MailTest.addAttachmentList",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4752,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_160un4n3o0(){try{__CLR4_4_13kz3kzldd9g14q.R.inc(4752);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4753);LOGGER.log("TEST CASE: addAttachmentList", LogLevel.DEBUG);

        __CLR4_4_13kz3kzldd9g14q.R.inc(4754);List<String> attachments = new ArrayList<>();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4755);attachments.add(DIRECTORY + "/Attachment.pdf");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4756);attachments.add(DIRECTORY + "/TestFile");
        __CLR4_4_13kz3kzldd9g14q.R.inc(4757);Mail mail = new Mail();
        __CLR4_4_13kz3kzldd9g14q.R.inc(4758);mail.addAttachmentList(attachments);
        __CLR4_4_13kz3kzldd9g14q.R.inc(4759);assertEquals(2, mail.getAttachmentList().size());
    }finally{__CLR4_4_13kz3kzldd9g14q.R.flushNeeded();}}
}
