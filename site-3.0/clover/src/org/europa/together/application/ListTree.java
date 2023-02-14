/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.util.ArrayList;
import java.util.List;
import org.europa.together.business.Logger;
import org.europa.together.business.TreeWalker;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.TreeNode;
import org.europa.together.exceptions.MisconfigurationException;
import org.europa.together.utils.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * Implementation of a TreeWalker.
 *
 * @param <T> define the TreeType
 */
@Repository
public class ListTree<T> implements TreeWalker<T> {public static class __CLR4_4_1ljljldd9g0s0{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1046,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 9L;
    private static final Logger LOGGER = new LogbackLogger(ListTree.class);

    private List<TreeNode<T>> tree = new ArrayList<>();
    private String rootUuid;

    /**
     * Constructor.
     */
    public ListTree() {try{__CLR4_4_1ljljldd9g0s0.R.inc(775);
        __CLR4_4_1ljljldd9g0s0.R.inc(776);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    /**
     * Constructor.
     *
     * @param root as TreeNode
     */
    public ListTree(final TreeNode<T> root) {try{__CLR4_4_1ljljldd9g0s0.R.inc(777);
        __CLR4_4_1ljljldd9g0s0.R.inc(778);this.addRoot(root);
        __CLR4_4_1ljljldd9g0s0.R.inc(779);LOGGER.log("instance class (" + root.getNodeName() + ")", LogLevel.INFO);
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean addRoot(final TreeNode<T> root) {try{__CLR4_4_1ljljldd9g0s0.R.inc(780);
        __CLR4_4_1ljljldd9g0s0.R.inc(781);boolean success = false;
        __CLR4_4_1ljljldd9g0s0.R.inc(782);if ((((StringUtils.isEmpty(rootUuid))&&(__CLR4_4_1ljljldd9g0s0.R.iget(783)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(784)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(785);this.rootUuid = root.getUuid();
            __CLR4_4_1ljljldd9g0s0.R.inc(786);root.setParent("-1");
            __CLR4_4_1ljljldd9g0s0.R.inc(787);tree.add(root);
            __CLR4_4_1ljljldd9g0s0.R.inc(788);success = true;
            __CLR4_4_1ljljldd9g0s0.R.inc(789);LOGGER.log("ROOT: [" + this.rootUuid + "] added.", LogLevel.DEBUG);
        } }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(790);LOGGER.log("Root node [" + this.rootUuid + "] for this tree already exist.",
                    LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(791);return success;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean isElementOfTree(final TreeNode<T> node) {try{__CLR4_4_1ljljldd9g0s0.R.inc(792);
        __CLR4_4_1ljljldd9g0s0.R.inc(793);boolean success = false;
        __CLR4_4_1ljljldd9g0s0.R.inc(794);if ((((!tree.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(795)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(796)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(797);for (TreeNode<T> element : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(798);if ((((node.equals(element))&&(__CLR4_4_1ljljldd9g0s0.R.iget(799)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(800)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(801);success = true;
                }
            }}
        }} }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(802);LOGGER.log("Operation not possible, because Tree is empty.", LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(803);return success;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean isEmpty() {try{__CLR4_4_1ljljldd9g0s0.R.inc(804);
        __CLR4_4_1ljljldd9g0s0.R.inc(805);return tree.isEmpty();
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean isLeaf(final TreeNode<T> leaf) {try{__CLR4_4_1ljljldd9g0s0.R.inc(806);
        __CLR4_4_1ljljldd9g0s0.R.inc(807);boolean isLeaf = false;
        __CLR4_4_1ljljldd9g0s0.R.inc(808);if ((((!tree.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(809)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(810)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(811);boolean hasParent = false;
            __CLR4_4_1ljljldd9g0s0.R.inc(812);for (TreeNode<T> check : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(813);if ((((leaf.getUuid().equals(check.getParent()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(814)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(815)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(816);hasParent = true;
                    __CLR4_4_1ljljldd9g0s0.R.inc(817);break;
                }
            }}
            }__CLR4_4_1ljljldd9g0s0.R.inc(818);if ((((!hasParent)&&(__CLR4_4_1ljljldd9g0s0.R.iget(819)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(820)==0&false))) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(821);isLeaf = true;
            }
        }} }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(822);LOGGER.log("Operation not possible, because Tree is empty.", LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(823);return isLeaf;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean removeNode(final TreeNode<T> node) {try{__CLR4_4_1ljljldd9g0s0.R.inc(824);
        __CLR4_4_1ljljldd9g0s0.R.inc(825);boolean success = false;
        __CLR4_4_1ljljldd9g0s0.R.inc(826);if ((((this.isLeaf(node))&&(__CLR4_4_1ljljldd9g0s0.R.iget(827)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(828)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(829);this.tree.remove(node);
            __CLR4_4_1ljljldd9g0s0.R.inc(830);success = true;
            __CLR4_4_1ljljldd9g0s0.R.inc(831);LOGGER.log("Node " + node.getNodeName() + " removed.", LogLevel.DEBUG);
        } }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(832);LOGGER.log("Node " + node.getNodeName()
                    + " can't removed. First you need to remove all childe node(s)",
                    LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(833);return success;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public int countNodes() {try{__CLR4_4_1ljljldd9g0s0.R.inc(834);
        __CLR4_4_1ljljldd9g0s0.R.inc(835);return this.tree.size();
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public int isNameUnique(final String nodeName) {try{__CLR4_4_1ljljldd9g0s0.R.inc(836);
        __CLR4_4_1ljljldd9g0s0.R.inc(837);int count = 0;
        __CLR4_4_1ljljldd9g0s0.R.inc(838);if ((((!tree.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(839)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(840)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(841);for (TreeNode<T> node : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(842);if ((((node.getNodeName().equals(nodeName))&&(__CLR4_4_1ljljldd9g0s0.R.iget(843)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(844)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(845);count++;
                }
            }}
        }} }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(846);LOGGER.log("Operation not possible, because Tree is empty.", LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(847);return count;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public List<TreeNode<T>> getElementByName(final String nodeName) {try{__CLR4_4_1ljljldd9g0s0.R.inc(848);
        __CLR4_4_1ljljldd9g0s0.R.inc(849);List<TreeNode<T>> elements = new ArrayList<>();
        __CLR4_4_1ljljldd9g0s0.R.inc(850);if ((((!tree.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(851)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(852)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(853);for (TreeNode<T> node : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(854);if ((((node.getNodeName().equals(nodeName))&&(__CLR4_4_1ljljldd9g0s0.R.iget(855)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(856)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(857);elements.add(node);
                }
            }}

            }__CLR4_4_1ljljldd9g0s0.R.inc(858);if ((((elements.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(859)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(860)==0&false))) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(861);LOGGER.log("No Node(s) with the name " + nodeName + " found.", LogLevel.DEBUG);
            }
        }} }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(862);LOGGER.log("Operation not possible, because Tree is empty.", LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(863);return elements;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public List<TreeNode<T>> getLeafs() {try{__CLR4_4_1ljljldd9g0s0.R.inc(864);
        __CLR4_4_1ljljldd9g0s0.R.inc(865);List<TreeNode<T>> leafs = new ArrayList<>();
        __CLR4_4_1ljljldd9g0s0.R.inc(866);for (TreeNode<T> node : tree) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(867);if ((((isLeaf(node))&&(__CLR4_4_1ljljldd9g0s0.R.iget(868)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(869)==0&false))) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(870);leafs.add(node);
            }
        }}
        }__CLR4_4_1ljljldd9g0s0.R.inc(871);LOGGER.log(leafs.size() + " Leaf Nodes in the tree detected.", LogLevel.DEBUG);
        __CLR4_4_1ljljldd9g0s0.R.inc(872);return leafs;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public List<TreeNode<T>> getTree() {try{__CLR4_4_1ljljldd9g0s0.R.inc(873);
        __CLR4_4_1ljljldd9g0s0.R.inc(874);return List.copyOf(tree);
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public TreeNode<T> getNodeByUuid(final String uuid) {try{__CLR4_4_1ljljldd9g0s0.R.inc(875);
        __CLR4_4_1ljljldd9g0s0.R.inc(876);TreeNode<T> search = null;
        __CLR4_4_1ljljldd9g0s0.R.inc(877);if ((((!tree.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(878)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(879)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(880);for (TreeNode<T> node : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(881);if ((((node.getUuid().equals(uuid))&&(__CLR4_4_1ljljldd9g0s0.R.iget(882)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(883)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(884);search = node;
                    __CLR4_4_1ljljldd9g0s0.R.inc(885);break;
                }
            }}
        }} }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(886);LOGGER.log("Operation not possible, because Tree is empty.", LogLevel.WARN);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(887);return search;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public TreeNode<T> getRoot() {try{__CLR4_4_1ljljldd9g0s0.R.inc(888);
        __CLR4_4_1ljljldd9g0s0.R.inc(889);TreeNode<T> root = null;
        __CLR4_4_1ljljldd9g0s0.R.inc(890);if ((((this.rootUuid != null)&&(__CLR4_4_1ljljldd9g0s0.R.iget(891)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(892)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(893);for (TreeNode<T> node : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(894);if ((((node.getUuid().equals(this.rootUuid))&&(__CLR4_4_1ljljldd9g0s0.R.iget(895)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(896)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(897);root = node;
                }
            }}
        }}
        }__CLR4_4_1ljljldd9g0s0.R.inc(898);return root;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean addNode(final TreeNode<T> node) {try{__CLR4_4_1ljljldd9g0s0.R.inc(899);
        __CLR4_4_1ljljldd9g0s0.R.inc(900);boolean add = true;
        __CLR4_4_1ljljldd9g0s0.R.inc(901);if ((((node != null)&&(__CLR4_4_1ljljldd9g0s0.R.iget(902)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(903)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(904);for (TreeNode<T> check : this.tree) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(905);if ((((node.getUuid().equals(check.getUuid()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(906)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(907)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(908);LOGGER.log("Node with this UUID already exist.", LogLevel.WARN);
                    __CLR4_4_1ljljldd9g0s0.R.inc(909);add = false;
                    __CLR4_4_1ljljldd9g0s0.R.inc(910);break;
                }
                }__CLR4_4_1ljljldd9g0s0.R.inc(911);if ((((!StringUtils.isEmpty(node.getParent())
                        && node.getParent().equals(check.getParent())
                        && node.getNodeName().equals(check.getNodeName()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(912)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(913)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(914);LOGGER.log("Node with same name AND parent  already exist.",
                            LogLevel.WARN);
                    __CLR4_4_1ljljldd9g0s0.R.inc(915);add = false;
                    __CLR4_4_1ljljldd9g0s0.R.inc(916);break;
                }
            }}
            }__CLR4_4_1ljljldd9g0s0.R.inc(917);if ((((add)&&(__CLR4_4_1ljljldd9g0s0.R.iget(918)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(919)==0&false))) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(920);tree.add(node);
                __CLR4_4_1ljljldd9g0s0.R.inc(921);LOGGER.log("Node [" + node.getNodeName() + "] added.",
                        LogLevel.DEBUG);
            }
        }} }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(922);add = false;
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(923);return add;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public void clear() {try{__CLR4_4_1ljljldd9g0s0.R.inc(924);
        __CLR4_4_1ljljldd9g0s0.R.inc(925);this.tree.clear();
        __CLR4_4_1ljljldd9g0s0.R.inc(926);this.rootUuid = "";
        __CLR4_4_1ljljldd9g0s0.R.inc(927);LOGGER.log("Tree successful reseted.", LogLevel.TRACE);
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public void prune(final TreeNode<T> cutNode) throws MisconfigurationException {try{__CLR4_4_1ljljldd9g0s0.R.inc(928);
        __CLR4_4_1ljljldd9g0s0.R.inc(929);List<TreeNode<T>> stack = new ArrayList<>();
        __CLR4_4_1ljljldd9g0s0.R.inc(930);LOGGER.log("Cut Tree by Node "
                + cutNode.getNodeName() + " ["
                + cutNode.getUuid() + "]", LogLevel.DEBUG);
        __CLR4_4_1ljljldd9g0s0.R.inc(931);stack.addAll(tree);
        __CLR4_4_1ljljldd9g0s0.R.inc(932);if ((((stack.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(933)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(934)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(935);throw new MisconfigurationException("prune: tree is empty nothing to do");
        } }else {__CLR4_4_1ljljldd9g0s0.R.inc(936);if ((((cutNode.equals(getRoot()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(937)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(938)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(939);clear();
        } }else {__CLR4_4_1ljljldd9g0s0.R.inc(940);if ((((isLeaf(cutNode))&&(__CLR4_4_1ljljldd9g0s0.R.iget(941)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(942)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(943);removeNode(cutNode);
        } }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(944);TreeNode<T> node = cutNode;
            __CLR4_4_1ljljldd9g0s0.R.inc(945);List<TreeNode<T>> helper = new ArrayList<>();
            __CLR4_4_1ljljldd9g0s0.R.inc(946);List<TreeNode<T>> cutted = new ArrayList<>();
            __CLR4_4_1ljljldd9g0s0.R.inc(947);cutted.add(node);
            __CLR4_4_1ljljldd9g0s0.R.inc(948);for (int i = 0; (((i < tree.size())&&(__CLR4_4_1ljljldd9g0s0.R.iget(949)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(950)==0&false)); i++) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(951);for (TreeNode<T> compare : stack) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(952);if ((((i != 0)&&(__CLR4_4_1ljljldd9g0s0.R.iget(953)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(954)==0&false))) {{
                        __CLR4_4_1ljljldd9g0s0.R.inc(955);node = compare;
                    }
                    }__CLR4_4_1ljljldd9g0s0.R.inc(956);for (int j = 0; (((j < tree.size())&&(__CLR4_4_1ljljldd9g0s0.R.iget(957)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(958)==0&false)); j++) {{
                        __CLR4_4_1ljljldd9g0s0.R.inc(959);if ((((node.getUuid().equals(compare.getUuid()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(960)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(961)==0&false))) {{
                            __CLR4_4_1ljljldd9g0s0.R.inc(962);cutted.add(compare);
                            __CLR4_4_1ljljldd9g0s0.R.inc(963);if ((((!isLeaf(compare))&&(__CLR4_4_1ljljldd9g0s0.R.iget(964)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(965)==0&false))) {{
                                __CLR4_4_1ljljldd9g0s0.R.inc(966);helper.add(compare);
                            }
                            }__CLR4_4_1ljljldd9g0s0.R.inc(967);break;
                        }
                    }}
                }}
                }__CLR4_4_1ljljldd9g0s0.R.inc(968);if ((((!helper.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(969)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(970)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(971);stack.clear();
                    __CLR4_4_1ljljldd9g0s0.R.inc(972);for (TreeNode<T> compare : helper) {{
                        __CLR4_4_1ljljldd9g0s0.R.inc(973);for (TreeNode<T> element : this.tree) {{
                            __CLR4_4_1ljljldd9g0s0.R.inc(974);if ((((compare.getUuid().equals(element.getParent()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(975)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(976)==0&false))) {{
                                __CLR4_4_1ljljldd9g0s0.R.inc(977);stack.add(element);
                            }
                        }}
                    }}
                    }__CLR4_4_1ljljldd9g0s0.R.inc(978);cutted.addAll(stack);
                    __CLR4_4_1ljljldd9g0s0.R.inc(979);helper.clear();
                } }else {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(980);break;
                }
            }}
            }__CLR4_4_1ljljldd9g0s0.R.inc(981);for (TreeNode<T> item : cutted) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(982);this.tree.remove(item);
            }
        }}
    }}}}finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public void merge(final String parentUuid, final TreeWalker<T> appendingTree) {try{__CLR4_4_1ljljldd9g0s0.R.inc(983);
        __CLR4_4_1ljljldd9g0s0.R.inc(984);if ((((appendingTree != null && !appendingTree.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(985)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(986)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(987);TreeNode<T> appendingRoot = appendingTree.getRoot();
            __CLR4_4_1ljljldd9g0s0.R.inc(988);appendingRoot.setParent(parentUuid);
            __CLR4_4_1ljljldd9g0s0.R.inc(989);List<TreeNode<T>> newTree = new ArrayList<>();
            __CLR4_4_1ljljldd9g0s0.R.inc(990);newTree.addAll(appendingTree.getTree());
            __CLR4_4_1ljljldd9g0s0.R.inc(991);this.tree.addAll(newTree);
            __CLR4_4_1ljljldd9g0s0.R.inc(992);LOGGER.log("Append " + newTree.size()
                    + " Nodes to the new Tree.", LogLevel.DEBUG);
        } }else {{
            __CLR4_4_1ljljldd9g0s0.R.inc(993);LOGGER.log("Merging tree is empty - no merge applied.", LogLevel.DEBUG);
        }
    }}finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public boolean validateTree(final List<TreeNode<T>> collection)
            throws MisconfigurationException {try{__CLR4_4_1ljljldd9g0s0.R.inc(994);
        __CLR4_4_1ljljldd9g0s0.R.inc(995);boolean isTree = false;
        __CLR4_4_1ljljldd9g0s0.R.inc(996);int marker = 0;
        __CLR4_4_1ljljldd9g0s0.R.inc(997);int counter = 0;
        __CLR4_4_1ljljldd9g0s0.R.inc(998);int root = 0;
        __CLR4_4_1ljljldd9g0s0.R.inc(999);if ((((!collection.isEmpty())&&(__CLR4_4_1ljljldd9g0s0.R.iget(1000)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1001)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(1002);marker = collection.size() - 1;
            __CLR4_4_1ljljldd9g0s0.R.inc(1003);List<TreeNode<T>> comperator = new ArrayList<>();
            __CLR4_4_1ljljldd9g0s0.R.inc(1004);comperator.addAll(collection);
            __CLR4_4_1ljljldd9g0s0.R.inc(1005);for (TreeNode<T> node : collection) {{
                __CLR4_4_1ljljldd9g0s0.R.inc(1006);if ((((StringUtils.isEmpty(node.getParent()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(1007)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1008)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(1009);counter++;
                    __CLR4_4_1ljljldd9g0s0.R.inc(1010);LOGGER.log("Element with empty parent: " + node.getNodeName(), LogLevel.DEBUG);
                }
                }__CLR4_4_1ljljldd9g0s0.R.inc(1011);if ((((!StringUtils.isEmpty(node.getParent()) && node.getParent().equals("-1"))&&(__CLR4_4_1ljljldd9g0s0.R.iget(1012)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1013)==0&false))) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(1014);root++;
                    __CLR4_4_1ljljldd9g0s0.R.inc(1015);LOGGER.log("ROOT element: " + node.getNodeName(), LogLevel.DEBUG);
                }
                }__CLR4_4_1ljljldd9g0s0.R.inc(1016);for (TreeNode<T> element : comperator) {{
                    __CLR4_4_1ljljldd9g0s0.R.inc(1017);if ((((!StringUtils.isEmpty(node.getParent())
                            && !node.getParent().equals("-1")
                            && !element.equals(node)
                            && element.getUuid().equals(node.getParent()))&&(__CLR4_4_1ljljldd9g0s0.R.iget(1018)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1019)==0&false))) {{
                        __CLR4_4_1ljljldd9g0s0.R.inc(1020);marker--;
                        __CLR4_4_1ljljldd9g0s0.R.inc(1021);LOGGER.log("Parent of (" + node.getNodeName() + ") : " + node.getUuid()
                                + " : (" + element.getNodeName() + ") " + element.getParent(),
                                LogLevel.DEBUG);
                    }
                }}
            }}
        }}
        }__CLR4_4_1ljljldd9g0s0.R.inc(1022);if ((((root == 0)&&(__CLR4_4_1ljljldd9g0s0.R.iget(1023)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1024)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(1025);LOGGER.log("Tree has no ROOT element.", LogLevel.DEBUG);
        } }else {__CLR4_4_1ljljldd9g0s0.R.inc(1026);if ((((root > 1)&&(__CLR4_4_1ljljldd9g0s0.R.iget(1027)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1028)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(1029);LOGGER.log("Tree has muliple ROOT elements.", LogLevel.DEBUG);
        }
        }}__CLR4_4_1ljljldd9g0s0.R.inc(1030);if ((((marker != 0)&&(__CLR4_4_1ljljldd9g0s0.R.iget(1031)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1032)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(1033);LOGGER.log("Tree has " + marker + " disconnected Elemets.", LogLevel.DEBUG);
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(1034);if ((((counter == 0
                && root == 1
                && marker == 0)&&(__CLR4_4_1ljljldd9g0s0.R.iget(1035)!=0|true))||(__CLR4_4_1ljljldd9g0s0.R.iget(1036)==0&false))) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(1037);isTree = true;
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(1038);return isTree;
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}

    @Override
    public String toString() {try{__CLR4_4_1ljljldd9g0s0.R.inc(1039);
        __CLR4_4_1ljljldd9g0s0.R.inc(1040);StringBuilder out = new StringBuilder();
        __CLR4_4_1ljljldd9g0s0.R.inc(1041);out.append("TreeWalkerImpl{\n")
                .append("\t Root: ")
                .append(getRoot().getNodeName())
                .append("\n")
                .append("\t Nodes: ")
                .append(tree.size())
                .append("\n TREE >>>\n");
        __CLR4_4_1ljljldd9g0s0.R.inc(1042);for (TreeNode<T> node : tree) {{
            __CLR4_4_1ljljldd9g0s0.R.inc(1043);out.append("\t")
                    .append(node.toString())
                    .append("\n");
        }
        }__CLR4_4_1ljljldd9g0s0.R.inc(1044);out.append("}");
        __CLR4_4_1ljljldd9g0s0.R.inc(1045);return out.toString();
    }finally{__CLR4_4_1ljljldd9g0s0.R.flushNeeded();}}
}
