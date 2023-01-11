/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.ParameterExpression;
import javax.persistence.criteria.Root;
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.business.CryptoTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.JpaPagination;
import org.europa.together.domain.LogLevel;
import org.europa.together.exceptions.DAOException;
import org.europa.together.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of the ConfigurationDAO.
 */
@Repository
@Transactional
public class ConfigurationHbmDAO extends GenericHbmDAO<ConfigurationDO, String>
        implements ConfigurationDAO {public static class __CLR4_4_100l9ujsb3c{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,88,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 5L;
    private static final Logger LOGGER = new LogbackLogger(ConfigurationHbmDAO.class);

    @Autowired
    private CryptoTools cryptoTools;

    /**
     * Constructor.
     */
    public ConfigurationHbmDAO() {
        super();__CLR4_4_100l9ujsb3c.R.inc(1);try{__CLR4_4_100l9ujsb3c.R.inc(0);
        __CLR4_4_100l9ujsb3c.R.inc(2);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    public void updateConfigurationEntries(final List<ConfigurationDO> configuration)
            throws DAOException {try{__CLR4_4_100l9ujsb3c.R.inc(3);
        __CLR4_4_100l9ujsb3c.R.inc(4);try {
            __CLR4_4_100l9ujsb3c.R.inc(5);for (ConfigurationDO entry : configuration) {{
                __CLR4_4_100l9ujsb3c.R.inc(6);this.update(entry.getUuid(), entry);
            }
        }} catch (DAOException ex) {
            __CLR4_4_100l9ujsb3c.R.inc(7);LOGGER.catchException(ex);
            __CLR4_4_100l9ujsb3c.R.inc(8);throw new DAOException("EntityNotFound: " + ex.getMessage());
        }
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public ConfigurationDO getConfigurationByKey(final String key,
            final String module, final String version) {try{__CLR4_4_100l9ujsb3c.R.inc(9);
        __CLR4_4_100l9ujsb3c.R.inc(10);ConfigurationDO entry;
        __CLR4_4_100l9ujsb3c.R.inc(11);String hash = cryptoTools.calculateHash(key, HashAlgorithm.SHA256);
        __CLR4_4_100l9ujsb3c.R.inc(12);CriteriaBuilder builder = mainEntityManagerFactory.getCriteriaBuilder();
        __CLR4_4_100l9ujsb3c.R.inc(13);CriteriaQuery<ConfigurationDO> query = builder.createQuery(ConfigurationDO.class);
        // create Criteria
        __CLR4_4_100l9ujsb3c.R.inc(14);Root<ConfigurationDO> root = query.from(ConfigurationDO.class);
        //Criteria SQL Parameters
        __CLR4_4_100l9ujsb3c.R.inc(15);ParameterExpression<String> paramKey = builder.parameter(String.class);
        __CLR4_4_100l9ujsb3c.R.inc(16);ParameterExpression<String> paramModulName = builder.parameter(String.class);
        __CLR4_4_100l9ujsb3c.R.inc(17);ParameterExpression<String> paramVersion = builder.parameter(String.class);
        //Prevent SQL Injections
        __CLR4_4_100l9ujsb3c.R.inc(18);query.where(builder.equal(root.get("key"), paramKey),
                builder.equal(root.get("modulName"), paramModulName),
                builder.equal(root.get("version"), paramVersion));
        __CLR4_4_100l9ujsb3c.R.inc(19);query.orderBy(builder.asc(root.get("uuid")));
        // wire queries together with parameters
        __CLR4_4_100l9ujsb3c.R.inc(20);TypedQuery<ConfigurationDO> result = mainEntityManagerFactory.createQuery(query);
        __CLR4_4_100l9ujsb3c.R.inc(21);result.setParameter(paramKey, hash);
        __CLR4_4_100l9ujsb3c.R.inc(22);result.setParameter(paramModulName, module);
        __CLR4_4_100l9ujsb3c.R.inc(23);result.setParameter(paramVersion, version);

        __CLR4_4_100l9ujsb3c.R.inc(24);entry = result.getSingleResult();
        __CLR4_4_100l9ujsb3c.R.inc(25);LOGGER.log("getValueByKey() : " + entry.toString(), LogLevel.DEBUG);
        __CLR4_4_100l9ujsb3c.R.inc(26);return entry;
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public List<ConfigurationDO> getAllConfigurationSetEntries(final String module,
            final String version, final String configSet) {try{__CLR4_4_100l9ujsb3c.R.inc(27);
        __CLR4_4_100l9ujsb3c.R.inc(28);List<ConfigurationDO> result = new ArrayList<>();
        __CLR4_4_100l9ujsb3c.R.inc(29);Map<String, String> filter = new HashMap<>();
        __CLR4_4_100l9ujsb3c.R.inc(30);filter.put("modulName", module);
        __CLR4_4_100l9ujsb3c.R.inc(31);filter.put("version", version);
        __CLR4_4_100l9ujsb3c.R.inc(32);filter.put("configurationSet", configSet);

        __CLR4_4_100l9ujsb3c.R.inc(33);JpaPagination pagination = new JpaPagination("uuid");
        __CLR4_4_100l9ujsb3c.R.inc(34);pagination.setFilterStringCriteria(filter);
        __CLR4_4_100l9ujsb3c.R.inc(35);result.addAll(listAllElements(pagination));
        __CLR4_4_100l9ujsb3c.R.inc(36);return result;
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public List<ConfigurationDO> getAllModuleEntries(final String module) {try{__CLR4_4_100l9ujsb3c.R.inc(37);
        __CLR4_4_100l9ujsb3c.R.inc(38);List<ConfigurationDO> result = new ArrayList<>();
        __CLR4_4_100l9ujsb3c.R.inc(39);Map<String, String> filter = new HashMap<>();
        __CLR4_4_100l9ujsb3c.R.inc(40);filter.put("modulName", module);

        __CLR4_4_100l9ujsb3c.R.inc(41);JpaPagination pagination = new JpaPagination("uuid");
        __CLR4_4_100l9ujsb3c.R.inc(42);pagination.setFilterStringCriteria(filter);
        __CLR4_4_100l9ujsb3c.R.inc(43);pagination.setAdditionalOrdering("version");
        __CLR4_4_100l9ujsb3c.R.inc(44);result.addAll(listAllElements(pagination));
        __CLR4_4_100l9ujsb3c.R.inc(45);return result;
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public List<ConfigurationDO> getAllDeprecatedEntries() {try{__CLR4_4_100l9ujsb3c.R.inc(46);
        __CLR4_4_100l9ujsb3c.R.inc(47);List<ConfigurationDO> result = new ArrayList<>();
        __CLR4_4_100l9ujsb3c.R.inc(48);Map<String, Boolean> filter = new HashMap<>();
        __CLR4_4_100l9ujsb3c.R.inc(49);filter.put("deprecated", Boolean.TRUE);

        __CLR4_4_100l9ujsb3c.R.inc(50);JpaPagination pagination = new JpaPagination("uuid");
        __CLR4_4_100l9ujsb3c.R.inc(51);pagination.setFilterBooleanCriteria(filter);
        __CLR4_4_100l9ujsb3c.R.inc(52);pagination.setAdditionalOrdering("version");
        __CLR4_4_100l9ujsb3c.R.inc(53);result.addAll(listAllElements(pagination));
        __CLR4_4_100l9ujsb3c.R.inc(54);return result;
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public List<ConfigurationDO> getHistoryOfAEntry(final String module,
            final String key, final String configSet) {try{__CLR4_4_100l9ujsb3c.R.inc(55);
        __CLR4_4_100l9ujsb3c.R.inc(56);List<ConfigurationDO> result = new ArrayList<>();
        __CLR4_4_100l9ujsb3c.R.inc(57);String hash = cryptoTools.calculateHash(key, HashAlgorithm.SHA256);
        __CLR4_4_100l9ujsb3c.R.inc(58);Map<String, String> filter = new HashMap<>();
        __CLR4_4_100l9ujsb3c.R.inc(59);filter.put("key", hash);
        __CLR4_4_100l9ujsb3c.R.inc(60);filter.put("modulName", module);
        __CLR4_4_100l9ujsb3c.R.inc(61);filter.put("configurationSet", configSet);

        __CLR4_4_100l9ujsb3c.R.inc(62);JpaPagination pagination = new JpaPagination("uuid");
        __CLR4_4_100l9ujsb3c.R.inc(63);pagination.setFilterStringCriteria(filter);
        __CLR4_4_100l9ujsb3c.R.inc(64);pagination.setAdditionalOrdering("version");
        __CLR4_4_100l9ujsb3c.R.inc(65);result.addAll(listAllElements(pagination));
        __CLR4_4_100l9ujsb3c.R.inc(66);return result;
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public String getValueByKey(final String key, final String module, final String version) {try{__CLR4_4_100l9ujsb3c.R.inc(67);
        __CLR4_4_100l9ujsb3c.R.inc(68);String value = "";
        __CLR4_4_100l9ujsb3c.R.inc(69);LOGGER.log("Module: " + module + " :: Version: " + version + " :: Key: " + key,
                LogLevel.DEBUG);
        __CLR4_4_100l9ujsb3c.R.inc(70);ConfigurationDO entry = getConfigurationByKey(key, module, version);
        __CLR4_4_100l9ujsb3c.R.inc(71);value = entry.getValue();
        __CLR4_4_100l9ujsb3c.R.inc(72);if ((((StringUtils.isEmpty(value))&&(__CLR4_4_100l9ujsb3c.R.iget(73)!=0|true))||(__CLR4_4_100l9ujsb3c.R.iget(74)==0&false))) {{
            __CLR4_4_100l9ujsb3c.R.inc(75);value = entry.getDefaultValue();
            __CLR4_4_100l9ujsb3c.R.inc(76);LOGGER.log("getValueByKey() returns the defaultValue " + value, LogLevel.DEBUG);
        }
        }__CLR4_4_100l9ujsb3c.R.inc(77);return value;
    }finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}

    @Override
    public void restoreKeyToDefault(final ConfigurationDO entry)
            throws DAOException {try{__CLR4_4_100l9ujsb3c.R.inc(78);
        __CLR4_4_100l9ujsb3c.R.inc(79);ConfigurationDO change = this.find(entry.getUuid());
        __CLR4_4_100l9ujsb3c.R.inc(80);if ((((change != null)&&(__CLR4_4_100l9ujsb3c.R.iget(81)!=0|true))||(__CLR4_4_100l9ujsb3c.R.iget(82)==0&false))) {{
            __CLR4_4_100l9ujsb3c.R.inc(83);change.setValue(change.getDefaultValue());
            __CLR4_4_100l9ujsb3c.R.inc(84);this.update(change.getUuid(), change);
            __CLR4_4_100l9ujsb3c.R.inc(85);LOGGER.log(change.getKey() + " reset to default.", LogLevel.DEBUG);
        } }else {{
            __CLR4_4_100l9ujsb3c.R.inc(86);LOGGER.log("EntityNotFound " + entry.toString(), LogLevel.WARN);
            __CLR4_4_100l9ujsb3c.R.inc(87);throw new DAOException("EntityNotFound: " + entry.toString());
        }
    }}finally{__CLR4_4_100l9ujsb3c.R.flushNeeded();}}
}
