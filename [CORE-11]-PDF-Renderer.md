# PdfRenderer

@**since**: 1.0 > @**api-version**: 2.0 > **Dependencies**: itextpdf

Files:

* **API Interface** org.europa.together.business.[PdfRenderer](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/PdfRenderer.java)
* **Implementation** org.europa.together.application.[ITextRenderer](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/ITextRenderer.java)

---

The implementation of this PDF generator is very basic and the usage is also simple. It allows to generate an PDF from an HTML String. The Result is a Document in the European Norm Size A4. With this functionality you are be able to render PDF in your Application for Billing or other Reports.

**Sample:**

```java
String html = "<h1>My First PDF Document</h1 > <p>"
                + StringUtils.generateLoremIpsum(0) + "</p>";

PdfRenderer pdf = new ITextRenderer();
pdf.setAuthor("John Doe");
pdf.setKeywords("John, Doe");
pdf.setSubject("Document Subject");
pdf.setTitle("MyTitle");

pdf.renderDocumentFromHtml("test.pdf", html);
```