/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import com.tngtech.jgiven.Stage;
import java.util.Map;
import jakarta.mail.Address;
import jakarta.mail.internet.MimeMessage;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.MailClient;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * JGiven PostConditions for MailService Test Scenarios.
 */
@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class MailServiceOutcome extends Stage<MailServiceOutcome> {public static class __CLR4_4_145c45cldd9g16f{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,5404,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final org.europa.together.business.Logger LOGGER
            = new LogbackLogger(MailServiceOutcome.class);

    @Autowired
    private MailClient mailer;

    public MailServiceOutcome email_is_arrived(MimeMessage msg) {try{__CLR4_4_145c45cldd9g16f.R.inc(5376);

        __CLR4_4_145c45cldd9g16f.R.inc(5377);try {
            __CLR4_4_145c45cldd9g16f.R.inc(5378);Address adr = msg.getAllRecipients()[0];

            __CLR4_4_145c45cldd9g16f.R.inc(5379);assertEquals("JGiven Test E-Mail", msg.getSubject());
            __CLR4_4_145c45cldd9g16f.R.inc(5380);assertEquals("noreply@sample.org", msg.getSender().toString());
            __CLR4_4_145c45cldd9g16f.R.inc(5381);assertEquals("otto@sample.org", adr.toString());
            __CLR4_4_145c45cldd9g16f.R.inc(5382);assertNotNull(msg.getSize());

        } catch (Exception ex) {
            __CLR4_4_145c45cldd9g16f.R.inc(5383);LOGGER.catchException(ex);
        }
        __CLR4_4_145c45cldd9g16f.R.inc(5384);return self();
    }finally{__CLR4_4_145c45cldd9g16f.R.flushNeeded();}}

    public MailServiceOutcome mass_emails_are_arrived(MimeMessage[] msg) {try{__CLR4_4_145c45cldd9g16f.R.inc(5385);
        __CLR4_4_145c45cldd9g16f.R.inc(5386);try {
            __CLR4_4_145c45cldd9g16f.R.inc(5387);assertEquals(10, msg.length);

        } catch (Exception ex) {
            __CLR4_4_145c45cldd9g16f.R.inc(5388);LOGGER.catchException(ex);
        }
        __CLR4_4_145c45cldd9g16f.R.inc(5389);return self();
    }finally{__CLR4_4_145c45cldd9g16f.R.flushNeeded();}}

    public MailServiceOutcome configuration_is_changed() {try{__CLR4_4_145c45cldd9g16f.R.inc(5390);
        __CLR4_4_145c45cldd9g16f.R.inc(5391);try {
            __CLR4_4_145c45cldd9g16f.R.inc(5392);assertTrue(mailer.loadConfigurationFromDatabase());
            __CLR4_4_145c45cldd9g16f.R.inc(5393);assertEquals(10, mailer.getDebugActiveConfiguration().size());
            __CLR4_4_145c45cldd9g16f.R.inc(5394);assertEquals("SMTPS.localhost:5432", mailer.getDebugActiveConfiguration().get("mailer.host"));
        } catch (Exception ex) {
            __CLR4_4_145c45cldd9g16f.R.inc(5395);LOGGER.catchException(ex);
        }
        __CLR4_4_145c45cldd9g16f.R.inc(5396);return self();
    }finally{__CLR4_4_145c45cldd9g16f.R.flushNeeded();}}

    public MailServiceOutcome db_service_configuration_is_accessible() {try{__CLR4_4_145c45cldd9g16f.R.inc(5397);

        __CLR4_4_145c45cldd9g16f.R.inc(5398);try {
            __CLR4_4_145c45cldd9g16f.R.inc(5399);MailClientService service = new MailClientService();
            __CLR4_4_145c45cldd9g16f.R.inc(5400);Map<String, String> config = service.loadConfiguration();
            // expected: <smtp.gmail.com> but was: <127.0.0.1>
            __CLR4_4_145c45cldd9g16f.R.inc(5401);assertEquals("smtp.gmail.com", config.get("mailer.host"));
        } catch (Exception ex) {
            __CLR4_4_145c45cldd9g16f.R.inc(5402);LOGGER.catchException(ex);
        }

        __CLR4_4_145c45cldd9g16f.R.inc(5403);return self();
    }finally{__CLR4_4_145c45cldd9g16f.R.flushNeeded();}}
}
