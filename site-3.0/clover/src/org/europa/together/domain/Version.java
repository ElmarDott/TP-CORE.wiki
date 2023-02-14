/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.util.Objects;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.exceptions.MisconfigurationException;
import org.europa.together.utils.StringUtils;
import org.europa.together.utils.Validator;

/**
 * Data class for program version numbers, based on semantic versioning. This
 * implementation allwos to compare and sort version numbers.<br>
 * Pattern: Major.Minor.Patch-Label (Patch and Label are optional)<br>
 * <code>
 *  true:  equals(1.2.3-SNAPSHOT : 1.2.3-SNAPSHOT);
 *  true:  equals(1.2.3-LABLE : 1.2.3-SNAPSHOT);
 *  true:  equals(1.0 : 1.0.0);
 *  false: equals(1.0 : 1.0.1);
 *  false: equals(1.0-LABEL : 1.0);
 *  A greater B: compareTo(2.0 : 1.0);
 *  A greater B: compareTo(1.1 : 1.0);
 *  A greater B: compareTo(1.0.1 : 1.0.0);
 *  A greater B: compareTo(2.1 : 1.1);
 *  A equal B:   compareTo(2.1.1 : 2.1.1-SNAPSHOT);
 * </code> The only recomennded label is SNAPSHOT, because labels are not part
 * of comparing.
 *
 * <b>Definition:</b><br>
 * A version of a software artifact is always uniqe. Artifacts can have
 * different versions (1:n relation). That means when an artifact a exist two
 * times and both are not identical, the first artifact has a different version
 * than the second artifact. Both artifacts can not have the same version. If
 * both artifacts with the same name have the same version it is impossible to
 * distinguish them.
 */
public class Version implements Comparable<Version> {public static class __CLR4_4_11iy1iyldd9g0ww{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,2081,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(Version.class);

    private int major = -1;
    private int minor = -1;
    private int patch = -1;
    private String label = "";

