/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import static com.google.code.beanmatchers.BeanMatchers.*;
import com.icegreen.greenmail.util.DummySSLSocketFactory;
import com.icegreen.greenmail.util.GreenMail;
import com.icegreen.greenmail.util.ServerSetupTest;
import java.security.Security;
import java.util.Map;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.business.MailClient;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.Mail;
import org.europa.together.utils.Constraints;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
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
public class JakartaMailClientTest {static class __CLR4_4_12gb2gbl9ujsben{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,3307,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(JakartaMailClientTest.class);

    private static final String DIRECTORY
            = Constraints.SYSTEM_APP_DIR + "/target/test-classes/";
    private static final String SQL_FILE
            = "org/europa/together/sql/email-config-test.sql";
    private static final String FLUSH_TABLE
            = "TRUNCATE TABLE " + ConfigurationDO.TABLE_NAME + ";";

    @Autowired
    private MailClient mailClient;

    private static GreenMail SMTP_SERVER;
    private static DatabaseActions jdbcActions = new JdbcActions();

    //<editor-fold defaultstate="collapsed" desc="Test Preparation">
    @BeforeAll
    static void setUp() {try{__CLR4_4_12gb2gbl9ujsben.R.inc(3179);
        //SMTP Test Server
        __CLR4_4_12gb2gbl9ujsben.R.inc(3180);Security.setProperty("ssl.SocketFactory.provider", DummySSLSocketFactory.class.getName());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3181);SMTP_SERVER = new GreenMail(ServerSetupTest.SMTPS);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3182);SMTP_SERVER.start();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3183);SMTP_SERVER.setUser("john.doe@localhost", "JohnDoe", "s3cr3t");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3184);Assumptions.assumeTrue(SMTP_SERVER.getSmtps().isRunning());
        //DBMS
        __CLR4_4_12gb2gbl9ujsben.R.inc(3185);Assumptions.assumeTrue(jdbcActions.connect("test"));

        __CLR4_4_12gb2gbl9ujsben.R.inc(3186);LOGGER.log("### TEST SUITE INICIATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @AfterAll
    static void tearDown() {try{__CLR4_4_12gb2gbl9ujsben.R.inc(3187);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3188);try {
            __CLR4_4_12gb2gbl9ujsben.R.inc(3189);SMTP_SERVER.stop();
            __CLR4_4_12gb2gbl9ujsben.R.inc(3190);jdbcActions.executeQuery(FLUSH_TABLE);

        } catch (Exception ex) {
            __CLR4_4_12gb2gbl9ujsben.R.inc(3191);LOGGER.catchException(ex);
        }
        __CLR4_4_12gb2gbl9ujsben.R.inc(3192);LOGGER.log("### TEST SUITE TERMINATED.\n", LogLevel.TRACE);
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @BeforeEach
    void testCaseInitialization() {try{__CLR4_4_12gb2gbl9ujsben.R.inc(3193);
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @AfterEach
    void testCaseTermination() {try{__CLR4_4_12gb2gbl9ujsben.R.inc(3194);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3195);LOGGER.log("TEST CASE TERMINATED.", LogLevel.TRACE);
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}
    //</editor-fold>

    @Test
    void constructor() {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3196);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1fhz08x2gs();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.constructor",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3196,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1fhz08x2gs(){try{__CLR4_4_12gb2gbl9ujsben.R.inc(3196);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3197);LOGGER.log("TEST CASE: constructor", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3198);assertThat(JakartaMailClient.class, hasValidBeanConstructor());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void initialConfiguration() {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3199);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hve6zr2gv();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.initialConfiguration",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3199,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hve6zr2gv(){try{__CLR4_4_12gb2gbl9ujsben.R.inc(3199);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3200);LOGGER.log("TEST CASE: initialConfiguration", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3201);MailClient client = new JakartaMailClient();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3202);assertEquals(-1, client.getBulkMailLimiter());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3203);assertEquals(-1, client.getWaitTime());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3204);assertEquals(10, client.getDebugActiveConfiguration().size());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3205);assertEquals("mailer.host", client.getDebugActiveConfiguration().get("mailer.host"));
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void cleanConfiguration() {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3206);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_13y5qs42h2();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.cleanConfiguration",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3206,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_13y5qs42h2(){try{__CLR4_4_12gb2gbl9ujsben.R.inc(3206);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3207);LOGGER.log("TEST CASE: cleanConfiguration", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3208);MailClient client = new JakartaMailClient();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3209);client.clearConfiguration();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3210);assertEquals(0, client.getDebugActiveConfiguration().size());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void loadConfigurationFromClasspath() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3211);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1w4cmae2h7();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.loadConfigurationFromClasspath",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3211,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1w4cmae2h7() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3211);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3212);LOGGER.log("TEST CASE: loadConfigurationFromClasspath", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3213);mailClient.loadConfigurationFromProperties("org/europa/together/properties/mail-test-classpath.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3214);assertEquals("localhost", mailClient.getDebugActiveConfiguration().get("mailer.host"));
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void loadConfigurationFromFileSystem() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3215);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1m7kb642hb();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.loadConfigurationFromFileSystem",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3215,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1m7kb642hb() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3215);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3216);LOGGER.log("TEST CASE: loadConfigurationFromFileSystem", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3217);mailClient.loadConfigurationFromProperties(DIRECTORY
                + "/org/europa/together/properties/mail-test-filesystem.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3218);assertEquals("www.sample.com", mailClient.getDebugActiveConfiguration().get("mailer.host"));
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void loadConfigurationFromDatabase() {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3219);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tkniyk2hf();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.loadConfigurationFromDatabase",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3219,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tkniyk2hf(){try{__CLR4_4_12gb2gbl9ujsben.R.inc(3219);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3220);LOGGER.log("TEST CASE: loadConfigurationFromDatabase", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3221);jdbcActions.executeSqlFromClasspath(SQL_FILE);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3222);assertTrue(mailClient.loadConfigurationFromDatabase());

        __CLR4_4_12gb2gbl9ujsben.R.inc(3223);assertEquals("smtp.sample.org", mailClient.getDebugActiveConfiguration().get("mailer.host"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3224);assertEquals("465", mailClient.getDebugActiveConfiguration().get("mailer.port"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3225);assertEquals("send.from@mail.me", mailClient.getDebugActiveConfiguration().get("mailer.sender"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3226);assertEquals("JohnDoe", mailClient.getDebugActiveConfiguration().get("mailer.user"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3227);assertEquals("s3cr3t", mailClient.getDebugActiveConfiguration().get("mailer.password"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3228);assertEquals("true", mailClient.getDebugActiveConfiguration().get("mailer.ssl"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3229);assertEquals("true", mailClient.getDebugActiveConfiguration().get("mailer.tls"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3230);assertEquals("false", mailClient.getDebugActiveConfiguration().get("mailer.debug"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3231);assertEquals("1", mailClient.getDebugActiveConfiguration().get("mailer.count"));
        __CLR4_4_12gb2gbl9ujsben.R.inc(3232);assertEquals("0", mailClient.getDebugActiveConfiguration().get("mailer.wait"));
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void tryLoadConfigEntryNotExist() {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3233);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1dxioxy2ht();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.tryLoadConfigEntryNotExist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3233,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1dxioxy2ht(){try{__CLR4_4_12gb2gbl9ujsben.R.inc(3233);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3234);LOGGER.log("TEST CASE: tryLoadConfigEntryNotExist", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3235);jdbcActions.executeSqlFromClasspath(SQL_FILE);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3236);assertTrue(mailClient.loadConfigurationFromDatabase());

        __CLR4_4_12gb2gbl9ujsben.R.inc(3237);assertNull(mailClient.getDebugActiveConfiguration().get("entry.do.not.exist"));
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void failLoadConfigurationFromDatabase() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3238);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1cpdl362hy();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.failLoadConfigurationFromDatabase",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3238,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1cpdl362hy() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3238);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3239);LOGGER.log("TEST CASE: failLoadConfigurationFromDatabase", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3240);jdbcActions.executeQuery(FLUSH_TABLE);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3241);assertFalse(mailClient.loadConfigurationFromDatabase());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void failLoadConfigurationFromPropertyFile() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3242);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1r2cjhw2i2();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.failLoadConfigurationFromPropertyFile",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3242,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1r2cjhw2i2() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3242);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3243);LOGGER.log("TEST CASE: failLoadConfigurationFromPropertyFile", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3244);assertThrows(Exception.class, () -> {
            __CLR4_4_12gb2gbl9ujsben.R.inc(3245);mailClient.loadConfigurationFromProperties(DIRECTORY + "/not-exist.properties");
        });
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void connectSMTPServer() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3246);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1eeuqgm2i6();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.connectSMTPServer",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3246,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1eeuqgm2i6() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3246);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3247);LOGGER.log("TEST CASE: connectSMTPServer", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3248);mailClient.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3249);Map<String, String> conf = mailClient.getDebugActiveConfiguration();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3250);assertEquals("3465", conf.get("mailer.port"));

        __CLR4_4_12gb2gbl9ujsben.R.inc(3251);Session session = mailClient.getSession();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3252);assertNotNull(session);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3253);assertEquals("127.0.0.1", session.getProperty("mail.smtp.host"));
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void failConnetSMTPServer() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3254);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1u432552ie();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.failConnetSMTPServer",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3254,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1u432552ie() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3254);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3255);LOGGER.log("TEST CASE: failConnectSMTPServer", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3256);mailClient.clearConfiguration();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3257);assertThrows(Exception.class, () -> {
            __CLR4_4_12gb2gbl9ujsben.R.inc(3258);mailClient.getSession();
        });
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void composeHtmlMail() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3259);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1c6ng572ij();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.composeHtmlMail",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3259,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1c6ng572ij() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3259);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3260);LOGGER.log("TEST CASE: composeHtmlMail", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3261);Mail mail = new Mail();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3262);mail.setMimeTypeToHTML();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3263);mail.setSubject("TESTMAIL");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3264);mail.setMessage("<h1>TEST</h1><br/><p>This ist the testmail content.</p>");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3265);mail.addRecipent("otto@sample.org");

        __CLR4_4_12gb2gbl9ujsben.R.inc(3266);mailClient.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3267);mailClient.composeMail(mail);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3268);MimeMessage message = mailClient.getMimeMessage();

        __CLR4_4_12gb2gbl9ujsben.R.inc(3269);assertEquals("text/plain", message.getContentType());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3270);assertEquals("TESTMAIL", message.getSubject());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3271);assertEquals("noreply@sample.org", message.getFrom()[0].toString());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3272);assertEquals(new InternetAddress("noreply@sample.org"), message.getSender());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void composeTextMail() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3273);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1m5p45f2ix();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.composeTextMail",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3273,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1m5p45f2ix() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3273);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3274);LOGGER.log("TEST CASE: composeTextMail", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3275);Mail mail = new Mail();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3276);mail.setSubject("TESTMAIL");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3277);mail.setMessage("This ist the testmail content.");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3278);mail.addRecipent("otto@sample.org");

        __CLR4_4_12gb2gbl9ujsben.R.inc(3279);mailClient.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3280);mailClient.composeMail(mail);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3281);MimeMessage message = mailClient.getMimeMessage();

        __CLR4_4_12gb2gbl9ujsben.R.inc(3282);assertEquals("text/plain", message.getContentType());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3283);assertEquals("TESTMAIL", message.getSubject());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3284);assertEquals("noreply@sample.org", message.getFrom()[0].toString());
        __CLR4_4_12gb2gbl9ujsben.R.inc(3285);assertEquals(new InternetAddress("noreply@sample.org"), message.getSender());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void composeTextMailWithAttachment() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3286);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1tc0p8m2ja();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.composeTextMailWithAttachment",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3286,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1tc0p8m2ja() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3286);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3287);LOGGER.log("TEST CASE: composeTextMailWithAttachment", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3288);Mail mail = new Mail();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3289);mail.setSubject("TESTMAIL");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3290);mail.setMessage("This ist the testmail content.");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3291);mail.addRecipent("otto@sample.org");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3292);mail.addAttachment(DIRECTORY + "/Attachment.pdf");

        __CLR4_4_12gb2gbl9ujsben.R.inc(3293);mailClient.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3294);mailClient.composeMail(mail);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3295);MimeMessage message = mailClient.getMimeMessage();

        __CLR4_4_12gb2gbl9ujsben.R.inc(3296);assertEquals("text/plain", message.getContentType());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}

    @Test
    void testGetMailObject() throws Exception {__CLR4_4_12gb2gbl9ujsben.R.globalSliceStart(getClass().getName(),3297);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1kfian52jl();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_12gb2gbl9ujsben.R.rethrow($CLV_t2$);}finally{__CLR4_4_12gb2gbl9ujsben.R.globalSliceEnd(getClass().getName(),"org.europa.together.application.JakartaMailClientTest.testGetMailObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),3297,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1kfian52jl() throws Exception{try{__CLR4_4_12gb2gbl9ujsben.R.inc(3297);
        __CLR4_4_12gb2gbl9ujsben.R.inc(3298);LOGGER.log("TEST CASE: getMailObject", LogLevel.DEBUG);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3299);Mail mail = new Mail();
        __CLR4_4_12gb2gbl9ujsben.R.inc(3300);mail.setSubject("TESTMAIL");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3301);mail.setMessage("This ist the testmail content.");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3302);mail.addRecipent("otto@sample.org");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3303);mail.addAttachment(DIRECTORY + "/Attachment.pdf");

        __CLR4_4_12gb2gbl9ujsben.R.inc(3304);mailClient.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");
        __CLR4_4_12gb2gbl9ujsben.R.inc(3305);mailClient.composeMail(mail);

        __CLR4_4_12gb2gbl9ujsben.R.inc(3306);assertEquals(mail, mailClient.getMailObject());
    }finally{__CLR4_4_12gb2gbl9ujsben.R.flushNeeded();}}
}
