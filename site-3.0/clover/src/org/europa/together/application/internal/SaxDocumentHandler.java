/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application.internal;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.StringUtils;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.ext.DefaultHandler2;

/**
 * This class extends the SAX2 base handler class to support the SAX2
 * <b>LexicalHandler</b>, <b>DeclHandler</b>, and <b>EntityResolver2</b>
 * extensions.
 */
public class SaxDocumentHandler extends DefaultHandler2 {public static class __CLR4_4_1164164ldd9g0ud{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1691,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(SaxDocumentHandler.class);

    private StringBuilder formattedXml
            = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
    private StringBuilder inlineDtd = new StringBuilder();

    private final List<String> namespace = new ArrayList<>();
    private int level = 0;
    private boolean isTagOpend = false;
    private boolean hasInineDtd = false;
    private Source[] schematList = null;

    /**
     * Constructor.
     */
    public SaxDocumentHandler() {
        super();__CLR4_4_1164164ldd9g0ud.R.inc(1517);try{__CLR4_4_1164164ldd9g0ud.R.inc(1516);
        __CLR4_4_1164164ldd9g0ud.R.inc(1518);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    /**
     * Simple XML Beautifier.
     *
     * @return xmlBeautified as String
     */
    public String prettyPrintXml() {try{__CLR4_4_1164164ldd9g0ud.R.inc(1519);
        __CLR4_4_1164164ldd9g0ud.R.inc(1520);return this.formattedXml.toString();
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    /**
     * Return all parsed Schema files in a SchemaFactory for validation.
     *
     * @return schemata as SchemaFactory
     */
    public Source[] getSchemaFiles() {try{__CLR4_4_1164164ldd9g0ud.R.inc(1521);
        __CLR4_4_1164164ldd9g0ud.R.inc(1522);Source[] copy = null;
        __CLR4_4_1164164ldd9g0ud.R.inc(1523);if ((((this.schematList != null)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1524)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1525)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1526);copy = this.schematList.clone();
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1527);return copy;
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void startDocument() throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1528);
        __CLR4_4_1164164ldd9g0ud.R.inc(1529);LOGGER.log("SAX DefaultHandler start to parse Document.", LogLevel.DEBUG);
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void endDocument() throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1530);
        __CLR4_4_1164164ldd9g0ud.R.inc(1531);this.formattedXml.append("\n");
        __CLR4_4_1164164ldd9g0ud.R.inc(1532);LOGGER.log("SAX DefaultHandler finish to parse Document.", LogLevel.DEBUG);
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void startPrefixMapping(final String prefix, final String uri)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1533);
        __CLR4_4_1164164ldd9g0ud.R.inc(1534);this.namespace.add(" xmlns:" + prefix + "=\"" + uri + "\" \n");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void startDTD(final String name, final String publicId, final String systemId)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1535);

        __CLR4_4_1164164ldd9g0ud.R.inc(1536);this.formattedXml.append("\n<!DOCTYPE ")
                .append(name);

        __CLR4_4_1164164ldd9g0ud.R.inc(1537);if ((((!StringUtils.isEmpty(publicId))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1538)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1539)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1540);this.formattedXml.append(" PUBLIC \"")
                    .append(publicId).append("\"");
        }

        }__CLR4_4_1164164ldd9g0ud.R.inc(1541);if ((((!StringUtils.isEmpty(systemId))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1542)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1543)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1544);this.formattedXml.append(" SYSTEM \"")
                    .append(systemId).append("\"");
        }

        }__CLR4_4_1164164ldd9g0ud.R.inc(1545);if ((((StringUtils.isEmpty(publicId) && StringUtils.isEmpty(systemId))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1546)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1547)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1548);this.formattedXml.append(" [\n");
            __CLR4_4_1164164ldd9g0ud.R.inc(1549);this.hasInineDtd = true;
        }
    }}finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void endDTD() throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1550);

        __CLR4_4_1164164ldd9g0ud.R.inc(1551);if ((((this.hasInineDtd)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1552)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1553)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1554);this.formattedXml.append(inlineDtd).append("]");
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1555);this.formattedXml.append(">");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void elementDecl(final String name, final String model)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1556);

        __CLR4_4_1164164ldd9g0ud.R.inc(1557);this.inlineDtd.append("    <!ELEMENT ")
                .append(name)
                .append(" ")
                .append(model)
                .append(">\n");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void attributeDecl(final String eName, final String aName, final String type,
            final String mode, final String value) throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1558);

        __CLR4_4_1164164ldd9g0ud.R.inc(1559);this.inlineDtd.append("    <!ATTLIST ")
                .append(eName).append(" ")
                .append(aName).append(" ")
                .append(type).append(" ")
                .append(mode);
        __CLR4_4_1164164ldd9g0ud.R.inc(1560);if ((((!StringUtils.isEmpty(value))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1561)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1562)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1563);this.inlineDtd.append(" ").append(value);
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1564);this.inlineDtd.append(">\n");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void startCDATA() throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1565);

        __CLR4_4_1164164ldd9g0ud.R.inc(1566);if ((((this.level == 0)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1567)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1568)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1569);this.formattedXml.append("\n");
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1570);if ((((this.level >= 1)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1571)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1572)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1573);this.formattedXml.append("\n");
            __CLR4_4_1164164ldd9g0ud.R.inc(1574);for (int i = 0; (((i < this.level)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1575)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1576)==0&false)); i++) {{
                __CLR4_4_1164164ldd9g0ud.R.inc(1577);this.formattedXml.append("    ");
            }
        }}
        }__CLR4_4_1164164ldd9g0ud.R.inc(1578);this.formattedXml.append("<![CDATA[");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void endCDATA() throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1579);
        __CLR4_4_1164164ldd9g0ud.R.inc(1580);this.formattedXml.append("]]>");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void startElement(final String uri, final String localName, final String qName,
            final Attributes attributes) throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1581);

        //TAG
        __CLR4_4_1164164ldd9g0ud.R.inc(1582);this.formattedXml.append("\n");
        __CLR4_4_1164164ldd9g0ud.R.inc(1583);for (int i = 0; (((i < level)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1584)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1585)==0&false)); i++) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1586);this.formattedXml.append("    ");
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1587);this.formattedXml.append("<").append(qName);

        //NAMESPACE
        __CLR4_4_1164164ldd9g0ud.R.inc(1588);if ((((this.level == 0)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1589)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1590)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1591);this.processNamespace(qName, attributes);
        }

        //ATTRIBUTES
        }__CLR4_4_1164164ldd9g0ud.R.inc(1592);if ((((attributes != null && attributes.getLength() != 0)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1593)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1594)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1595);for (int i = 0; (((i < attributes.getLength())&&(__CLR4_4_1164164ldd9g0ud.R.iget(1596)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1597)==0&false)); i++) {{

                __CLR4_4_1164164ldd9g0ud.R.inc(1598);this.formattedXml.append(" ")
                        .append(attributes.getQName(i))
                        .append("=\"")
                        .append(attributes.getValue(i))
                        .append("\"");
            }
        }}

        //CLOSE
        }__CLR4_4_1164164ldd9g0ud.R.inc(1599);this.formattedXml.append(">");
        __CLR4_4_1164164ldd9g0ud.R.inc(1600);this.level++;
        __CLR4_4_1164164ldd9g0ud.R.inc(1601);this.isTagOpend = true;
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void endElement(final String uri, final String localName, final String qName)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1602);

        __CLR4_4_1164164ldd9g0ud.R.inc(1603);if ((((!isTagOpend)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1604)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1605)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1606);this.formattedXml.append("\n");
            __CLR4_4_1164164ldd9g0ud.R.inc(1607);for (int i = 1; (((i < this.level)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1608)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1609)==0&false)); i++) {{
                __CLR4_4_1164164ldd9g0ud.R.inc(1610);this.formattedXml.append("    ");
            }
        }} }else {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1611);this.isTagOpend = false;
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1612);this.formattedXml.append("</").append(qName).append(">");
        __CLR4_4_1164164ldd9g0ud.R.inc(1613);this.level--;
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void characters(final char[] ch, final int start, final int length)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1614);

        __CLR4_4_1164164ldd9g0ud.R.inc(1615);String characters = new String(ch, start, length).trim();
        __CLR4_4_1164164ldd9g0ud.R.inc(1616);this.formattedXml.append(characters.trim());
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void comment(final char[] ch, final int start, final int length)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1617);

        __CLR4_4_1164164ldd9g0ud.R.inc(1618);if ((((this.level == 0)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1619)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1620)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1621);this.formattedXml.append("\n");
        }
        }__CLR4_4_1164164ldd9g0ud.R.inc(1622);if ((((this.level >= 1)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1623)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1624)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1625);this.formattedXml.append("\n");
            __CLR4_4_1164164ldd9g0ud.R.inc(1626);for (int i = 0; (((i < this.level)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1627)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1628)==0&false)); i++) {{
                __CLR4_4_1164164ldd9g0ud.R.inc(1629);this.formattedXml.append("    ");
            }
        }}

        }__CLR4_4_1164164ldd9g0ud.R.inc(1630);String comments = new String(ch, start, length).trim();
        __CLR4_4_1164164ldd9g0ud.R.inc(1631);this.formattedXml.append("<!-- ")
                .append(comments)
                .append(" -->");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void warning(final SAXParseException ex)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1632);
        __CLR4_4_1164164ldd9g0ud.R.inc(1633);LOGGER.log("SAX LexicalParser: " + ex.getMessage(), LogLevel.WARN);
        __CLR4_4_1164164ldd9g0ud.R.inc(1634);throw new SAXException("SAX Validation Error");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void error(final SAXParseException ex)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1635);
        __CLR4_4_1164164ldd9g0ud.R.inc(1636);LOGGER.log("SAX LexicalParser: " + ex.getMessage(), LogLevel.ERROR);
        __CLR4_4_1164164ldd9g0ud.R.inc(1637);throw new SAXException("SAX Validation Error");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    @Override
    public void fatalError(final SAXParseException ex)
            throws SAXException {try{__CLR4_4_1164164ldd9g0ud.R.inc(1638);
        __CLR4_4_1164164ldd9g0ud.R.inc(1639);LOGGER.log("SAX LexicalParser: " + ex.getMessage(), LogLevel.ERROR);
        __CLR4_4_1164164ldd9g0ud.R.inc(1640);throw new SAXException("SAX Validation Error");
    }finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}

    private void processNamespace(final String qName, final Attributes attributes) {try{__CLR4_4_1164164ldd9g0ud.R.inc(1641);
        __CLR4_4_1164164ldd9g0ud.R.inc(1642);if ((((attributes.getLength() > 0)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1643)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1644)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1645);try {
                //Extract XSD Files
                __CLR4_4_1164164ldd9g0ud.R.inc(1646);String[] xsdExtraction = attributes.getValue(0).split(" ");
                __CLR4_4_1164164ldd9g0ud.R.inc(1647);List<String> schemaList = new ArrayList<>();
                __CLR4_4_1164164ldd9g0ud.R.inc(1648);StringBuilder attribute = new StringBuilder();
                __CLR4_4_1164164ldd9g0ud.R.inc(1649);attribute.append("Scanned Attributes: ");
                __CLR4_4_1164164ldd9g0ud.R.inc(1650);for (String schema : xsdExtraction) {{
                    __CLR4_4_1164164ldd9g0ud.R.inc(1651);if ((((!StringUtils.isEmpty(schema))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1652)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1653)==0&false))) {{
                        __CLR4_4_1164164ldd9g0ud.R.inc(1654);attribute.append("\n\t");
                        __CLR4_4_1164164ldd9g0ud.R.inc(1655);attribute.append(schema);
                        __CLR4_4_1164164ldd9g0ud.R.inc(1656);if ((((schema.endsWith(".xsd"))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1657)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1658)==0&false))) {{
                            __CLR4_4_1164164ldd9g0ud.R.inc(1659);schemaList.add(schema);
                        }
                    }}
                }}
                }__CLR4_4_1164164ldd9g0ud.R.inc(1660);LOGGER.log(attribute.toString(), LogLevel.TRACE);
                __CLR4_4_1164164ldd9g0ud.R.inc(1661);int schemaCount = schemaList.size();
                __CLR4_4_1164164ldd9g0ud.R.inc(1662);LOGGER.log(schemaCount + " XSD Schemata file(s) extracted.", LogLevel.DEBUG);

                //Create XSD Sources
                __CLR4_4_1164164ldd9g0ud.R.inc(1663);this.schematList = new Source[schemaCount];
                __CLR4_4_1164164ldd9g0ud.R.inc(1664);int count = 0;
                __CLR4_4_1164164ldd9g0ud.R.inc(1665);for (int i = 0; (((i < schemaCount)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1666)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1667)==0&false)); i++) {{

                    __CLR4_4_1164164ldd9g0ud.R.inc(1668);String resource = schemaList.get(count);

                    __CLR4_4_1164164ldd9g0ud.R.inc(1669);if ((((resource.contains("http"))&&(__CLR4_4_1164164ldd9g0ud.R.iget(1670)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1671)==0&false))) {{

                        __CLR4_4_1164164ldd9g0ud.R.inc(1672);schematList[count] = new StreamSource(resource);
                        __CLR4_4_1164164ldd9g0ud.R.inc(1673);LOGGER.log("ADD URL: " + schemaList.get(count), LogLevel.DEBUG);
                    } }else {{
                        __CLR4_4_1164164ldd9g0ud.R.inc(1674);schematList[count] = new StreamSource(new File(resource));
                        __CLR4_4_1164164ldd9g0ud.R.inc(1675);LOGGER.log("ADD FILE: " + schemaList.get(count), LogLevel.DEBUG);
                    }

                    }__CLR4_4_1164164ldd9g0ud.R.inc(1676);count++;
                }
                }__CLR4_4_1164164ldd9g0ud.R.inc(1677);LOGGER.log(schematList.length + " Elements added to schemata[]", LogLevel.DEBUG);

            } catch (Exception ex) {
                __CLR4_4_1164164ldd9g0ud.R.inc(1678);LOGGER.catchException(ex);
            }
        }

        }__CLR4_4_1164164ldd9g0ud.R.inc(1679);int space = qName.length() + 1;
        __CLR4_4_1164164ldd9g0ud.R.inc(1680);if ((((this.namespace != null && this.namespace.size() > 0)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1681)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1682)==0&false))) {{
            __CLR4_4_1164164ldd9g0ud.R.inc(1683);for (int x = 0; (((x < this.namespace.size())&&(__CLR4_4_1164164ldd9g0ud.R.iget(1684)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1685)==0&false)); x++) {{
                __CLR4_4_1164164ldd9g0ud.R.inc(1686);this.formattedXml.append(this.namespace.get(x));
                __CLR4_4_1164164ldd9g0ud.R.inc(1687);for (int i = 0; (((i < space)&&(__CLR4_4_1164164ldd9g0ud.R.iget(1688)!=0|true))||(__CLR4_4_1164164ldd9g0ud.R.iget(1689)==0&false)); i++) {{
                    __CLR4_4_1164164ldd9g0ud.R.inc(1690);this.formattedXml.append(" ");
                }
            }}
        }}
    }}finally{__CLR4_4_1164164ldd9g0ud.R.flushNeeded();}}
}
