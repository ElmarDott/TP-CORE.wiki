# XmlTools

@**since**: 1.0 > @**api-version**: 2.0 > **Dependencies**: xerces

Files:

* **API Interface** org.europa.together.business.[XmlTools](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/XmlTools.java)
* **Implementation** org.europa.together.application.[SaxTools](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/SaxTools.java)
* **Helper** org.europa.together.application.[SaxDocumentHandler](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/SaxDocumentHandler.java)

---

XML Tools is a SAX based implementation to handle XML Files. The main features are test for well formed and validation against an XML Grammar. The validation supports Document Type Definition (DTD) and XML Schema (XSD). The validation mechanism distinguish the following ways:

* in the document included DTD
* an external in the document referenced DTD (FilePath)
* an remote in the document referenced DTD (URL)
* in the document included XSD [will fail, because is not XML Stadard]
* an external in the document referenced XSD (FilePath)
* an remote in the document referenced XSD (URL)
* multiple in the documend referenced XSD (URL)
* mixted documents with DTD and XSD [will fail, because is not XML Stadard]

Well formed documents are not inevitably valid. Well Formated secure that XML documents follow the rules of correctness. A valid XML means that the data structure of the document fit by the given grammar. For a correct parsing it is necessary that the document is well formed. The checks for valid and well formed XML are extremely helpful by storing new XML Documents without failures.

Another section of dealing with XML is data transformation with XSLT. The XML Tools contains a simple functionality who transform XML by a given XSLT.

The third main topic of XML handling are solutions to format documents. Formating has two different aspects. One is a better human readable structure and the other is a optimized representation for a fast and efficient computing. The function shrink() removes all Comments and whitespace e. g. line breaks to reduce the file size to an minimum. This can save important network resources in the context of Java Message Services (JMS) in SOA applications.

**Sample:**

```java
XmlTools xmlTools = new SaxTools();

String xmlContent 
       = xmlTools.parseXmlFile(new File("test.xml"));
String xmlFormatted
       = xmlTools.prettyPrintXml();

// test if is well formed
xmlTools.isWellFormed();

// test if is valid
xmlTools.isValid();

//add an explicit schema file
xmlTools.setSchemaFile(new File("simple.xsd"));
xmlTools.isValid();
```