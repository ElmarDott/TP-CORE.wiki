/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import javax.xml.XMLConstants;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import org.europa.together.application.internal.SaxDocumentHandler;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.FileUtils;
import org.europa.together.business.XmlTools;
import org.europa.together.utils.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * Implementation of XML Tools.
 */
@Repository
public class SaxTools implements XmlTools {public static class __CLR4_4_1101101l9ujsb7h{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,1401,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 10L;
    private static final Logger LOGGER = new LogbackLogger(SaxTools.class);

    private File schemaFile = null;
    private String prettyPrint = null;
    private String xmlContent = null;
    private boolean wellformed = false;
    //Sax
    private SaxDocumentHandler saxHandler;
    private SAXParserFactory parserFactory;
    private SAXParser parser = null;

    /**
     * Constructor.
     */
    public SaxTools() {try{__CLR4_4_1101101l9ujsb7h.R.inc(1297);
        __CLR4_4_1101101l9ujsb7h.R.inc(1298);this.parserFactory = SAXParserFactory.newInstance();
        __CLR4_4_1101101l9ujsb7h.R.inc(1299);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public String parseXmlFile(final File xmlFile) {try{__CLR4_4_1101101l9ujsb7h.R.inc(1300);
        __CLR4_4_1101101l9ujsb7h.R.inc(1301);try {
            __CLR4_4_1101101l9ujsb7h.R.inc(1302);LOGGER.log("parse XML File: " + xmlFile.getName(), LogLevel.DEBUG);
            __CLR4_4_1101101l9ujsb7h.R.inc(1303);xmlContent = FileUtils.readFileStream(xmlFile);
            __CLR4_4_1101101l9ujsb7h.R.inc(1304);parse(xmlContent);
        } catch (Exception ex) {
            __CLR4_4_1101101l9ujsb7h.R.inc(1305);LOGGER.catchException(ex);
        }
        __CLR4_4_1101101l9ujsb7h.R.inc(1306);return xmlContent;
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public String parseXmlString(final String xml) {try{__CLR4_4_1101101l9ujsb7h.R.inc(1307);
        __CLR4_4_1101101l9ujsb7h.R.inc(1308);try {
            __CLR4_4_1101101l9ujsb7h.R.inc(1309);LOGGER.log("parse XML String: " + xml.length() + " characters.", LogLevel.DEBUG);
            __CLR4_4_1101101l9ujsb7h.R.inc(1310);xmlContent = xml;
            __CLR4_4_1101101l9ujsb7h.R.inc(1311);parse(xmlContent);

        } catch (Exception ex) {
            __CLR4_4_1101101l9ujsb7h.R.inc(1312);LOGGER.catchException(ex);
        }
        __CLR4_4_1101101l9ujsb7h.R.inc(1313);return xmlContent;
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public String prettyPrintXml() {try{__CLR4_4_1101101l9ujsb7h.R.inc(1314);
        __CLR4_4_1101101l9ujsb7h.R.inc(1315);String content = null;
        __CLR4_4_1101101l9ujsb7h.R.inc(1316);if ((((!StringUtils.isEmpty(prettyPrint))&&(__CLR4_4_1101101l9ujsb7h.R.iget(1317)!=0|true))||(__CLR4_4_1101101l9ujsb7h.R.iget(1318)==0&false))) {{
            __CLR4_4_1101101l9ujsb7h.R.inc(1319);content = prettyPrint;
        }
        }__CLR4_4_1101101l9ujsb7h.R.inc(1320);return content;
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public String shrinkContent(final String content) {try{__CLR4_4_1101101l9ujsb7h.R.inc(1321);
        __CLR4_4_1101101l9ujsb7h.R.inc(1322);return StringUtils.shrink(content);
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public String transformXslt(final File xml, final File xslt) {try{__CLR4_4_1101101l9ujsb7h.R.inc(1323);
        __CLR4_4_1101101l9ujsb7h.R.inc(1324);Writer writer = new StringWriter();
        __CLR4_4_1101101l9ujsb7h.R.inc(1325);try {
            __CLR4_4_1101101l9ujsb7h.R.inc(1326);Source template = new StreamSource(xslt);
            __CLR4_4_1101101l9ujsb7h.R.inc(1327);Source input = new StreamSource(xml);
            __CLR4_4_1101101l9ujsb7h.R.inc(1328);StreamResult output = new StreamResult(writer);
            __CLR4_4_1101101l9ujsb7h.R.inc(1329);TransformerFactory factory = TransformerFactory.newInstance();
            __CLR4_4_1101101l9ujsb7h.R.inc(1330);Transformer transformer = factory.newTransformer(template);
            __CLR4_4_1101101l9ujsb7h.R.inc(1331);transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            __CLR4_4_1101101l9ujsb7h.R.inc(1332);transformer.transform(input, output);
        } catch (Exception ex) {
            __CLR4_4_1101101l9ujsb7h.R.inc(1333);LOGGER.catchException(ex);
        }
        __CLR4_4_1101101l9ujsb7h.R.inc(1334);return writer.toString();
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public boolean hasExternalSchemaFile() {try{__CLR4_4_1101101l9ujsb7h.R.inc(1335);
        __CLR4_4_1101101l9ujsb7h.R.inc(1336);boolean success = false;
        __CLR4_4_1101101l9ujsb7h.R.inc(1337);if ((((this.schemaFile != null)&&(__CLR4_4_1101101l9ujsb7h.R.iget(1338)!=0|true))||(__CLR4_4_1101101l9ujsb7h.R.iget(1339)==0&false))) {{
            __CLR4_4_1101101l9ujsb7h.R.inc(1340);success = true;
        }
        }__CLR4_4_1101101l9ujsb7h.R.inc(1341);return success;
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public boolean isValid() {try{__CLR4_4_1101101l9ujsb7h.R.inc(1342);
        __CLR4_4_1101101l9ujsb7h.R.inc(1343);boolean success = false;
        __CLR4_4_1101101l9ujsb7h.R.inc(1344);try {
            __CLR4_4_1101101l9ujsb7h.R.inc(1345);LOGGER.log("Start Validation. ", LogLevel.DEBUG);
            __CLR4_4_1101101l9ujsb7h.R.inc(1346);parser.reset();
            __CLR4_4_1101101l9ujsb7h.R.inc(1347);parserFactory.setNamespaceAware(true);
            __CLR4_4_1101101l9ujsb7h.R.inc(1348);parserFactory.setValidating(true);
            __CLR4_4_1101101l9ujsb7h.R.inc(1349);parser = parserFactory.newSAXParser();
            __CLR4_4_1101101l9ujsb7h.R.inc(1350);parser.setProperty("http://xml.org/sax/properties/lexical-handler", saxHandler);
            __CLR4_4_1101101l9ujsb7h.R.inc(1351);parser.setProperty("http://xml.org/sax/properties/declaration-handler", saxHandler);
            //External XSD
            __CLR4_4_1101101l9ujsb7h.R.inc(1352);if ((((hasExternalSchemaFile())&&(__CLR4_4_1101101l9ujsb7h.R.iget(1353)!=0|true))||(__CLR4_4_1101101l9ujsb7h.R.iget(1354)==0&false))) {{
                __CLR4_4_1101101l9ujsb7h.R.inc(1355);LOGGER.log("Validate by explicit XSD (" + this.schemaFile.getName() + ") :: "
                        + this.schemaFile.getAbsolutePath(), LogLevel.DEBUG);
                __CLR4_4_1101101l9ujsb7h.R.inc(1356);parser.setProperty("http://java.sun.com/xml/jaxp/properties/schemaLanguage",
                        "http://www.w3.org/2001/XMLSchema");
                __CLR4_4_1101101l9ujsb7h.R.inc(1357);parserFactory.setSchema(SchemaFactory
                        .newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI)
                        .newSchema(schemaFile));
            } }else {__CLR4_4_1101101l9ujsb7h.R.inc(1358);if ((((saxHandler.getSchemaFiles() != null)&&(__CLR4_4_1101101l9ujsb7h.R.iget(1359)!=0|true))||(__CLR4_4_1101101l9ujsb7h.R.iget(1360)==0&false))) {{
                __CLR4_4_1101101l9ujsb7h.R.inc(1361);LOGGER.log("Validate by implicit XSD (" + saxHandler.getSchemaFiles().length + ")",
                        LogLevel.DEBUG);
                __CLR4_4_1101101l9ujsb7h.R.inc(1362);parser.setProperty("http://java.sun.com/xml/jaxp/properties/schemaLanguage",
                        XMLConstants.W3C_XML_SCHEMA_NS_URI);
                __CLR4_4_1101101l9ujsb7h.R.inc(1363);parserFactory.setSchema(SchemaFactory
                        .newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI)
                        .newSchema(saxHandler.getSchemaFiles()));
            }
            }}__CLR4_4_1101101l9ujsb7h.R.inc(1364);parser.parse(new ByteArrayInputStream(xmlContent.getBytes(StandardCharsets.UTF_8)),
                    saxHandler);
            __CLR4_4_1101101l9ujsb7h.R.inc(1365);success = true;
            __CLR4_4_1101101l9ujsb7h.R.inc(1366);LOGGER.log("XML validation successful", LogLevel.DEBUG);
        } catch (Exception ex) {
            __CLR4_4_1101101l9ujsb7h.R.inc(1367);LOGGER.catchException(ex);
        }
        __CLR4_4_1101101l9ujsb7h.R.inc(1368);return success;
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public boolean isWellFormed() {try{__CLR4_4_1101101l9ujsb7h.R.inc(1369);
        __CLR4_4_1101101l9ujsb7h.R.inc(1370);LOGGER.log("xml is wellformed.", LogLevel.DEBUG);
        __CLR4_4_1101101l9ujsb7h.R.inc(1371);return this.wellformed;
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public void resetExternalSchema() {try{__CLR4_4_1101101l9ujsb7h.R.inc(1372);
        __CLR4_4_1101101l9ujsb7h.R.inc(1373);this.schemaFile = null;
        __CLR4_4_1101101l9ujsb7h.R.inc(1374);LOGGER.log("External Schema File is reset to NULL.", LogLevel.DEBUG);
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public void setSchemaFile(final File schema) {try{__CLR4_4_1101101l9ujsb7h.R.inc(1375);
        __CLR4_4_1101101l9ujsb7h.R.inc(1376);if ((((schema == null || !schema.exists())&&(__CLR4_4_1101101l9ujsb7h.R.iget(1377)!=0|true))||(__CLR4_4_1101101l9ujsb7h.R.iget(1378)==0&false))) {{
            __CLR4_4_1101101l9ujsb7h.R.inc(1379);LOGGER.log("External Schema not add Schema because file does not exist.",
                    LogLevel.ERROR);
        } }else {{
            __CLR4_4_1101101l9ujsb7h.R.inc(1380);schemaFile = schema;
            __CLR4_4_1101101l9ujsb7h.R.inc(1381);LOGGER.log(schemaFile.getName() + " schema file added.",
                    LogLevel.DEBUG);
        }
    }}finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    @Override
    public void writeXmlToFile(final String content, final String destinationFile)
            throws IOException {try{__CLR4_4_1101101l9ujsb7h.R.inc(1382);
        __CLR4_4_1101101l9ujsb7h.R.inc(1383);FileUtils.writeStringToFile(content, destinationFile);
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}

    private void parse(final String xml) {try{__CLR4_4_1101101l9ujsb7h.R.inc(1384);
        __CLR4_4_1101101l9ujsb7h.R.inc(1385);wellformed = false;
        __CLR4_4_1101101l9ujsb7h.R.inc(1386);prettyPrint = null;
        __CLR4_4_1101101l9ujsb7h.R.inc(1387);try {
            //Sax
            __CLR4_4_1101101l9ujsb7h.R.inc(1388);saxHandler = new SaxDocumentHandler();
            __CLR4_4_1101101l9ujsb7h.R.inc(1389);parserFactory.setValidating(false);
            __CLR4_4_1101101l9ujsb7h.R.inc(1390);parserFactory.setNamespaceAware(true);
            __CLR4_4_1101101l9ujsb7h.R.inc(1391);parserFactory.setXIncludeAware(true);
            __CLR4_4_1101101l9ujsb7h.R.inc(1392);parser = parserFactory.newSAXParser();
            __CLR4_4_1101101l9ujsb7h.R.inc(1393);parser.setProperty("http://xml.org/sax/properties/lexical-handler", saxHandler);
            __CLR4_4_1101101l9ujsb7h.R.inc(1394);parser.setProperty("http://xml.org/sax/properties/declaration-handler", saxHandler);
            __CLR4_4_1101101l9ujsb7h.R.inc(1395);parser.parse(
                    new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)),
                    saxHandler);
            __CLR4_4_1101101l9ujsb7h.R.inc(1396);wellformed = true;
            __CLR4_4_1101101l9ujsb7h.R.inc(1397);prettyPrint = saxHandler.prettyPrintXml();
        } catch (Exception ex) {
            __CLR4_4_1101101l9ujsb7h.R.inc(1398);LOGGER.log("PARSING EXCEPTION", LogLevel.WARN);
            __CLR4_4_1101101l9ujsb7h.R.inc(1399);LOGGER.catchException(ex);
        }
        __CLR4_4_1101101l9ujsb7h.R.inc(1400);parser.reset();
    }finally{__CLR4_4_1101101l9ujsb7h.R.flushNeeded();}}
}
