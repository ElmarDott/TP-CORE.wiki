/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.util.Objects;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.utils.StringUtils;

/**
 * Data structure for a tree.A node is unique by is UUID, but in real
 * environments is a more specified definition necessary. A parent node can not
 * have two child nods with the same name. for a user is then hard to
 * distinguish which child node is the right one. (e.g. Files and Folders)
 *
 * @param <T> as generic Class
 */
public final class TreeNode<T> {public static class __CLR4_4_11hl1hlldd9g0wp{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1978,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(TreeNode.class);
    private static final int HASH = 97;

    private String uuid;
    private String nodeName;
    private String parent;
    private T value;

    /**
     * Constructor.
     */
    public TreeNode() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1929);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1930);this.uuid = StringUtils.generateUUID();
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Constructor.
     *
     * @param name as String
     */
    public TreeNode(final String name) {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1931);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1932);this.uuid = StringUtils.generateUUID();
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1933);this.nodeName = name;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter / Setter">
    /**
     * Get the name of the node.
     *
     * @return name as String
     */
    public String getNodeName() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1934);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1935);return nodeName;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Set the name of the node.
     *
     * @param nodeName as String
     */
    public void setNodeName(final String nodeName) {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1936);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1937);this.nodeName = nodeName;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Get the UUID of the parent node.
     *
     * @return UUID as String
     */
    public String getParent() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1938);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1939);return parent;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Set the UUID of the parent node.
     *
     * @param parent as String
     */
    public void setParent(final String parent) {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1940);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1941);this.parent = parent;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Get the value of a node.
     *
     * @return value as Object
     */
    public T getValue() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1942);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1943);return value;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Set the value of a node.
     *
     * @param value as Object
     */
    public void setValue(final T value) {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1944);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1945);this.value = value;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    /**
     * Get the UUID of the node.
     *
     * @return uuid as String
     */
    public String getUuid() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1946);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1947);return uuid;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}
    //</editor-fold>

    /**
     * Clone (copy) a TreeNode to a we instance.
     *
     * @param node as TreeNode
     * @return a copy of the TreeNode
     */
    public TreeNode<T> copy(final TreeNode<T> node) {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1948);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1949);TreeNode<T> copy = new TreeNode<>();
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1950);copy.uuid = node.uuid;
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1951);copy.nodeName = node.nodeName;
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1952);copy.parent = node.parent;
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1953);copy.value = node.value;
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1954);return copy;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    @Override
    public String toString() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1955);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1956);return "TreeNode{" + "uuid=" + uuid
                + ", nodeName=" + nodeName
                + ", parent=" + parent
                + ", value=" + value + '}';
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    @Override
    public int hashCode() {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1957);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1958);return HASH + Objects.hashCode(this.nodeName);
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}

    @Override
    public boolean equals(final Object obj) {try{__CLR4_4_11hl1hlldd9g0wp.R.inc(1959);
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1960);boolean success = false;
        __CLR4_4_11hl1hlldd9g0wp.R.inc(1961);if ((((obj != null && obj instanceof TreeNode)&&(__CLR4_4_11hl1hlldd9g0wp.R.iget(1962)!=0|true))||(__CLR4_4_11hl1hlldd9g0wp.R.iget(1963)==0&false))) {{
            __CLR4_4_11hl1hlldd9g0wp.R.inc(1964);if ((((this == obj)&&(__CLR4_4_11hl1hlldd9g0wp.R.iget(1965)!=0|true))||(__CLR4_4_11hl1hlldd9g0wp.R.iget(1966)==0&false))) {{
                __CLR4_4_11hl1hlldd9g0wp.R.inc(1967);success = true;
            } }else {{
                __CLR4_4_11hl1hlldd9g0wp.R.inc(1968);final TreeNode<?> other = (TreeNode<?>) obj;
                __CLR4_4_11hl1hlldd9g0wp.R.inc(1969);if ((((Objects.equals(this.parent, other.parent)
                        && Objects.equals(this.nodeName, other.nodeName))&&(__CLR4_4_11hl1hlldd9g0wp.R.iget(1970)!=0|true))||(__CLR4_4_11hl1hlldd9g0wp.R.iget(1971)==0&false))) {{
                    __CLR4_4_11hl1hlldd9g0wp.R.inc(1972);success = true;
                }
            }}
        }}
        }__CLR4_4_11hl1hlldd9g0wp.R.inc(1973);if ((((success)&&(__CLR4_4_11hl1hlldd9g0wp.R.iget(1974)!=0|true))||(__CLR4_4_11hl1hlldd9g0wp.R.iget(1975)==0&false))) {{
            __CLR4_4_11hl1hlldd9g0wp.R.inc(1976);LOGGER.log(this.toString() + " == " + obj.toString(), LogLevel.DEBUG);
        }
        }__CLR4_4_11hl1hlldd9g0wp.R.inc(1977);return success;
    }finally{__CLR4_4_11hl1hlldd9g0wp.R.flushNeeded();}}
}
