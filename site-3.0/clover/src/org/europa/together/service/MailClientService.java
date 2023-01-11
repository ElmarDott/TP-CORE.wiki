/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jakarta.mail.Address;
import jakarta.mail.Transport;
import org.apiguardian.api.API;
import static org.apiguardian.api.API.Status.STABLE;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.business.Logger;
import org.europa.together.business.MailClient;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import org.europa.together.business.CryptoTools;
import org.europa.together.domain.Mail;
import org.europa.together.exceptions.DAOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service implementation for the JakartaMailClient.
 *
 * @author elmar.dott@gmail.com
 * @version 1.0
 * @since 1.0
 */
@API(status = STABLE, since = "1.0")
@Service
public final class MailClientService {public static class __CLR4_4_11n61n6l9ujsbb9{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,2195,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 206L;
    private static final Logger LOGGER = new LogbackLogger(MailClientService.class);
    private String configurationFile = null;

    @Autowired
    private CryptoTools cryptoTools;
    @Autowired
    private ConfigurationDAO configurationDAO;
    @Autowired
    private MailClient mailClient;

    /**
     * Constructor.
     */
    @API(status = STABLE, since = "1.0")
    public MailClientService() {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2130);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2131);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}

    /**
     * Allows to update the database configuration for the MailClient by a map
     * of configuration entries.<br>
     * <li>mailer.host
     * <li>mailer.port
     * <li>mailer.sender
     * <li>mailer.user
     * <li>mailer.password
     * <li>mailer.ssl
     * <li>mailer.tls
     * <li>mailer.debug
     * <li>mailer.count
     * <li>mailer.wait
     *
     * @param configurationList as Map
     * @return configuration as Map
     */
    @API(status = STABLE, since = "3.0")
    public Map<String, String> updateDatabaseConfiguration(
            final Map<String, String> configurationList)
            throws DAOException {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2132);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2133);List<ConfigurationDO> configurationEntries
                = configurationDAO.getAllConfigurationSetEntries(
                        Constraints.MODULE_NAME, MailClient.CONFIG_VERSION, MailClient.CONFIG_SET);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2134);for (ConfigurationDO configEntry : configurationEntries) {{

            __CLR4_4_11n61n6l9ujsbb9.R.inc(2135);for (Map.Entry<String, String> entry : configurationList.entrySet()) {{
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2136);if ((((configEntry.getKey().equals(
                        cryptoTools.calculateHash(entry.getKey(), HashAlgorithm.SHA256)))&&(__CLR4_4_11n61n6l9ujsbb9.R.iget(2137)!=0|true))||(__CLR4_4_11n61n6l9ujsbb9.R.iget(2138)==0&false))) {{
                    __CLR4_4_11n61n6l9ujsbb9.R.inc(2139);configEntry.setValue(entry.getValue());
                    __CLR4_4_11n61n6l9ujsbb9.R.inc(2140);configurationDAO.update(configEntry.getUuid(), configEntry);
                }
            }}
        }}
        }__CLR4_4_11n61n6l9ujsbb9.R.inc(2141);mailClient.clearConfiguration();
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2142);mailClient.loadConfigurationFromDatabase();
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2143);return mailClient.getDebugActiveConfiguration();
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}

    /**
     * Allows to update the property configuration file for the MailClient by a
     * map of configuration entries.<br>
     * <li>mailer.host
     * <li>mailer.port
     * <li>mailer.sender
     * <li>mailer.user
     * <li>mailer.password
     * <li>mailer.ssl
     * <li>mailer.tls
     * <li>mailer.debug
     * <li>mailer.count
     * <li>mailer.wait
     *
     * @param content as String
     * @param resource as String
     * @return configuration as Map
     * @throws java.io.IOException
     */
    @API(status = STABLE, since = "3.0")
    public Map<String, String> updatePropertyConfiguration(
            final String content, final String resource)
            throws IOException {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2144);
        //write updates to file
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2145);mailClient.clearConfiguration();
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2146);mailClient.loadConfigurationFromProperties(resource);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2147);return mailClient.getDebugActiveConfiguration();
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}

    /**
     * Get the active configuration for the e-mail service and return the result
     * as Map.
     *
     * @return mailConfiguration as Map
     */
    @API(status = STABLE, since = "3.0")
    public Map<String, String> loadConfiguration() {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2148);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2149);return mailClient.getDebugActiveConfiguration();
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}

    /**
     * Set the path to the external configuration property file. If this file is
     * set the configuration is tried to fetch from this file. If this action is
     * failed for some reason, the configuration will loaded from the database.
     *
     * @param resource as String
     */
    @API(status = STABLE, since = "3.0")
    public void setExternalConfigurationFile(final String resource) {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2150);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2151);this.configurationFile = resource;
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}

    /**
     * Send an composed (single) e-mail which is configured in a Mail data
     * class. An e-mail can be configured as followed:  <br>
     * <code>
     *  Mail mail = new Mail();
     *  mail.setSubject(subject);
     *  mail.setMessage(content);
     *  mail.addRecipent(mailAdress);
     * </code> <br>
     * In the case there are more recipients configured the mail will be only
     * send to the first entry.
     *
     * @param mail as MailClient
     */
    @API(status = STABLE, since = "1.0")
    public void sendEmail(final Mail mail) {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2152);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2153);try {
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2154);if ((((this.configurationFile != null)&&(__CLR4_4_11n61n6l9ujsbb9.R.iget(2155)!=0|true))||(__CLR4_4_11n61n6l9ujsbb9.R.iget(2156)==0&false))) {{
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2157);mailClient.loadConfigurationFromProperties(configurationFile);
            } }else {{
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2158);mailClient.loadConfigurationFromDatabase();
            }
            }__CLR4_4_11n61n6l9ujsbb9.R.inc(2159);mailClient.composeMail(mail);
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2160);Address[] address = new Address[1];
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2161);address[0] = (Address) mail.getRecipentList().get(0);

            __CLR4_4_11n61n6l9ujsbb9.R.inc(2162);Transport postman = mailClient.getSession().getTransport();
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2163);postman.connect();
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2164);postman.sendMessage(mailClient.getMimeMessage(), address);
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2165);postman.close();
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2166);LOGGER.log("E-Mail should send.", LogLevel.TRACE);
        } catch (Exception ex) {
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2167);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}

    /**
     * Send a bulk of composed mails to a configured list of recipients. The
     * bulk mail supports a special feature, to interrupt the sending after an
     * defined amount of mails fo a configured time (milliseconds) until the
     * next bulk can be send. After the termination the method return th count
     * of the send mails. This two parameters are also part of thw whole
     * configuration and will not set seperatly.
     * <li><b>wait time:</b> default = -1 (unlimited)</li>
     * <li><b>bulk mail limiter:</b> default = -1 (unlimited)</li>
     *
     * @param mail as MailClient
     * @return sendedEmails as int
     */
    @API(status = STABLE, since = "1.0")
    public int sendBulkMail(final Mail mail) {try{__CLR4_4_11n61n6l9ujsbb9.R.inc(2168);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2169);int countSendedMails = 0;
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2170);try {
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2171);if ((((this.configurationFile != null)&&(__CLR4_4_11n61n6l9ujsbb9.R.iget(2172)!=0|true))||(__CLR4_4_11n61n6l9ujsbb9.R.iget(2173)==0&false))) {{
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2174);mailClient.loadConfigurationFromProperties(configurationFile);
            } }else {{
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2175);mailClient.loadConfigurationFromDatabase();
            }
            }__CLR4_4_11n61n6l9ujsbb9.R.inc(2176);mailClient.composeMail(mail);
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2177);int maximumMailBulk = mailClient.getBulkMailLimiter();
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2178);long countWaitTime = mailClient.getWaitTime();
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2179);Transport postman = mailClient.getSession().getTransport();
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2180);postman.connect();

            __CLR4_4_11n61n6l9ujsbb9.R.inc(2181);for (Object recipient : mail.getRecipentList()) {{
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2182);Address[] address = new Address[1];
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2183);address[0] = (Address) recipient;
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2184);countSendedMails++;
                //after x mails wait for n seconds
                __CLR4_4_11n61n6l9ujsbb9.R.inc(2185);if ((((countSendedMails % maximumMailBulk == 0)&&(__CLR4_4_11n61n6l9ujsbb9.R.iget(2186)!=0|true))||(__CLR4_4_11n61n6l9ujsbb9.R.iget(2187)==0&false))) {{
                    __CLR4_4_11n61n6l9ujsbb9.R.inc(2188);TimeUnit.SECONDS.sleep(countWaitTime);

                    __CLR4_4_11n61n6l9ujsbb9.R.inc(2189);LOGGER.log("Timer wait for " + countWaitTime + " seconds.",
                            LogLevel.DEBUG);
                }
                }__CLR4_4_11n61n6l9ujsbb9.R.inc(2190);Transport.send(mailClient.getMimeMessage(), address);
            }
            }__CLR4_4_11n61n6l9ujsbb9.R.inc(2191);postman.close();

        } catch (Exception ex) {
            __CLR4_4_11n61n6l9ujsbb9.R.inc(2192);LOGGER.catchException(ex);
        }
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2193);LOGGER.log(countSendedMails + " E-Mails should sended", LogLevel.DEBUG);
        __CLR4_4_11n61n6l9ujsbb9.R.inc(2194);return countSendedMails;
    }finally{__CLR4_4_11n61n6l9ujsbb9.R.flushNeeded();}}
}
