/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import org.europa.together.business.GenericDAO;
import org.europa.together.business.JsonTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.domain.JpaPagination;
import org.europa.together.exceptions.DAOException;
import org.europa.together.exceptions.JsonProcessingException;
import org.europa.together.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Abstract implementation of Domain Access Object (DAO) Pattern.
 *
 * @param <T> as template.
 * @param <PK> as PrimaryKey
 */
@SuppressWarnings("unchecked")
@Repository
@Transactional
public abstract class GenericHbmDAO<T, PK extends Serializable>
        implements GenericDAO<T, PK> {public static class __CLR4_4_14e4eldd9g0p3{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,272,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 2L;
    private static final Logger LOGGER = new LogbackLogger(GenericHbmDAO.class);

    /**
     * JPA Entity Manager for Transactions.
     */
    @PersistenceContext
    @SuppressWarnings("checkstyle:visibilitymodifier")
    public transient EntityManager mainEntityManagerFactory;

    @Autowired
    private JsonTools<T> jsonTools;

    private final Class<T> genericType;

    /**
     * Constructor.
     */
    public GenericHbmDAO() {try{__CLR4_4_14e4eldd9g0p3.R.inc(158);
        __CLR4_4_14e4eldd9g0p3.R.inc(159);ParameterizedType clazz = (ParameterizedType) getClass().getGenericSuperclass();
        __CLR4_4_14e4eldd9g0p3.R.inc(160);genericType = (Class<T>) clazz.getActualTypeArguments()[0];
        __CLR4_4_14e4eldd9g0p3.R.inc(161);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    public boolean create(final T object) {try{__CLR4_4_14e4eldd9g0p3.R.inc(162);
        __CLR4_4_14e4eldd9g0p3.R.inc(163);boolean success = false;
        __CLR4_4_14e4eldd9g0p3.R.inc(164);if ((((object != null)&&(__CLR4_4_14e4eldd9g0p3.R.iget(165)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(166)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(167);mainEntityManagerFactory.persist(object);
            __CLR4_4_14e4eldd9g0p3.R.inc(168);success = true;
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(169);return success;
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    public void delete(final PK id)
            throws DAOException {try{__CLR4_4_14e4eldd9g0p3.R.inc(170);
        __CLR4_4_14e4eldd9g0p3.R.inc(171);T foundObject = find(id);
        __CLR4_4_14e4eldd9g0p3.R.inc(172);if ((((foundObject != null)&&(__CLR4_4_14e4eldd9g0p3.R.iget(173)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(174)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(175);mainEntityManagerFactory.remove(foundObject);
        } }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(176);throw new DAOException("delete:" + id.toString());
        }
    }}finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    public void update(final PK id, final T object)
            throws DAOException {try{__CLR4_4_14e4eldd9g0p3.R.inc(177);
        __CLR4_4_14e4eldd9g0p3.R.inc(178);if ((((object != null && this.find(id) != null)&&(__CLR4_4_14e4eldd9g0p3.R.iget(179)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(180)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(181);mainEntityManagerFactory.merge(object);
            __CLR4_4_14e4eldd9g0p3.R.inc(182);LOGGER.log("DAO (" + object.getClass().getSimpleName() + ") update",
                    LogLevel.TRACE);
        } }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(183);String message = "update faild. -> ";
            __CLR4_4_14e4eldd9g0p3.R.inc(184);if ((((id != null)&&(__CLR4_4_14e4eldd9g0p3.R.iget(185)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(186)==0&false))) {{
                __CLR4_4_14e4eldd9g0p3.R.inc(187);message += id.toString();
            }
            }__CLR4_4_14e4eldd9g0p3.R.inc(188);if ((((object != null)&&(__CLR4_4_14e4eldd9g0p3.R.iget(189)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(190)==0&false))) {{
                __CLR4_4_14e4eldd9g0p3.R.inc(191);message += " : " + object.toString();
            }
            }__CLR4_4_14e4eldd9g0p3.R.inc(192);throw new DAOException(message);
        }
    }}finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public long countAllElements() {try{__CLR4_4_14e4eldd9g0p3.R.inc(193);
        __CLR4_4_14e4eldd9g0p3.R.inc(194);CriteriaBuilder builder = mainEntityManagerFactory.getCriteriaBuilder();
        __CLR4_4_14e4eldd9g0p3.R.inc(195);CriteriaQuery<T> query = builder.createQuery(genericType);
        // create Criteria
        __CLR4_4_14e4eldd9g0p3.R.inc(196);query.from(genericType);
        __CLR4_4_14e4eldd9g0p3.R.inc(197);return mainEntityManagerFactory.createQuery(query).getResultList().size();
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public List<T> listAllElements(final JpaPagination pivotElement) {try{__CLR4_4_14e4eldd9g0p3.R.inc(198);
        __CLR4_4_14e4eldd9g0p3.R.inc(199);LOGGER.log("GenericDAO: " + pivotElement.toString(), LogLevel.DEBUG);
        __CLR4_4_14e4eldd9g0p3.R.inc(200);CriteriaBuilder builder = mainEntityManagerFactory.getCriteriaBuilder();
        __CLR4_4_14e4eldd9g0p3.R.inc(201);CriteriaQuery<T> query = builder.createQuery(genericType);
        __CLR4_4_14e4eldd9g0p3.R.inc(202);Root<T> root = query.from(genericType);
        __CLR4_4_14e4eldd9g0p3.R.inc(203);int limit = pivotElement.getPageSize();
        // skip pagination
        __CLR4_4_14e4eldd9g0p3.R.inc(204);int countedResults = mainEntityManagerFactory.createQuery(query).getResultList().size();
        __CLR4_4_14e4eldd9g0p3.R.inc(205);if ((((limit == 0 || limit >= countedResults)&&(__CLR4_4_14e4eldd9g0p3.R.iget(206)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(207)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(208);limit = countedResults;
        }
        // order the result set
        }__CLR4_4_14e4eldd9g0p3.R.inc(209);if ((((pivotElement.getSorting().equals(JpaPagination.ORDER_ASC))&&(__CLR4_4_14e4eldd9g0p3.R.iget(210)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(211)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(212);query.orderBy(builder.asc(root.get(pivotElement.getPrimaryKey())));
        } }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(213);query.orderBy(builder.desc(root.get(pivotElement.getPrimaryKey())));
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(214);if ((((!StringUtils.isEmpty(pivotElement.getAdditionalOrdering()))&&(__CLR4_4_14e4eldd9g0p3.R.iget(215)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(216)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(217);query.orderBy(builder.asc(root.get(pivotElement.getAdditionalOrdering())));
        }
        // put everything together
        }__CLR4_4_14e4eldd9g0p3.R.inc(218);List<Predicate> filters = calculatePredicates(builder, root, pivotElement);
        __CLR4_4_14e4eldd9g0p3.R.inc(219);if ((((!filters.isEmpty())&&(__CLR4_4_14e4eldd9g0p3.R.iget(220)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(221)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(222);query.where(filters.toArray(new Predicate[filters.size()]));
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(223);List<T> results = mainEntityManagerFactory.createQuery(query)
                .setMaxResults(limit).getResultList();
        __CLR4_4_14e4eldd9g0p3.R.inc(224);return results;
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public PK getPrimaryKeyOfObject(final T object) {try{__CLR4_4_14e4eldd9g0p3.R.inc(225);
        __CLR4_4_14e4eldd9g0p3.R.inc(226);PK returnVal = null;
        __CLR4_4_14e4eldd9g0p3.R.inc(227);if ((((object != null)&&(__CLR4_4_14e4eldd9g0p3.R.iget(228)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(229)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(230);returnVal = (PK) mainEntityManagerFactory.getEntityManagerFactory()
                    .getPersistenceUnitUtil().getIdentifier(object);
            __CLR4_4_14e4eldd9g0p3.R.inc(231);LOGGER.log("DAO (" + object.getClass().getSimpleName() + ") IDX="
                    + returnVal, LogLevel.TRACE);
        } }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(232);LOGGER.log("getPrimaryKeyOfObject() : Object is null.", LogLevel.WARN);
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(233);return returnVal;
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    public String serializeAsJson(final T object)
            throws JsonProcessingException {try{__CLR4_4_14e4eldd9g0p3.R.inc(234);
        __CLR4_4_14e4eldd9g0p3.R.inc(235);return jsonTools.serializeAsJsonObject(object);
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    public T deserializeJsonAsObject(final String json, final Class<T> object)
            throws JsonProcessingException, ClassNotFoundException {try{__CLR4_4_14e4eldd9g0p3.R.inc(236);
        __CLR4_4_14e4eldd9g0p3.R.inc(237);return jsonTools.deserializeJsonAsObject(json, object);
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    public List<T> deserializeJsonAsList(final String json)
            throws JsonProcessingException, ClassNotFoundException {try{__CLR4_4_14e4eldd9g0p3.R.inc(238);
        __CLR4_4_14e4eldd9g0p3.R.inc(239);return jsonTools.deserializeJsonAsList(json);
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    @Override
    @Transactional(readOnly = true)
    public T find(final PK id) {try{__CLR4_4_14e4eldd9g0p3.R.inc(240);
        __CLR4_4_14e4eldd9g0p3.R.inc(241);T retVal = mainEntityManagerFactory.find(genericType, id);
        __CLR4_4_14e4eldd9g0p3.R.inc(242);return retVal;
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}

    //### ######################################################################
    private List<Predicate> calculatePredicates(final CriteriaBuilder builder, final Root<T> root,
            final JpaPagination pivotElement) {try{__CLR4_4_14e4eldd9g0p3.R.inc(243);
        __CLR4_4_14e4eldd9g0p3.R.inc(244);List<Predicate> filters = new ArrayList<>();
        // get the break element
        __CLR4_4_14e4eldd9g0p3.R.inc(245);if ((((!StringUtils.isEmpty(pivotElement.getPageBreak()))&&(__CLR4_4_14e4eldd9g0p3.R.iget(246)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(247)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(248);if ((((pivotElement.getPaging().equals(JpaPagination.PAGING_FOREWARD))&&(__CLR4_4_14e4eldd9g0p3.R.iget(249)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(250)==0&false))) {{
                __CLR4_4_14e4eldd9g0p3.R.inc(251);filters.add(builder.greaterThanOrEqualTo(root.get(pivotElement.getPrimaryKey()),
                        pivotElement.getPageBreak()
                ));
            } }else {{
                __CLR4_4_14e4eldd9g0p3.R.inc(252);filters.add(builder.lessThanOrEqualTo(root.get(pivotElement.getPrimaryKey()),
                        pivotElement.getPageBreak()
                ));
            }
        }}
        }__CLR4_4_14e4eldd9g0p3.R.inc(253);if ((((!pivotElement.getFilterStringCriteria().isEmpty())&&(__CLR4_4_14e4eldd9g0p3.R.iget(254)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(255)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(256);for (Map.Entry<String, String> entry
                    : pivotElement.getFilterStringCriteria().entrySet()) {{
                __CLR4_4_14e4eldd9g0p3.R.inc(257);filters.add(
                        builder.equal(root.get(entry.getKey()), entry.getValue()));
            }
        }} }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(258);LOGGER.log("No String based filters are set.", LogLevel.DEBUG);
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(259);if ((((!pivotElement.getFilterBooleanCriteria().isEmpty())&&(__CLR4_4_14e4eldd9g0p3.R.iget(260)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(261)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(262);for (Map.Entry<String, Boolean> entry
                    : pivotElement.getFilterBooleanCriteria().entrySet()) {{
                __CLR4_4_14e4eldd9g0p3.R.inc(263);filters.add(
                        builder.equal(root.get(entry.getKey()), entry.getValue()));
            }
        }} }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(264);LOGGER.log("No Boolean based filters are set.", LogLevel.DEBUG);
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(265);if ((((!pivotElement.getFilterIntegerCriteria().isEmpty())&&(__CLR4_4_14e4eldd9g0p3.R.iget(266)!=0|true))||(__CLR4_4_14e4eldd9g0p3.R.iget(267)==0&false))) {{
            __CLR4_4_14e4eldd9g0p3.R.inc(268);for (Map.Entry<String, Integer> entry
                    : pivotElement.getFilterIntegerCriteria().entrySet()) {{
                __CLR4_4_14e4eldd9g0p3.R.inc(269);filters.add(
                        builder.equal(root.get(entry.getKey()), entry.getValue()));
            }
        }} }else {{
            __CLR4_4_14e4eldd9g0p3.R.inc(270);LOGGER.log("No Integer based filters are set.", LogLevel.DEBUG);
        }
        }__CLR4_4_14e4eldd9g0p3.R.inc(271);return filters;
    }finally{__CLR4_4_14e4eldd9g0p3.R.flushNeeded();}}
}
