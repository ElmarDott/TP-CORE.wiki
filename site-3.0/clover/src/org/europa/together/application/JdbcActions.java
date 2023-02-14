/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.beans.PropertyVetoException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.dbcp2.BasicDataSource;
import org.europa.together.business.DatabaseActions;
import org.europa.together.business.Logger;
import org.europa.together.business.PropertyReader;
import org.europa.together.domain.JdbcConnection;
import org.europa.together.domain.LogLevel;
import org.europa.together.exceptions.MisconfigurationException;
import org.europa.together.exceptions.TimeOutException;
import org.europa.together.utils.StringUtils;
import org.europa.together.utils.Validator;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Repository;

/**
 * Implementation of Database JDBC Actions.
 */
@Repository
public class JdbcActions implements DatabaseActions {public static class __CLR4_4_1irirldd9g0rd{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,775,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 8L;
    private static final Logger LOGGER = new LogbackLogger(JdbcActions.class);

    private final String jdbcProperties = "org/europa/together/configuration/jdbc.properties";
    private Connection jdbcConnection = null;
    private Statement statement = null;
    private DatabaseMetaData metadata;
    private String connectionUrl;
    private String driverClass;
    private String pwd;
    private String user;

    /**
     * Constructor.
     */
    public JdbcActions() {try{__CLR4_4_1irirldd9g0rd.R.inc(675);
        __CLR4_4_1irirldd9g0rd.R.inc(676);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    @Override
    public boolean connect(final String propertyFile) {try{__CLR4_4_1irirldd9g0rd.R.inc(677);
        __CLR4_4_1irirldd9g0rd.R.inc(678);boolean connected = true;
        __CLR4_4_1irirldd9g0rd.R.inc(679);try {
            __CLR4_4_1irirldd9g0rd.R.inc(680);fetchProperties(propertyFile);
            __CLR4_4_1irirldd9g0rd.R.inc(681);establishPooledConnection();
        } catch (Exception ex) {
            __CLR4_4_1irirldd9g0rd.R.inc(682);connected = false;
            __CLR4_4_1irirldd9g0rd.R.inc(683);LOGGER.log("Connection failed!", LogLevel.WARN);
            __CLR4_4_1irirldd9g0rd.R.inc(684);LOGGER.catchException(ex);
        }
        __CLR4_4_1irirldd9g0rd.R.inc(685);return connected;
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    @Override
    public boolean executeSqlFromClasspath(final String sqlFile) {try{__CLR4_4_1irirldd9g0rd.R.inc(686);
        __CLR4_4_1irirldd9g0rd.R.inc(687);boolean success = true;
        __CLR4_4_1irirldd9g0rd.R.inc(688);BufferedReader reader = null;
        __CLR4_4_1irirldd9g0rd.R.inc(689);StringBuilder sql = new StringBuilder();
        __CLR4_4_1irirldd9g0rd.R.inc(690);ApplicationContext context = new ClassPathXmlApplicationContext();
        __CLR4_4_1irirldd9g0rd.R.inc(691);try {
            __CLR4_4_1irirldd9g0rd.R.inc(692);reader = new BufferedReader(
                    new InputStreamReader(
                            context.getResource(sqlFile).getInputStream(), "UTF8")
            );
            __CLR4_4_1irirldd9g0rd.R.inc(693);String line;
            __CLR4_4_1irirldd9g0rd.R.inc(694);while ((line = reader.readLine()) != null) {{
                __CLR4_4_1irirldd9g0rd.R.inc(697);if ((((!line.startsWith("--"))&&(__CLR4_4_1irirldd9g0rd.R.iget(698)!=0|true))||(__CLR4_4_1irirldd9g0rd.R.iget(699)==0&false))) {{
                    __CLR4_4_1irirldd9g0rd.R.inc(700);sql.append(line);
                }
            }}
            }__CLR4_4_1irirldd9g0rd.R.inc(701);this.executeQuery(sql.toString());
            __CLR4_4_1irirldd9g0rd.R.inc(702);reader.close();
        } catch (Exception ex) {
            __CLR4_4_1irirldd9g0rd.R.inc(703);success = false;
            __CLR4_4_1irirldd9g0rd.R.inc(704);LOGGER.catchException(ex);
        }
        __CLR4_4_1irirldd9g0rd.R.inc(705);LOGGER.log("File (" + sqlFile + "): " + sql.toString(), LogLevel.DEBUG);
        __CLR4_4_1irirldd9g0rd.R.inc(706);return success;
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    @Override
    public ResultSet executeQuery(final String sql)
            throws SQLException {try{__CLR4_4_1irirldd9g0rd.R.inc(707);
        __CLR4_4_1irirldd9g0rd.R.inc(708);ResultSet resultSet = null;
        __CLR4_4_1irirldd9g0rd.R.inc(709);if ((((jdbcConnection != null)&&(__CLR4_4_1irirldd9g0rd.R.iget(710)!=0|true))||(__CLR4_4_1irirldd9g0rd.R.iget(711)==0&false))) {{
            __CLR4_4_1irirldd9g0rd.R.inc(712);statement = jdbcConnection.createStatement();
            __CLR4_4_1irirldd9g0rd.R.inc(713);statement.execute(sql);
            __CLR4_4_1irirldd9g0rd.R.inc(714);resultSet = statement.getResultSet();
        } }else {{
            __CLR4_4_1irirldd9g0rd.R.inc(715);LOGGER.log("No JDBC Connection established.", LogLevel.ERROR);
        }
        }__CLR4_4_1irirldd9g0rd.R.inc(716);return resultSet;
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    @Override
    public int countResultSets(final ResultSet results)
            throws SQLException {try{__CLR4_4_1irirldd9g0rd.R.inc(717);
        __CLR4_4_1irirldd9g0rd.R.inc(718);int count = 0;
        __CLR4_4_1irirldd9g0rd.R.inc(719);while ((((results.next())&&(__CLR4_4_1irirldd9g0rd.R.iget(720)!=0|true))||(__CLR4_4_1irirldd9g0rd.R.iget(721)==0&false))) {{
            __CLR4_4_1irirldd9g0rd.R.inc(722);count++;
        }
        }__CLR4_4_1irirldd9g0rd.R.inc(723);return count;
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    @Override
    public JdbcConnection getJdbcMetaData()
            throws SQLException {try{__CLR4_4_1irirldd9g0rd.R.inc(724);
        __CLR4_4_1irirldd9g0rd.R.inc(725);Map<String, String> properties = new HashMap<>();
        __CLR4_4_1irirldd9g0rd.R.inc(726);metadata = jdbcConnection.getMetaData();
        __CLR4_4_1irirldd9g0rd.R.inc(727);String url = metadata.getURL();
        __CLR4_4_1irirldd9g0rd.R.inc(728);properties.put("metaJdbcVersion",
                metadata.getJDBCMajorVersion() + "." + metadata.getJDBCMinorVersion());
        __CLR4_4_1irirldd9g0rd.R.inc(729);properties.put("metaJdbcDriverName",
                metadata.getDriverName());
        __CLR4_4_1irirldd9g0rd.R.inc(730);properties.put("metaJdbcDriverVersion",
                metadata.getDriverVersion());
        __CLR4_4_1irirldd9g0rd.R.inc(731);properties.put("metaDbmsName",
                metadata.getDatabaseProductName());
        __CLR4_4_1irirldd9g0rd.R.inc(732);properties.put("metaDbmsVersion",
                metadata.getDatabaseProductVersion());
        __CLR4_4_1irirldd9g0rd.R.inc(733);properties.put("metaUser",
                metadata.getUserName());
        __CLR4_4_1irirldd9g0rd.R.inc(734);properties.put("metaCatalog",
                metadata.getConnection().getCatalog());
        __CLR4_4_1irirldd9g0rd.R.inc(735);properties.put("metaUrl", url);
        __CLR4_4_1irirldd9g0rd.R.inc(736);String[] result = grabIpAndPort(url).split(":");
        __CLR4_4_1irirldd9g0rd.R.inc(737);String ip = result[0];
        __CLR4_4_1irirldd9g0rd.R.inc(738);String port = result[1];
        __CLR4_4_1irirldd9g0rd.R.inc(739);properties.put("metaIP", ip);
        __CLR4_4_1irirldd9g0rd.R.inc(740);properties.put("metaPort", port);
        __CLR4_4_1irirldd9g0rd.R.inc(741);return new JdbcConnection(properties);
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    //  ----------------------------------------------------------------------------
    private String grabIpAndPort(final String connectionUrl) {try{__CLR4_4_1irirldd9g0rd.R.inc(742);
        __CLR4_4_1irirldd9g0rd.R.inc(743);LOGGER.log("Grab IP4 Adress an Port from connection string.", LogLevel.DEBUG);
        __CLR4_4_1irirldd9g0rd.R.inc(744);Pattern pattern = Pattern.compile(Validator.IP4_ADDRESS);
        __CLR4_4_1irirldd9g0rd.R.inc(745);Matcher matcher = pattern.matcher(connectionUrl);
        __CLR4_4_1irirldd9g0rd.R.inc(746);LOGGER.log("RegEx match found: " + matcher.find()
                + " GroupCount: " + matcher.groupCount(), LogLevel.DEBUG);
        __CLR4_4_1irirldd9g0rd.R.inc(747);String result = matcher.group(0);
        __CLR4_4_1irirldd9g0rd.R.inc(748);LOGGER.log("Result: " + result + " - Search: " + connectionUrl, LogLevel.DEBUG);
        __CLR4_4_1irirldd9g0rd.R.inc(749);return result;
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    private void establishPooledConnection()
            throws TimeOutException, ClassNotFoundException, PropertyVetoException, SQLException {try{__CLR4_4_1irirldd9g0rd.R.inc(750);
        __CLR4_4_1irirldd9g0rd.R.inc(751);LOGGER.log("Try to establish connection.", LogLevel.DEBUG);
        __CLR4_4_1irirldd9g0rd.R.inc(752);Class.forName(driverClass);
        __CLR4_4_1irirldd9g0rd.R.inc(753);BasicDataSource cpds = new BasicDataSource();
        __CLR4_4_1irirldd9g0rd.R.inc(754);cpds.setDriverClassName(driverClass);
        __CLR4_4_1irirldd9g0rd.R.inc(755);cpds.setUrl(connectionUrl);
        __CLR4_4_1irirldd9g0rd.R.inc(756);cpds.setUsername(user);
        __CLR4_4_1irirldd9g0rd.R.inc(757);cpds.setPassword(pwd);
        __CLR4_4_1irirldd9g0rd.R.inc(758);this.jdbcConnection = cpds.getConnection();
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}

    private void fetchProperties(final String propertyFile) throws IOException {try{__CLR4_4_1irirldd9g0rd.R.inc(759);
        __CLR4_4_1irirldd9g0rd.R.inc(760);String properties = propertyFile;
        __CLR4_4_1irirldd9g0rd.R.inc(761);PropertyReader reader = new PropertyFileReader();
        __CLR4_4_1irirldd9g0rd.R.inc(762);if ((((StringUtils.isEmpty(properties) || propertyFile.equals("test"))&&(__CLR4_4_1irirldd9g0rd.R.iget(763)!=0|true))||(__CLR4_4_1irirldd9g0rd.R.iget(764)==0&false))) {{
            __CLR4_4_1irirldd9g0rd.R.inc(765);LOGGER.log("Append (test) properties: " + jdbcProperties, LogLevel.DEBUG);
            __CLR4_4_1irirldd9g0rd.R.inc(766);reader.appendPropertiesFromClasspath(jdbcProperties);
        } }else {{
            __CLR4_4_1irirldd9g0rd.R.inc(767);LOGGER.log("Append properties from: " + propertyFile, LogLevel.DEBUG);
            __CLR4_4_1irirldd9g0rd.R.inc(768);reader.appendPropertiesFromFile(propertyFile);
        }
        }__CLR4_4_1irirldd9g0rd.R.inc(769);try {
            __CLR4_4_1irirldd9g0rd.R.inc(770);this.driverClass = reader.getPropertyAsString("jdbc.driverClassName");
            __CLR4_4_1irirldd9g0rd.R.inc(771);this.user = reader.getPropertyAsString("jdbc.user");
            __CLR4_4_1irirldd9g0rd.R.inc(772);this.pwd = reader.getPropertyAsString("jdbc.password");
            __CLR4_4_1irirldd9g0rd.R.inc(773);this.connectionUrl = reader.getPropertyAsString("jdbc.url");
        } catch (MisconfigurationException ex) {
            __CLR4_4_1irirldd9g0rd.R.inc(774);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1irirldd9g0rd.R.flushNeeded();}}
}
