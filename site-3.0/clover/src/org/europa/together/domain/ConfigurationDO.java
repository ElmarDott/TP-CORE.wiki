/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.utils.StringUtils;

/**
 * Application wide configuration with key=value entries. For an easier
 * maintenance are entries with module-name, module-version and a deprecated
 * marker extended.
 */
@Entity
@Table(name = "APP_CONFIG",
        //CHECKSTYLE:OFF
        indexes = {
            @Index(columnList = "CONF_KEY", name = "configuration_key"),
            @Index(columnList = "MODUL_NAME", name = "modul_name"),
            @Index(columnList = "CONF_SET", name = "configuration_set")
        },
        //CHECKSTYLE:ON
        uniqueConstraints = {
            @UniqueConstraint(columnNames
                    = {"MODUL_NAME", "SERVICE_VERSION", "CONF_KEY"})
        }
)
public class ConfigurationDO implements Serializable {public static class __CLR4_4_11bb1bbldd9g0w0{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1784,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 102L;
    private static final Logger LOGGER = new LogbackLogger(ConfigurationDO.class);

    /**
     * The name of the used database table for this domain object.
     */
    public static final String TABLE_NAME = "APP_CONFIG";

    @Id //validate uuid
    @Column(name = "IDX")
    private String uuid;

    @Column(name = "CONF_KEY", nullable = false)
    private String key;

    @Column(name = "CONF_VALUE")
    private String value;

    @Column(name = "DEFAULT_VALUE", nullable = false)
    private String defaultValue;

    @Column(name = "MODUL_NAME", nullable = false)
    private String modulName;

    @Column(name = "SERVICE_VERSION", nullable = false)
    private String version;

    @Column(name = "CONF_SET", nullable = false)
    private String configurationSet;

    @Column(name = "DEPRECATED", nullable = false)
    private boolean deprecated;

    @Column(name = "MANDATORY", nullable = false)
    private boolean mandatory;

    @Column(name = "COMMENT")
    private String comment;