    /**
     * Constructor.
     *
     * @param version as String
     * @throws org.europa.together.exceptions.MisconfigurationException
     */
    public Version(final String version)
            throws MisconfigurationException {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(1978);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(1979);if ((((!Validator.validate(version, Validator.SEMANTIC_VERSION_NUMBER))&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(1980)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(1981)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(1982);String msg = "The version number " + version
                    + " do not match the Pattern: [1].[2].[3]-[LABEL].";
            __CLR4_4_11iy1iyldd9g0ww.R.inc(1983);throw new MisconfigurationException(msg);
        }
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(1984);String[] fragments = version.split("\\.");
        __CLR4_4_11iy1iyldd9g0ww.R.inc(1985);LOGGER.log("Fragments: " + fragments.length, LogLevel.DEBUG);

        __CLR4_4_11iy1iyldd9g0ww.R.inc(1986);major = Integer.parseInt(fragments[0]);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(1987);if ((((fragments.length > 1)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(1988)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(1989)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(1990);if ((((!fragments[1].contains("-"))&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(1991)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(1992)==0&false))) {{
                __CLR4_4_11iy1iyldd9g0ww.R.inc(1993);minor = Integer.parseInt(fragments[1]);
            } }else {{
                __CLR4_4_11iy1iyldd9g0ww.R.inc(1994);LOGGER.log("Lable after minor.", LogLevel.DEBUG);
                __CLR4_4_11iy1iyldd9g0ww.R.inc(1995);String[] optional = fragments[1].split("-");
                __CLR4_4_11iy1iyldd9g0ww.R.inc(1996);minor = Integer.parseInt(optional[0]);
                __CLR4_4_11iy1iyldd9g0ww.R.inc(1997);label = optional[1];
            }
        }}
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(1998);if ((((fragments.length > 2)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(1999)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2000)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2001);String[] optional = fragments[2].split("-");

            __CLR4_4_11iy1iyldd9g0ww.R.inc(2002);patch = Integer.parseInt(optional[0]);
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2003);if ((((optional.length == 2)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2004)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2005)==0&false))) {{ //prevent index out of bound exception
                __CLR4_4_11iy1iyldd9g0ww.R.inc(2006);label = optional[1];
            }
        }}
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(2007);LOGGER.log("Version: " + toString(), LogLevel.DEBUG);
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter / Setter">
    /**
     * Return the Major section of a version number as int. MANDANTORY.
     *
     * @return Major as int
     */
    public int getMajor() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2008);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2009);return major;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    /**
     * Return the Minor section of a version number as int. MANDANTORY.
     *
     * @return Minor as int
     */
    public int getMinor() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2010);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2011);return minor;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    /**
     * Return the Patch level section of a version number as int. OPTIONAL. If
     * the patch level not exist the method return -1.
     *
     * @return Patch as int
     */
    public int getPatch() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2012);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2013);return patch;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    /**
     * Return the Label section of a version number as String. OPTIONAL. If the
     * label not exist the method return an empty String.
     *
     * @return Label as String
     */
    public String getLabel() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2014);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2015);return label;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    /**
     * Return the whole version number as String.
     *
     * @return version as String
     */
    public String getVersion() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2016);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2017);String version = Integer.toString(major);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2018);if ((((minor != -1)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2019)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2020)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2021);version = version + "." + minor;
        }
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(2022);if ((((patch != -1)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2023)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2024)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2025);version = version + "." + patch;
        }
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(2026);if ((((!StringUtils.isEmpty(label))&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2027)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2028)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2029);version = version + "-" + label;
        }
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(2030);return version;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}
    //</editor-fold>

    @Override
    public int compareTo(final Version o) {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2031);
        // -1:smaller | 0:equal | 1:greater
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2032);int compare;
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2033);if ((((this.major > o.major)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2034)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2035)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2036);compare = 1;
        } }else {__CLR4_4_11iy1iyldd9g0ww.R.inc(2037);if ((((this.major < o.major)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2038)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2039)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2040);compare = -1;
        } }else {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2041);if ((((this.minor > o.minor)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2042)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2043)==0&false))) {{
                __CLR4_4_11iy1iyldd9g0ww.R.inc(2044);compare = 1;
            } }else {__CLR4_4_11iy1iyldd9g0ww.R.inc(2045);if ((((this.minor < o.minor)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2046)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2047)==0&false))) {{
                __CLR4_4_11iy1iyldd9g0ww.R.inc(2048);compare = -1;
            } }else {{

                __CLR4_4_11iy1iyldd9g0ww.R.inc(2049);if ((((this.patch > o.patch)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2050)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2051)==0&false))) {{
                    __CLR4_4_11iy1iyldd9g0ww.R.inc(2052);compare = 1;
                } }else {__CLR4_4_11iy1iyldd9g0ww.R.inc(2053);if ((((this.patch < o.patch)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2054)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2055)==0&false))) {{
                    __CLR4_4_11iy1iyldd9g0ww.R.inc(2056);compare = -1;
                } }else {{
                    __CLR4_4_11iy1iyldd9g0ww.R.inc(2057);compare = 0;
                }
            }}}
        }}}
        }}__CLR4_4_11iy1iyldd9g0ww.R.inc(2058);return compare;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    @Override
    public boolean equals(final Object object) {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2059);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2060);boolean success = false;
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2061);if ((((object != null && object instanceof Version)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2062)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2063)==0&false))) {{
            __CLR4_4_11iy1iyldd9g0ww.R.inc(2064);if ((((this == object)&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2065)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2066)==0&false))) {{
                __CLR4_4_11iy1iyldd9g0ww.R.inc(2067);success = true;
            } }else {{
                __CLR4_4_11iy1iyldd9g0ww.R.inc(2068);final Version other = (Version) object;
                __CLR4_4_11iy1iyldd9g0ww.R.inc(2069);if ((((Objects.equals(this.major, other.major)
                        && Objects.equals(this.minor, other.minor)
                        && ((this.patch == -1 || this.patch == 0)
                        && (other.patch == -1 || other.patch == 0)
                        || Objects.equals(this.patch, other.patch)))&&(__CLR4_4_11iy1iyldd9g0ww.R.iget(2070)!=0|true))||(__CLR4_4_11iy1iyldd9g0ww.R.iget(2071)==0&false))) {{
                    __CLR4_4_11iy1iyldd9g0ww.R.inc(2072);success = true;
                }
            }}
        }}
        }__CLR4_4_11iy1iyldd9g0ww.R.inc(2073);return success;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    @Override
    public int hashCode() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2074);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2075);int hash = Objects.hashCode(this.major);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2076);hash += Objects.hashCode(this.minor);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2077);hash += Objects.hashCode(this.patch);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2078);return hash;
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}

    @Override
    public String toString() {try{__CLR4_4_11iy1iyldd9g0ww.R.inc(2079);
        __CLR4_4_11iy1iyldd9g0ww.R.inc(2080);return "Version{" + getVersion() + "}";
    }finally{__CLR4_4_11iy1iyldd9g0ww.R.flushNeeded();}}
}
