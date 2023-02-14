/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.IOException;
import java.net.ConnectException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.dbcp2.BasicDataSource;
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.business.CryptoTools;
import org.europa.together.business.FeatureFlags;
import org.europa.together.business.Logger;
import org.europa.together.business.PropertyReader;
import org.europa.together.domain.ConfigurationDO;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.LogLevel;
import org.europa.together.exceptions.MisconfigurationException;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.StringUtils;
import org.ff4j.FF4j;
import org.ff4j.audit.repository.JdbcEventRepository;
import org.ff4j.core.Feature;
import org.ff4j.property.store.JdbcPropertyStore;
import org.ff4j.store.JdbcFeatureStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * Implementation of feature toggels.
 */
@Repository
public class FeatureFlagsFF4j implements FeatureFlags {public static class __CLR4_4_12g2gldd9g0om{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,158,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 13L;
    private static final Logger LOGGER = new LogbackLogger(FeatureFlagsFF4j.class);

    @Autowired
    private ConfigurationDAO configurationDAO;
    @Autowired
    private CryptoTools cryptoTools;
    @Autowired
    private PropertyReader reader;

    private FF4j ff4j;
    private Map<String, String> configuration;

    /**
     * Constructor.
     */
    public FeatureFlagsFF4j() {try{__CLR4_4_12g2gldd9g0om.R.inc(88);
        __CLR4_4_12g2gldd9g0om.R.inc(89);LOGGER.log("instance class", LogLevel.INFO);
        __CLR4_4_12g2gldd9g0om.R.inc(90);configuration = new HashMap<>();
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public FF4j getFeatureStore(final String propertyFile)
            throws IOException, ConnectException, MisconfigurationException {try{__CLR4_4_12g2gldd9g0om.R.inc(91);
        __CLR4_4_12g2gldd9g0om.R.inc(92);loadConfigurationFromDatabase();
        __CLR4_4_12g2gldd9g0om.R.inc(93);if ((((Boolean.parseBoolean(configuration.get("ff.activation")))&&(__CLR4_4_12g2gldd9g0om.R.iget(94)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(95)==0&false))) {{
            __CLR4_4_12g2gldd9g0om.R.inc(96);reader.appendPropertiesFromClasspath(propertyFile);
            __CLR4_4_12g2gldd9g0om.R.inc(97);BasicDataSource cpds = new BasicDataSource();
            __CLR4_4_12g2gldd9g0om.R.inc(98);cpds.setDriverClassName(reader.getPropertyAsString("jdbc.driverClassName"));
            __CLR4_4_12g2gldd9g0om.R.inc(99);cpds.setUrl(reader.getPropertyAsString("jdbc.url"));
            __CLR4_4_12g2gldd9g0om.R.inc(100);cpds.setUsername(reader.getPropertyAsString("jdbc.user"));
            __CLR4_4_12g2gldd9g0om.R.inc(101);cpds.setPassword(reader.getPropertyAsString("jdbc.password"));

            __CLR4_4_12g2gldd9g0om.R.inc(102);ff4j = new FF4j();
            __CLR4_4_12g2gldd9g0om.R.inc(103);ff4j.setFeatureStore(new JdbcFeatureStore(cpds));
            __CLR4_4_12g2gldd9g0om.R.inc(104);ff4j.setPropertiesStore(new JdbcPropertyStore(cpds));
            __CLR4_4_12g2gldd9g0om.R.inc(105);ff4j.setEventRepository(new JdbcEventRepository(cpds));
            __CLR4_4_12g2gldd9g0om.R.inc(106);ff4j.audit(Boolean.parseBoolean(configuration.get("ff.audit")));
            __CLR4_4_12g2gldd9g0om.R.inc(107);ff4j.autoCreate(Boolean.parseBoolean(configuration.get("ff.autocreate")));
        } }else {{
            __CLR4_4_12g2gldd9g0om.R.inc(108);String message = "Feature Flags are deactivated by database configuration";
            __CLR4_4_12g2gldd9g0om.R.inc(109);throw new MisconfigurationException(message);
        }
        }__CLR4_4_12g2gldd9g0om.R.inc(110);return ff4j.audit();
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public boolean check(final String featureId) {try{__CLR4_4_12g2gldd9g0om.R.inc(111);
        __CLR4_4_12g2gldd9g0om.R.inc(112);return ff4j.check(featureId);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public void activateFeature(final String featureId) {try{__CLR4_4_12g2gldd9g0om.R.inc(113);
        __CLR4_4_12g2gldd9g0om.R.inc(114);ff4j.enable(featureId);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public void deactivateFeature(final String featureId) {try{__CLR4_4_12g2gldd9g0om.R.inc(115);
        __CLR4_4_12g2gldd9g0om.R.inc(116);ff4j.disable(featureId);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public void addFeature(final Feature feature) {try{__CLR4_4_12g2gldd9g0om.R.inc(117);
        __CLR4_4_12g2gldd9g0om.R.inc(118);ff4j.createFeature(feature);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public Feature getFeature(final String featureId) {try{__CLR4_4_12g2gldd9g0om.R.inc(119);
        __CLR4_4_12g2gldd9g0om.R.inc(120);return ff4j.getFeature(featureId);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public void updateFeature(final Feature feature) {try{__CLR4_4_12g2gldd9g0om.R.inc(121);
        __CLR4_4_12g2gldd9g0om.R.inc(122);if ((((ff4j.exist(feature.getUid()))&&(__CLR4_4_12g2gldd9g0om.R.iget(123)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(124)==0&false))) {{
            __CLR4_4_12g2gldd9g0om.R.inc(125);ff4j.delete(feature.getUid());
        }
        }__CLR4_4_12g2gldd9g0om.R.inc(126);ff4j.createFeature(feature);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public void removeFeature(final String featureId) {try{__CLR4_4_12g2gldd9g0om.R.inc(127);
        __CLR4_4_12g2gldd9g0om.R.inc(128);ff4j.delete(featureId);
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    @Override
    public Map<String, Feature> listAllFeatures() {try{__CLR4_4_12g2gldd9g0om.R.inc(129);
        __CLR4_4_12g2gldd9g0om.R.inc(130);return ff4j.getFeatures();
    }finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}

    private void loadConfigurationFromDatabase() throws ConnectException {try{__CLR4_4_12g2gldd9g0om.R.inc(131);
        __CLR4_4_12g2gldd9g0om.R.inc(132);LOGGER.log("Load all configuration sets of: " + CONFIG_SET
                + " - Version: " + CONFIG_VERSION
                + " - Module: " + Constraints.MODULE_NAME, LogLevel.DEBUG);
        __CLR4_4_12g2gldd9g0om.R.inc(133);List<ConfigurationDO> configurationEntries
                = configurationDAO.getAllConfigurationSetEntries(Constraints.MODULE_NAME,
                        CONFIG_VERSION, CONFIG_SET);
        __CLR4_4_12g2gldd9g0om.R.inc(134);if ((((!configurationEntries.isEmpty())&&(__CLR4_4_12g2gldd9g0om.R.iget(135)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(136)==0&false))) {{
            __CLR4_4_12g2gldd9g0om.R.inc(137);LOGGER.log("Size of config SET: " + configurationEntries.size(), LogLevel.DEBUG);
            __CLR4_4_12g2gldd9g0om.R.inc(138);for (ConfigurationDO entry : configurationEntries) {{
                __CLR4_4_12g2gldd9g0om.R.inc(139);String value;
                __CLR4_4_12g2gldd9g0om.R.inc(140);if ((((StringUtils.isEmpty(entry.getValue()))&&(__CLR4_4_12g2gldd9g0om.R.iget(141)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(142)==0&false))) {{
                    __CLR4_4_12g2gldd9g0om.R.inc(143);value = entry.getDefaultValue();
                } }else {{
                    __CLR4_4_12g2gldd9g0om.R.inc(144);value = entry.getValue();
                }
                }__CLR4_4_12g2gldd9g0om.R.inc(145);if ((((entry.getKey()
                        .equals(cryptoTools.calculateHash("ff.activation",
                                HashAlgorithm.SHA256)))&&(__CLR4_4_12g2gldd9g0om.R.iget(146)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(147)==0&false))) {{
                    __CLR4_4_12g2gldd9g0om.R.inc(148);this.configuration.put("ff.activation", value);
                } }else {__CLR4_4_12g2gldd9g0om.R.inc(149);if ((((entry.getKey()
                        .equals(cryptoTools.calculateHash("ff.audit",
                                HashAlgorithm.SHA256)))&&(__CLR4_4_12g2gldd9g0om.R.iget(150)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(151)==0&false))) {{
                    __CLR4_4_12g2gldd9g0om.R.inc(152);this.configuration.put("ff.audit", value);
                } }else {__CLR4_4_12g2gldd9g0om.R.inc(153);if ((((entry.getKey()
                        .equals(cryptoTools.calculateHash("ff.autocreate",
                                HashAlgorithm.SHA256)))&&(__CLR4_4_12g2gldd9g0om.R.iget(154)!=0|true))||(__CLR4_4_12g2gldd9g0om.R.iget(155)==0&false))) {{
                    __CLR4_4_12g2gldd9g0om.R.inc(156);this.configuration.put("ff.autocreate", value);
                }
            }}}}
        }} }else {{
            __CLR4_4_12g2gldd9g0om.R.inc(157);throw new ConnectException("Feature Flags can't access the configuration.");
        }
    }}finally{__CLR4_4_12g2gldd9g0om.R.flushNeeded();}}
}