    /**
     * Constructor.
     */
    public ConfigurationDO() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1703);
        //PreSet
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1704);this.uuid = StringUtils.generateUUID();
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Constructor.
     *
     * @param key as String
     * @param value as String
     * @param modulName as String
     * @param version as String
     */
    public ConfigurationDO(final String key, final String value, final String modulName,
            final String version) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1705);
        //PreSet
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1706);this.uuid = StringUtils.generateUUID();
        //mandatory
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1707);this.modulName = modulName;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1708);this.version = version;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1709);this.key = key;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1710);this.value = value;
        //optional
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1711);this.configurationSet = "default";
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1712);this.defaultValue = "NIL";
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1713);this.deprecated = false;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1714);this.mandatory = false;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1715);this.comment = "";
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Actions who have to performed before objects get persisted. e.g. cerate
     * default entries in the database.
     */
    @PrePersist
    public void prePersist() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1716);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1717);this.configurationSet = "default";
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1718);this.defaultValue = "NIL";
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1719);this.deprecated = false;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1720);this.mandatory = false;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1721);LOGGER.log("@PrePersist [ConfigurationDO]", LogLevel.INFO);
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter / Setter">
    /**
     * Show if entry is deprecated.
     *
     * @return true if is deprecated
     */
    public boolean isDeprecated() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1722);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1723);return deprecated;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Mark if an configuration entry is mandatory.
     *
     * @return true if is mandatory
     */
    public boolean isMandatory() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1724);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1725);return mandatory;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set the comment.
     *
     * @param comment as String
     */
    public void setComment(final String comment) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1726);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1727);this.comment = comment;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set the configuration set.
     *
     * @param configurationSet as String
     */
    public void setConfigurationSet(final String configurationSet) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1728);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1729);this.configurationSet = configurationSet;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set the default value.
     *
     * @param defaultValue as String
     */
    public void setDefaultValue(final String defaultValue) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1730);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1731);this.defaultValue = defaultValue;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set if a entry is deprecated.
     *
     * @param deprecated as boolean
     */
    public void setDeprecated(final boolean deprecated) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1732);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1733);this.deprecated = deprecated;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set if a entry is mandatory.
     *
     * @param mandatory as boolean
     */
    public void setMandatory(final boolean mandatory) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1734);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1735);this.mandatory = mandatory;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set key.
     *
     * @param key as String
     */
    public void setKey(final String key) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1736);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1737);this.key = key;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set module\u00b4name.
     *
     * @param modulName as String
     */
    public void setModulName(final String modulName) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1738);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1739);this.modulName = modulName;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set the UUID.
     *
     * @param uuid as String
     */
    public void setUuid(final String uuid) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1740);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1741);this.uuid = uuid;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set value.
     *
     * @param value as String
     */
    public void setValue(final String value) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1742);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1743);this.value = value;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Set version of module.
     *
     * @param version as String
     */
    public void setVersion(final String version) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1744);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1745);this.version = version;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get the comment.
     *
     * @return comment as String
     */
    public String getComment() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1746);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1747);return comment;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get the configuration set.
     *
     * @return ConfigurationSet as String.
     */
    public String getConfigurationSet() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1748);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1749);return configurationSet;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get the default value.
     *
     * @return dafaultValue as String
     */
    public String getDefaultValue() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1750);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1751);return defaultValue;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get the key.
     *
     * @return key as String
     */
    public String getKey() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1752);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1753);return key;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get Modulename.
     *
     * @return modulename as String
     */
    public String getModulName() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1754);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1755);return modulName;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get the UUID.
     *
     * @return UUID as String
     */
    public String getUuid() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1756);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1757);return uuid;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get value.
     *
     * @return value as String
     */
    public String getValue() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1758);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1759);return value;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    /**
     * Get module version.
     *
     * @return moduleversion as String
     */
    public String getVersion() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1760);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1761);return version;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}
    //</editor-fold>

    @Override
    public boolean equals(final Object obj) {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1762);

        __CLR4_4_11bb1bbldd9g0w0.R.inc(1763);boolean success = false;
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1764);if ((((obj != null && obj instanceof ConfigurationDO)&&(__CLR4_4_11bb1bbldd9g0w0.R.iget(1765)!=0|true))||(__CLR4_4_11bb1bbldd9g0w0.R.iget(1766)==0&false))) {{

            __CLR4_4_11bb1bbldd9g0w0.R.inc(1767);if ((((this == obj)&&(__CLR4_4_11bb1bbldd9g0w0.R.iget(1768)!=0|true))||(__CLR4_4_11bb1bbldd9g0w0.R.iget(1769)==0&false))) {{
                __CLR4_4_11bb1bbldd9g0w0.R.inc(1770);success = true;
            } }else {{

                __CLR4_4_11bb1bbldd9g0w0.R.inc(1771);final ConfigurationDO other = (ConfigurationDO) obj;
                __CLR4_4_11bb1bbldd9g0w0.R.inc(1772);if ((((Objects.equals(this.key, other.key)
                        && Objects.equals(this.modulName, other.modulName)
                        && Objects.equals(this.version, other.version))&&(__CLR4_4_11bb1bbldd9g0w0.R.iget(1773)!=0|true))||(__CLR4_4_11bb1bbldd9g0w0.R.iget(1774)==0&false))) {{
                    __CLR4_4_11bb1bbldd9g0w0.R.inc(1775);success = true;
                }
            }}
        }}
        }__CLR4_4_11bb1bbldd9g0w0.R.inc(1776);return success;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    @Override
    public int hashCode() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1777);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1778);int hash = Objects.hashCode(this.key);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1779);hash += Objects.hashCode(this.modulName);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1780);hash += Objects.hashCode(this.version);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1781);return hash;
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}

    @Override
    public String toString() {try{__CLR4_4_11bb1bbldd9g0w0.R.inc(1782);
        __CLR4_4_11bb1bbldd9g0w0.R.inc(1783);return "ConfigurationDO{" + "uuid=" + uuid
                + ", key=" + key
                + ", value=" + value
                + ", defaultValue=" + defaultValue
                + ", modulName=" + modulName
                + ", configurationSet=" + configurationSet
                + ", version=" + version
                + ", deprecated=" + deprecated
                + ", mandatory=" + mandatory
                + ", comment=" + comment + '}';
    }finally{__CLR4_4_11bb1bbldd9g0w0.R.flushNeeded();}}
}
