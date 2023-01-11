/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import com.fasterxml.jackson.core.type.TypeReference;
import org.europa.together.exceptions.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.europa.together.business.JsonTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.springframework.stereotype.Repository;

/**
 * Implementation of JavaScript Object Notation (JSON) processing.
 *
 * @param <T>
 */
@Repository
public class JacksonJsonTools<T> implements JsonTools<T> {public static class __CLR4_4_1c1c1l9ujsb50{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,452,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 15L;
    private static final Logger LOGGER = new LogbackLogger(JacksonJsonTools.class);

    /**
     * Constructor.
     */
    public JacksonJsonTools() {try{__CLR4_4_1c1c1l9ujsb50.R.inc(433);
        __CLR4_4_1c1c1l9ujsb50.R.inc(434);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1c1c1l9ujsb50.R.flushNeeded();}}

    @Override
    public String serializeAsJsonObject(final T object)
            throws JsonProcessingException {try{__CLR4_4_1c1c1l9ujsb50.R.inc(435);
        __CLR4_4_1c1c1l9ujsb50.R.inc(436);try {
            __CLR4_4_1c1c1l9ujsb50.R.inc(437);ObjectMapper mapper = new ObjectMapper();
            __CLR4_4_1c1c1l9ujsb50.R.inc(438);return mapper.writeValueAsString(object);
        } catch (com.fasterxml.jackson.core.JsonProcessingException ex) {
            __CLR4_4_1c1c1l9ujsb50.R.inc(439);LOGGER.catchException(ex);
            __CLR4_4_1c1c1l9ujsb50.R.inc(440);throw new JsonProcessingException(ex.getOriginalMessage());
        }
    }finally{__CLR4_4_1c1c1l9ujsb50.R.flushNeeded();}}

    @Override
    @SuppressWarnings("unchecked")
    public T deserializeJsonAsObject(final String json, final Class<T> object)
            throws JsonProcessingException, ClassNotFoundException {try{__CLR4_4_1c1c1l9ujsb50.R.inc(441);
        __CLR4_4_1c1c1l9ujsb50.R.inc(442);try {
//            ParameterizedType type = (ParameterizedType) getClass().getGenericSuperclass();
//            Class<?> clazz = (Class<?>) type.getActualTypeArguments()[0];

            __CLR4_4_1c1c1l9ujsb50.R.inc(443);Class<?> clazz = Class.forName(object.getCanonicalName());
            __CLR4_4_1c1c1l9ujsb50.R.inc(444);ObjectMapper mapper = new ObjectMapper();
            __CLR4_4_1c1c1l9ujsb50.R.inc(445);return (T) mapper.readValue(json, clazz);
        } catch (com.fasterxml.jackson.core.JsonProcessingException ex) {
            __CLR4_4_1c1c1l9ujsb50.R.inc(446);throw new JsonProcessingException(ex.getOriginalMessage());
        }
    }finally{__CLR4_4_1c1c1l9ujsb50.R.flushNeeded();}}

    @Override
    public List<T> deserializeJsonAsList(final String json)
            throws JsonProcessingException, ClassNotFoundException {try{__CLR4_4_1c1c1l9ujsb50.R.inc(447);
        __CLR4_4_1c1c1l9ujsb50.R.inc(448);try {
            __CLR4_4_1c1c1l9ujsb50.R.inc(449);ObjectMapper mapper = new ObjectMapper();
            __CLR4_4_1c1c1l9ujsb50.R.inc(450);return mapper.readValue(json, new TypeReference<List<T>>() {
            });
        } catch (com.fasterxml.jackson.core.JsonProcessingException ex) {
            __CLR4_4_1c1c1l9ujsb50.R.inc(451);throw new JsonProcessingException(ex.getOriginalMessage());
        }
    }finally{__CLR4_4_1c1c1l9ujsb50.R.flushNeeded();}}
}
