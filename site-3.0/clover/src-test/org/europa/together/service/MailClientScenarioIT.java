/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import com.icegreen.greenmail.util.DummySSLSocketFactory;
import com.icegreen.greenmail.util.GreenMail;
import com.icegreen.greenmail.util.ServerSetupTest;
import com.tngtech.jgiven.junit5.ScenarioTest;
import jakarta.mail.internet.MimeMessage;
import java.security.Security;
import java.util.HashMap;
import java.util.Map;
import org.europa.together.application.JdbcActions;
import org.europa.together.application.LogbackLogger;
import org.europa.together.application.JakartaMailClient;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.business.MailClient;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.Mail;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.StringUtils;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class MailClientScenarioIT extends
        ScenarioTest<MailServiceGiven, MailServiceAction, MailServiceOutcome> {public static class __CLR4_4_1418418l9ujsbjk{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,5315,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(MailClientScenarioIT.class);
    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes";
    private static final String SQL_FILE
            = "org/europa/together/sql/email-config-test.sql";

    public static DatabaseActions CONNECTION = new JdbcActions();
    public static GreenMail SMTP_SERVER = null;

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5228);
        __CLR4_4_1418418l9ujsbjk.R.inc(5229);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
        __CLR4_4_1418418l9ujsbjk.R.inc(5230);boolean check = true;

        __CLR4_4_1418418l9ujsbjk.R.inc(5231);boolean socket = CONNECTION.connect("test");
        __CLR4_4_1418418l9ujsbjk.R.inc(5232);if ((((!socket)&&(__CLR4_4_1418418l9ujsbjk.R.iget(5233)!=0|true))||(__CLR4_4_1418418l9ujsbjk.R.iget(5234)==0&false))) {{
            __CLR4_4_1418418l9ujsbjk.R.inc(5235);check = false;
        }

        }__CLR4_4_1418418l9ujsbjk.R.inc(5236);LOGGER.log("Assumption terminated. TestSuite execution: " + check, LogLevel.TRACE);
        __CLR4_4_1418418l9ujsbjk.R.inc(5237);Assumptions.assumeTrue(check);

        //DBMS Table setup
        __CLR4_4_1418418l9ujsbjk.R.inc(5238);CONNECTION.executeSqlFromClasspath(SQL_FILE);

        //SMTP Test Server
        __CLR4_4_1418418l9ujsbjk.R.inc(5239);Security.setProperty("ssl.SocketFactory.provider", DummySSLSocketFactory.class.getName());
        __CLR4_4_1418418l9ujsbjk.R.inc(5240);SMTP_SERVER = new GreenMail(ServerSetupTest.SMTPS);
        __CLR4_4_1418418l9ujsbjk.R.inc(5241);SMTP_SERVER.start();
        __CLR4_4_1418418l9ujsbjk.R.inc(5242);SMTP_SERVER.setUser("john.doe@localhost", "JohnDoe", "s3cr3t");
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5243);
        __CLR4_4_1418418l9ujsbjk.R.inc(5244);try {
            __CLR4_4_1418418l9ujsbjk.R.inc(5245);SMTP_SERVER.stop();
            __CLR4_4_1418418l9ujsbjk.R.inc(5246);CONNECTION.executeQuery("TRUNCATE TABLE app_config;");

            __CLR4_4_1418418l9ujsbjk.R.inc(5247);LOGGER.log("TEST SUITE TERMINATED.", LogLevel.TRACE);

        } catch (Exception ex) {
            __CLR4_4_1418418l9ujsbjk.R.inc(5248);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5249);
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5250);
        __CLR4_4_1418418l9ujsbjk.R.inc(5251);try {
            __CLR4_4_1418418l9ujsbjk.R.inc(5252);MimeMessage[] messages = SMTP_SERVER.getReceivedMessages();
            __CLR4_4_1418418l9ujsbjk.R.inc(5253);if ((((messages.length > 0)&&(__CLR4_4_1418418l9ujsbjk.R.iget(5254)!=0|true))||(__CLR4_4_1418418l9ujsbjk.R.iget(5255)==0&false))) {{
                __CLR4_4_1418418l9ujsbjk.R.inc(5256);SMTP_SERVER.purgeEmailFromAllMailboxes();
                __CLR4_4_1418418l9ujsbjk.R.inc(5257);LOGGER.log("Mailboxes deleted.", LogLevel.TRACE);
            }
        }} catch (Exception ex) {
            __CLR4_4_1418418l9ujsbjk.R.inc(5258);LOGGER.catchException(ex);
        }
        __CLR4_4_1418418l9ujsbjk.R.inc(5259);LOGGER.log("TEST CASE TERMINATED. \n", LogLevel.TRACE);
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void testConstructor() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5260);
        __CLR4_4_1418418l9ujsbjk.R.inc(5261);assertThat(MailClientService.class, hasValidBeanConstructor());
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @Test
    void scenario_sendBulkMail() throws Exception {try{__CLR4_4_1418418l9ujsbjk.R.inc(5262);
        __CLR4_4_1418418l9ujsbjk.R.inc(5263);LOGGER.log("Scenario A: Bulk Mail", LogLevel.DEBUG);

        __CLR4_4_1418418l9ujsbjk.R.inc(5264);Mail mail = new Mail();
        __CLR4_4_1418418l9ujsbjk.R.inc(5265);mail.setSubject("JGiven Test E-Mail");
        __CLR4_4_1418418l9ujsbjk.R.inc(5266);mail.setMessage(StringUtils.generateLoremIpsum(0));
        __CLR4_4_1418418l9ujsbjk.R.inc(5267);mail.addRecipent("recipient_01@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5268);mail.addRecipent("recipient_02@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5269);mail.addRecipent("recipient_03@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5270);mail.addRecipent("recipient_04@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5271);mail.addRecipent("recipient_05@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5272);mail.addRecipent("recipient_06@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5273);mail.addRecipent("recipient_07@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5274);mail.addRecipent("recipient_08@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5275);mail.addRecipent("recipient_09@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5276);mail.addRecipent("recipient_10@sample.org");
        __CLR4_4_1418418l9ujsbjk.R.inc(5277);mail.addAttachment(DIRECTORY + "/Attachment.pdf");

        __CLR4_4_1418418l9ujsbjk.R.inc(5278);try {
            //COMPOSE MAIL
            __CLR4_4_1418418l9ujsbjk.R.inc(5279);MailClient client = new JakartaMailClient();
            __CLR4_4_1418418l9ujsbjk.R.inc(5280);client.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");

            // PreCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5281);given().email_get_configuration(client)
                    .and().smpt_server_is_available()
                    .and().email_has_recipients(client)
                    .and().email_contains_attachment(client)
                    .and().email_is_composed(client);

            // Invariant
            __CLR4_4_1418418l9ujsbjk.R.inc(5282);when().send_bulk_email(mail);

            //PostCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5283);then().mass_emails_are_arrived(SMTP_SERVER.getReceivedMessages());

        } catch (Exception ex) {
            __CLR4_4_1418418l9ujsbjk.R.inc(5284);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @Test
    void scenario_sendSingleEmail() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5285);
        __CLR4_4_1418418l9ujsbjk.R.inc(5286);LOGGER.log("Scenario B: Single Mail", LogLevel.DEBUG);

        __CLR4_4_1418418l9ujsbjk.R.inc(5287);try {
            //COMPOSE MAIL
            __CLR4_4_1418418l9ujsbjk.R.inc(5288);Mail mail = new Mail();
            __CLR4_4_1418418l9ujsbjk.R.inc(5289);mail.setSubject("JGiven Test E-Mail");
            __CLR4_4_1418418l9ujsbjk.R.inc(5290);mail.setMessage(StringUtils.generateLoremIpsum(0));
            __CLR4_4_1418418l9ujsbjk.R.inc(5291);mail.addRecipent("otto@sample.org");
            __CLR4_4_1418418l9ujsbjk.R.inc(5292);mail.addAttachment(DIRECTORY + "/Attachment.pdf");

            __CLR4_4_1418418l9ujsbjk.R.inc(5293);MailClient client = new JakartaMailClient();
            __CLR4_4_1418418l9ujsbjk.R.inc(5294);client.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");

            // PreCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5295);given().email_get_configuration(client)
                    .and().smpt_server_is_available()
                    .and().email_has_recipient(client)
                    .and().email_contains_attachment(client)
                    .and().email_is_composed(client);

            // Invariant
            __CLR4_4_1418418l9ujsbjk.R.inc(5296);when().send_email(mail);

            //PostCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5297);then().email_is_arrived(SMTP_SERVER.getReceivedMessages()[0]);

        } catch (Exception ex) {
            __CLR4_4_1418418l9ujsbjk.R.inc(5298);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @Test
    void scenario_updateDatabaseConfiguration() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5299);
        __CLR4_4_1418418l9ujsbjk.R.inc(5300);LOGGER.log("Scenario C: Update Database Configuration", LogLevel.DEBUG);

        __CLR4_4_1418418l9ujsbjk.R.inc(5301);Map<String, String> config = new HashMap<>();
        __CLR4_4_1418418l9ujsbjk.R.inc(5302);config.put("mailer.host", "SMTPS.localhost:5432");
        __CLR4_4_1418418l9ujsbjk.R.inc(5303);try {
            // PreCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5304);given().service_has_database_connection();

            // Invariant
            __CLR4_4_1418418l9ujsbjk.R.inc(5305);when().update_email_database_config(config);

            //PostCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5306);then().configuration_is_changed();

        } catch (Exception ex) {
            __CLR4_4_1418418l9ujsbjk.R.inc(5307);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}

    @Test
    void scenario_getDbConfiguration() {try{__CLR4_4_1418418l9ujsbjk.R.inc(5308);
        __CLR4_4_1418418l9ujsbjk.R.inc(5309);LOGGER.log("Scenario D: Get Database Configuration", LogLevel.DEBUG);

        __CLR4_4_1418418l9ujsbjk.R.inc(5310);try {
            // PreCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5311);given().service_has_database_connection();

            // Invariant
            __CLR4_4_1418418l9ujsbjk.R.inc(5312);when().load_service_database_configuration();

            //PostCondition
            __CLR4_4_1418418l9ujsbjk.R.inc(5313);then().db_service_configuration_is_accessible();
        } catch (Exception ex) {
            __CLR4_4_1418418l9ujsbjk.R.inc(5314);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1418418l9ujsbjk.R.flushNeeded();}}
}
