/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.StringWriter;
import java.util.Map;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.runtime.RuntimeConstants;
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader;
import org.apache.velocity.runtime.resource.loader.StringResourceLoader;
import org.apache.velocity.runtime.resource.util.StringResourceRepository;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.springframework.stereotype.Repository;
import org.europa.together.business.TemplateRenderer;

/**
 * Implementation of a Template Renderer.
 */
@Repository
public class VelocityRenderer implements TemplateRenderer {public static class __CLR4_4_112x12xl9ujsb7o{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,1433,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 3L;
    private static final Logger LOGGER = new LogbackLogger(VelocityRenderer.class);

    private VelocityEngine engine = new VelocityEngine();

    /**
     * Constructor.
     */
    public VelocityRenderer() {try{__CLR4_4_112x12xl9ujsb7o.R.inc(1401);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1402);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_112x12xl9ujsb7o.R.flushNeeded();}}

    @Override
    public String loadContentByClasspathResource(final String resourcePath,
            final String template,
            final Map<String, String> properties) {try{__CLR4_4_112x12xl9ujsb7o.R.inc(1403);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1404);engine.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
        __CLR4_4_112x12xl9ujsb7o.R.inc(1405);engine.setProperty("classpath.resource.loader.class",
                ClasspathResourceLoader.class.getName());
        __CLR4_4_112x12xl9ujsb7o.R.inc(1406);engine.init();
        __CLR4_4_112x12xl9ujsb7o.R.inc(1407);return processContent(resourcePath + template, properties);
    }finally{__CLR4_4_112x12xl9ujsb7o.R.flushNeeded();}}

    @Override
    public String loadContentByFileResource(final String resourcePath,
            final String template,
            final Map<String, String> properties) {try{__CLR4_4_112x12xl9ujsb7o.R.inc(1408);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1409);engine.setProperty(RuntimeConstants.FILE_RESOURCE_LOADER_PATH, resourcePath);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1410);engine.init();
        __CLR4_4_112x12xl9ujsb7o.R.inc(1411);return processContent(template, properties);
    }finally{__CLR4_4_112x12xl9ujsb7o.R.flushNeeded();}}

    @Override
    public String loadContentByStringResource(final String resource,
            final Map<String, String> properties) {try{__CLR4_4_112x12xl9ujsb7o.R.inc(1412);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1413);engine.setProperty(Velocity.RESOURCE_LOADER, "string");
        __CLR4_4_112x12xl9ujsb7o.R.inc(1414);engine.addProperty("string.resource.loader.class",
                StringResourceLoader.class.getName());
        __CLR4_4_112x12xl9ujsb7o.R.inc(1415);engine.addProperty("string.resource.loader.repository.static", "false");
        __CLR4_4_112x12xl9ujsb7o.R.inc(1416);engine.init();
        __CLR4_4_112x12xl9ujsb7o.R.inc(1417);StringResourceRepository templateRepository
                = (StringResourceRepository) engine
                        .getApplicationAttribute(StringResourceLoader.REPOSITORY_NAME_DEFAULT);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1418);templateRepository.putStringResource("stringResource", resource);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1419);return processContent("stringResource", properties);
    }finally{__CLR4_4_112x12xl9ujsb7o.R.flushNeeded();}}

    private String processContent(final String resource,
            final Map<String, String> properties) {try{__CLR4_4_112x12xl9ujsb7o.R.inc(1420);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1421);Template template = engine.getTemplate(resource);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1422);StringWriter writer = new StringWriter();
        __CLR4_4_112x12xl9ujsb7o.R.inc(1423);writer.flush();
        __CLR4_4_112x12xl9ujsb7o.R.inc(1424);VelocityContext context = new VelocityContext();
        __CLR4_4_112x12xl9ujsb7o.R.inc(1425);if ((((properties != null)&&(__CLR4_4_112x12xl9ujsb7o.R.iget(1426)!=0|true))||(__CLR4_4_112x12xl9ujsb7o.R.iget(1427)==0&false))) {{
            __CLR4_4_112x12xl9ujsb7o.R.inc(1428);for (Map.Entry<String, String> entry : properties.entrySet()) {{
                __CLR4_4_112x12xl9ujsb7o.R.inc(1429);context.put(entry.getKey(), entry.getValue());
            }
        }} }else {{
            __CLR4_4_112x12xl9ujsb7o.R.inc(1430);context.put("__init__", "");
        }
        }__CLR4_4_112x12xl9ujsb7o.R.inc(1431);template.merge(context, writer);
        __CLR4_4_112x12xl9ujsb7o.R.inc(1432);return writer.toString();
    }finally{__CLR4_4_112x12xl9ujsb7o.R.flushNeeded();}}
}
