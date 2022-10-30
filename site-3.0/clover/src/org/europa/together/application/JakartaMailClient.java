/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.NoSuchProviderException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import jakarta.activation.FileDataSource;
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.business.CryptoTools;
import org.europa.together.business.Logger;
import org.europa.together.business.MailClient;
import org.europa.together.business.PropertyReader;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.Mail;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * Implementation of a simple SMTP Mailer.
 */
@Repository
public class JakartaMailClient implements MailClient {public static class __CLR4_4_1ckckl9ujsb5e{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,609,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 6L;
    private static final Logger LOGGER = new LogbackLogger(JakartaMailClient.class);

    @Autowired
    private ConfigurationDAO configurationDAO;
    @Autowired
    private CryptoTools cryptoTools;
    @Autowired
    private PropertyReader propertyReader;

    private Map<String, String> configuration;
    private MimeMessage message;
    private Mail email;
    private int configMaximumMailBulk;
    private long configCountWaitTime;

    /**
     * Constructor.
     */
    public JakartaMailClient() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(452);
        __CLR4_4_1ckckl9ujsb5e.R.inc(453);initConfig();
        __CLR4_4_1ckckl9ujsb5e.R.inc(454);configMaximumMailBulk = -1;
        __CLR4_4_1ckckl9ujsb5e.R.inc(455);configCountWaitTime = -1;
        __CLR4_4_1ckckl9ujsb5e.R.inc(456);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public Map<String, String> getDebugActiveConfiguration() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(457);
        __CLR4_4_1ckckl9ujsb5e.R.inc(458);return Map.copyOf(configuration);
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public void clearConfiguration() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(459);
        __CLR4_4_1ckckl9ujsb5e.R.inc(460);configuration.clear();
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public boolean loadConfigurationFromProperties(final String resource)
            throws IOException {try{__CLR4_4_1ckckl9ujsb5e.R.inc(461);
        __CLR4_4_1ckckl9ujsb5e.R.inc(462);boolean success = true;
        __CLR4_4_1ckckl9ujsb5e.R.inc(463);Map<String, String> properties = new HashMap<>();
        __CLR4_4_1ckckl9ujsb5e.R.inc(464);try {
            __CLR4_4_1ckckl9ujsb5e.R.inc(465);propertyReader.appendPropertiesFromClasspath(resource);
            __CLR4_4_1ckckl9ujsb5e.R.inc(466);properties = propertyReader.getPropertyList();
        } catch (Exception ex) {
            __CLR4_4_1ckckl9ujsb5e.R.inc(467);success = false;
            __CLR4_4_1ckckl9ujsb5e.R.inc(468);LOGGER.catchException(ex);
        }

        __CLR4_4_1ckckl9ujsb5e.R.inc(469);try {
            __CLR4_4_1ckckl9ujsb5e.R.inc(470);propertyReader.appendPropertiesFromFile(resource);
            __CLR4_4_1ckckl9ujsb5e.R.inc(471);properties = propertyReader.getPropertyList();
        } catch (Exception ex) {
            __CLR4_4_1ckckl9ujsb5e.R.inc(472);success = false;
            __CLR4_4_1ckckl9ujsb5e.R.inc(473);LOGGER.catchException(ex);
        }

        __CLR4_4_1ckckl9ujsb5e.R.inc(474);if ((((!properties.isEmpty())&&(__CLR4_4_1ckckl9ujsb5e.R.iget(475)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(476)==0&false))) {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(477);configuration.putAll(properties);
        } }else {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(478);success = false;
            __CLR4_4_1ckckl9ujsb5e.R.inc(479);throw new IOException("Could not load " + resource + " from file system or classpath.");
        }
        }__CLR4_4_1ckckl9ujsb5e.R.inc(480);return success;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public boolean loadConfigurationFromDatabase() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(481);
        __CLR4_4_1ckckl9ujsb5e.R.inc(482);boolean success = false;
        __CLR4_4_1ckckl9ujsb5e.R.inc(483);LOGGER.log("Load all configuration sets of: " + CONFIG_SET
                + " - Version: " + CONFIG_VERSION
                + " - Module: " + Constraints.MODULE_NAME, LogLevel.DEBUG);
        __CLR4_4_1ckckl9ujsb5e.R.inc(484);List<ConfigurationDO> configurationEntries
                = configurationDAO.getAllConfigurationSetEntries(Constraints.MODULE_NAME,
                        CONFIG_VERSION, CONFIG_SET);
        __CLR4_4_1ckckl9ujsb5e.R.inc(485);LOGGER.log("Size of config SET: " + configurationEntries.size(), LogLevel.DEBUG);
        __CLR4_4_1ckckl9ujsb5e.R.inc(486);if ((((configurationEntries.size() > 0)&&(__CLR4_4_1ckckl9ujsb5e.R.iget(487)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(488)==0&false))) {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(489);processConfiguration(configurationEntries);
            __CLR4_4_1ckckl9ujsb5e.R.inc(490);success = true;
        }
        }__CLR4_4_1ckckl9ujsb5e.R.inc(491);return success;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public int getBulkMailLimiter() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(492);
        __CLR4_4_1ckckl9ujsb5e.R.inc(493);return this.configMaximumMailBulk;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public long getWaitTime() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(494);
        __CLR4_4_1ckckl9ujsb5e.R.inc(495);return this.configCountWaitTime;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public void composeMail(final Mail email)
            throws MessagingException {try{__CLR4_4_1ckckl9ujsb5e.R.inc(496);
        __CLR4_4_1ckckl9ujsb5e.R.inc(497);MimeMessage mimeMessage = null;
        __CLR4_4_1ckckl9ujsb5e.R.inc(498);LOGGER.log("Compose E-Mail", LogLevel.DEBUG);
        __CLR4_4_1ckckl9ujsb5e.R.inc(499);mimeMessage = new MimeMessage(getSession());
        //HEADER - EVENLOPE
        __CLR4_4_1ckckl9ujsb5e.R.inc(500);mimeMessage.setHeader("From: ", configuration.get("mailer.sender"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(501);mimeMessage.setHeader("Return-Path: ", configuration.get("mailer.sender"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(502);mimeMessage.setSentDate(new Date());
        __CLR4_4_1ckckl9ujsb5e.R.inc(503);mimeMessage.setSubject(email.getSubject());
        __CLR4_4_1ckckl9ujsb5e.R.inc(504);mimeMessage.setFrom(new InternetAddress(configuration.get("mailer.sender")));
        __CLR4_4_1ckckl9ujsb5e.R.inc(505);mimeMessage.setSender(new InternetAddress(configuration.get("mailer.sender")));
        // CONTENT
        __CLR4_4_1ckckl9ujsb5e.R.inc(506);MimeBodyPart bodypart = new MimeBodyPart();
        __CLR4_4_1ckckl9ujsb5e.R.inc(507);if ((((email.getMimeType().equals("html"))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(508)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(509)==0&false))) {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(510);bodypart.setContent(email.getMessage(), "text/html; charset=utf-8");
        } }else {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(511);bodypart.setText(email.getMessage(), "utf-8");
        }
        // ATTACHMENTS : http://www.jguru.com/faq/view.jsp?EID=30251
        }__CLR4_4_1ckckl9ujsb5e.R.inc(512);Multipart multipart = new MimeMultipart();
        __CLR4_4_1ckckl9ujsb5e.R.inc(513);multipart.addBodyPart(bodypart);
        __CLR4_4_1ckckl9ujsb5e.R.inc(514);if ((((!email.getAttachmentList().isEmpty())&&(__CLR4_4_1ckckl9ujsb5e.R.iget(515)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(516)==0&false))) {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(517);for (FileDataSource file : email.getAttachmentList()) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(518);DataSource source = file;
                __CLR4_4_1ckckl9ujsb5e.R.inc(519);bodypart.setDataHandler(new DataHandler(source));
                __CLR4_4_1ckckl9ujsb5e.R.inc(520);bodypart.setFileName(file.getName());
                __CLR4_4_1ckckl9ujsb5e.R.inc(521);multipart.addBodyPart(bodypart);
            }
        }}
        }__CLR4_4_1ckckl9ujsb5e.R.inc(522);mimeMessage.setContent(multipart);
        __CLR4_4_1ckckl9ujsb5e.R.inc(523);this.message = mimeMessage;
        __CLR4_4_1ckckl9ujsb5e.R.inc(524);this.email = email;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public Session getSession()
            throws NoSuchProviderException {try{__CLR4_4_1ckckl9ujsb5e.R.inc(525);
        __CLR4_4_1ckckl9ujsb5e.R.inc(526);Session connection = Session.getInstance(wireConfigurationEntries(),
                new jakarta.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(527);
                __CLR4_4_1ckckl9ujsb5e.R.inc(528);return new PasswordAuthentication(
                        configuration.get("mailer.user"),
                        configuration.get("mailer.password")
                );
            }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}
        });
        __CLR4_4_1ckckl9ujsb5e.R.inc(529);connection.setDebug(Boolean.valueOf(configuration.get("mailer.debug")));
        __CLR4_4_1ckckl9ujsb5e.R.inc(530);return connection;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public Mail getMailObject() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(531);
        __CLR4_4_1ckckl9ujsb5e.R.inc(532);return email;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    @Override
    public MimeMessage getMimeMessage() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(533);
        __CLR4_4_1ckckl9ujsb5e.R.inc(534);return message;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    private void initConfig() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(535);
        __CLR4_4_1ckckl9ujsb5e.R.inc(536);this.configuration = new HashMap<>();
        __CLR4_4_1ckckl9ujsb5e.R.inc(537);configuration.put("mailer.host", "mailer.host");
        __CLR4_4_1ckckl9ujsb5e.R.inc(538);configuration.put("mailer.port", "mailer.port");
        __CLR4_4_1ckckl9ujsb5e.R.inc(539);configuration.put("mailer.sender", "mailer.sender");
        __CLR4_4_1ckckl9ujsb5e.R.inc(540);configuration.put("mailer.user", "mailer.user");
        __CLR4_4_1ckckl9ujsb5e.R.inc(541);configuration.put("mailer.password", "mailer.password");
        __CLR4_4_1ckckl9ujsb5e.R.inc(542);configuration.put("mailer.ssl", "mailer.ssl");
        __CLR4_4_1ckckl9ujsb5e.R.inc(543);configuration.put("mailer.tls", "mailer.tls");
        __CLR4_4_1ckckl9ujsb5e.R.inc(544);configuration.put("mailer.debug", "false");
        __CLR4_4_1ckckl9ujsb5e.R.inc(545);configuration.put("mailer.count", "-1");
        __CLR4_4_1ckckl9ujsb5e.R.inc(546);configuration.put("mailer.wait", "-1");
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    private void processConfiguration(final List<ConfigurationDO> configurationEntries) {try{__CLR4_4_1ckckl9ujsb5e.R.inc(547);
        __CLR4_4_1ckckl9ujsb5e.R.inc(548);LOGGER.log("Process E-Mail Configuration  (" + configurationEntries.size() + ")",
                LogLevel.DEBUG);
        __CLR4_4_1ckckl9ujsb5e.R.inc(549);for (ConfigurationDO entry : configurationEntries) {{
            __CLR4_4_1ckckl9ujsb5e.R.inc(550);String value;
            __CLR4_4_1ckckl9ujsb5e.R.inc(551);if ((((StringUtils.isEmpty(entry.getValue()))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(552)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(553)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(554);value = entry.getDefaultValue();
            } }else {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(555);value = entry.getValue();
            }
            }__CLR4_4_1ckckl9ujsb5e.R.inc(556);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.host",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(557)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(558)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(559);configuration.replace("mailer.host", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(560);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.port",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(561)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(562)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(563);configuration.replace("mailer.port", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(564);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.sender",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(565)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(566)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(567);configuration.replace("mailer.sender", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(568);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.user",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(569)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(570)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(571);configuration.replace("mailer.user", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(572);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.password",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(573)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(574)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(575);configuration.replace("mailer.password", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(576);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.ssl",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(577)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(578)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(579);configuration.replace("mailer.ssl", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(580);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.tls",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(581)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(582)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(583);configuration.replace("mailer.tls", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(584);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.debug",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(585)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(586)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(587);configuration.replace("mailer.debug", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(588);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.count",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(589)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(590)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(591);configuration.replace("mailer.count", value);
            } }else {__CLR4_4_1ckckl9ujsb5e.R.inc(592);if ((((entry.getKey()
                    .equals(cryptoTools.calculateHash("mailer.wait",
                            HashAlgorithm.SHA256)))&&(__CLR4_4_1ckckl9ujsb5e.R.iget(593)!=0|true))||(__CLR4_4_1ckckl9ujsb5e.R.iget(594)==0&false))) {{
                __CLR4_4_1ckckl9ujsb5e.R.inc(595);configuration.replace("mailer.wait", value);
            }
        }}}}}}}}}}}
    }}finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}

    private Properties wireConfigurationEntries() {try{__CLR4_4_1ckckl9ujsb5e.R.inc(596);
        __CLR4_4_1ckckl9ujsb5e.R.inc(597);configCountWaitTime = Long.parseLong(configuration.get("mailer.wait"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(598);configMaximumMailBulk = Integer.parseInt(configuration.get("mailer.count"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(599);Properties props = new Properties();
        __CLR4_4_1ckckl9ujsb5e.R.inc(600);props.put("mail.smtp.host", configuration.get("mailer.host"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(601);props.put("mail.smtp.port", configuration.get("mailer.port"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(602);props.put("mail.smtp.auth", "true");
        __CLR4_4_1ckckl9ujsb5e.R.inc(603);props.put("mail.smtp.starttls.enable", configuration.get("mailer.tls"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(604);props.put("mail.smtp.ssl.enable", configuration.get("mailer.ssl"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(605);props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        __CLR4_4_1ckckl9ujsb5e.R.inc(606);props.put("mail.smtp.socketFactory.port", configuration.get("mailer.port"));
        __CLR4_4_1ckckl9ujsb5e.R.inc(607);props.put("mail.smtp.socketFactory.fallback", "false");
        __CLR4_4_1ckckl9ujsb5e.R.inc(608);return props;
    }finally{__CLR4_4_1ckckl9ujsb5e.R.flushNeeded();}}
}
