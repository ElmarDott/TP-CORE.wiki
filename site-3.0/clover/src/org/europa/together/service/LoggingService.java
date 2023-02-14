/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import org.apiguardian.api.API;
import static org.apiguardian.api.API.Status.STABLE;
import org.europa.together.application.LogbackLogger;
import org.europa.together.application.SaxTools;
import org.europa.together.business.Logger;
import org.europa.together.business.XmlTools;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.FileUtils;
import org.springframework.stereotype.Service;

/**
 * Service implementation for the LogbackLogger.
 *
 * @author elmar.dott@gmail.com
 * @version 1.0
 * @since 1.0
 */
@API(status = STABLE, since = "1.1")
@Service
public final class LoggingService {public static class __CLR4_4_11mn1mnldd9g0xa{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,2130,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 201L;
    private static final Logger LOGGER = new LogbackLogger(LoggingService.class);

    /**
     * Constructor.
     */
    @API(status = STABLE, since = "1.1")
    public LoggingService() {try{__CLR4_4_11mn1mnldd9g0xa.R.inc(2111);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2112);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_11mn1mnldd9g0xa.R.flushNeeded();}}

    /**
     * Creates for an application a external log configuration. Copy the
     * configuration file for the Logger from the classpath to the application
     * directory.
     *
     * @throws java.io.IOException
     */
    @API(status = STABLE, since = "1.1")
    public void createLogConfiguration()
            throws IOException {try{__CLR4_4_11mn1mnldd9g0xa.R.inc(2113);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2114);String destination = Constraints.SYSTEM_APP_DIR + "/logback.xml";
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2115);Files.copy(getClass().getClassLoader().getResourceAsStream("logback.xml"),
                Paths.get(destination), StandardCopyOption.REPLACE_EXISTING);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2116);LOGGER.log("Copy File to: " + destination, LogLevel.DEBUG);
    }finally{__CLR4_4_11mn1mnldd9g0xa.R.flushNeeded();}}

    /**
     * Read the log configuration from a file and return the file content.
     *
     * @param file as String
     * @return configuration as String
     * @throws java.io.IOException
     */
    @API(status = STABLE, since = "1.1")
    public String readLogConfiguration(final String file)
            throws IOException {try{__CLR4_4_11mn1mnldd9g0xa.R.inc(2117);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2118);String configuration = null;
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2119);configuration = FileUtils.readFileStream(new File(file));
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2120);return configuration;
    }finally{__CLR4_4_11mn1mnldd9g0xa.R.flushNeeded();}}

    /**
     * Write a configuration to a file. The file will only written when the XML
     * is well formed.
     *
     * @param content as String
     * @param file as String
     */
    @API(status = STABLE, since = "1.1")
    public void writeLogConfiguration(final String content, final String file)
            throws IOException {try{__CLR4_4_11mn1mnldd9g0xa.R.inc(2121);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2122);XmlTools xmlTools = new SaxTools();
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2123);xmlTools.parseXmlString(content);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2124);LOGGER.log("try to update logger configuration to: " + file, LogLevel.DEBUG);
        __CLR4_4_11mn1mnldd9g0xa.R.inc(2125);if ((((!xmlTools.isWellFormed())&&(__CLR4_4_11mn1mnldd9g0xa.R.iget(2126)!=0|true))||(__CLR4_4_11mn1mnldd9g0xa.R.iget(2127)==0&false))) {{
            __CLR4_4_11mn1mnldd9g0xa.R.inc(2128);LOGGER.log("xml is not wellformed, file can not updated.", LogLevel.WARN);
        } }else {{
            __CLR4_4_11mn1mnldd9g0xa.R.inc(2129);xmlTools.writeXmlToFile(xmlTools.prettyPrintXml(), file);
        }
    }}finally{__CLR4_4_11mn1mnldd9g0xa.R.flushNeeded();}}
}
