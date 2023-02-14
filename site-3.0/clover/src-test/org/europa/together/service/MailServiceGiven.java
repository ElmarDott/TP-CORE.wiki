/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import com.tngtech.jgiven.Stage;
import jakarta.mail.internet.MimeMessage;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.business.MailClient;
import static org.europa.together.service.MailClientScenarioIT.CONNECTION;
import static org.europa.together.service.MailClientScenarioIT.SMTP_SERVER;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * JGiven PreConditions for MailService Test Scenarios.
 */
@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class MailServiceGiven extends Stage<MailServiceGiven> {public static class __CLR4_4_1449449ldd9g16d{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5376,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(MailServiceGiven.class);

    @Autowired
    private MailClient mailer;

    public MailServiceGiven service_has_database_connection() {try{__CLR4_4_1449449ldd9g16d.R.inc(5337);
        __CLR4_4_1449449ldd9g16d.R.inc(5338);try {
            __CLR4_4_1449449ldd9g16d.R.inc(5339);assertTrue(CONNECTION.connect("test"));
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5340);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5341);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}

    public MailServiceGiven email_get_configuration(MailClient client) {try{__CLR4_4_1449449ldd9g16d.R.inc(5342);
        __CLR4_4_1449449ldd9g16d.R.inc(5343);try {
            __CLR4_4_1449449ldd9g16d.R.inc(5344);assertEquals(10, client.getDebugActiveConfiguration().size());
            __CLR4_4_1449449ldd9g16d.R.inc(5345);assertEquals("127.0.0.1", client.getDebugActiveConfiguration().get("mailer.host"));
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5346);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5347);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}

    public MailServiceGiven smpt_server_is_available() {try{__CLR4_4_1449449ldd9g16d.R.inc(5348);
        __CLR4_4_1449449ldd9g16d.R.inc(5349);try {
            __CLR4_4_1449449ldd9g16d.R.inc(5350);assertTrue(SMTP_SERVER.getSmtps().isRunning());
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5351);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5352);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}

    public MailServiceGiven email_has_recipient(MailClient client) {try{__CLR4_4_1449449ldd9g16d.R.inc(5353);
        __CLR4_4_1449449ldd9g16d.R.inc(5354);try {
            __CLR4_4_1449449ldd9g16d.R.inc(5355);assertEquals(1, client.getMailObject().getRecipentList().size());
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5356);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5357);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}

    public MailServiceGiven email_has_recipients(MailClient client) {try{__CLR4_4_1449449ldd9g16d.R.inc(5358);
        __CLR4_4_1449449ldd9g16d.R.inc(5359);try {
            __CLR4_4_1449449ldd9g16d.R.inc(5360);assertEquals(10, client.getMailObject().getRecipentList().size());
            __CLR4_4_1449449ldd9g16d.R.inc(5361);assertEquals("3", client.getDebugActiveConfiguration().get("mailer.count"));
            __CLR4_4_1449449ldd9g16d.R.inc(5362);assertEquals("2", client.getDebugActiveConfiguration().get("mailer.wait"));
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5363);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5364);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}

    public MailServiceGiven email_contains_attachment(MailClient client) {try{__CLR4_4_1449449ldd9g16d.R.inc(5365);
        __CLR4_4_1449449ldd9g16d.R.inc(5366);try {
            __CLR4_4_1449449ldd9g16d.R.inc(5367);assertEquals(1, client.getMailObject().getAttachmentList().size());
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5368);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5369);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}

    public MailServiceGiven email_is_composed(MailClient client) {try{__CLR4_4_1449449ldd9g16d.R.inc(5370);
        __CLR4_4_1449449ldd9g16d.R.inc(5371);try {

            __CLR4_4_1449449ldd9g16d.R.inc(5372);MimeMessage message = client.getMimeMessage();
            __CLR4_4_1449449ldd9g16d.R.inc(5373);assertNotNull(message);
        } catch (Exception ex) {
            __CLR4_4_1449449ldd9g16d.R.inc(5374);LOGGER.catchException(ex);
        }
        __CLR4_4_1449449ldd9g16d.R.inc(5375);return self();
    }finally{__CLR4_4_1449449ldd9g16d.R.flushNeeded();}}
}
