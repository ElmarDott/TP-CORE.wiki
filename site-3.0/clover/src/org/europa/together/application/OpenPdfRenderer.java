/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import com.lowagie.text.pdf.PdfStamper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.europa.together.application.internal.PdfDocument;
import org.europa.together.application.internal.PdfReplacedElementFactory;
import org.europa.together.business.Logger;
import org.europa.together.business.PdfRenderer;
import org.europa.together.domain.LogLevel;
import org.springframework.stereotype.Repository;
import org.xhtmlrenderer.layout.SharedContext;
import org.xhtmlrenderer.pdf.ITextRenderer;

/**
 * Implementation of a simple PDF Renderer.
 * <br>
 * https://knpcode.com/java-programs/generating-pdf-java-using-openpdf-tutorial/#HelloWorldOpenPDF
 */
@Repository
public class OpenPdfRenderer implements PdfRenderer {public static class __CLR4_4_1ututl9ujsb6s{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,1160,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 11L;
    private static final Logger LOGGER = new LogbackLogger(OpenPdfRenderer.class);

    private String title = "";
    private String subject = "";
    private String author = "";
    private String keywords = "";

    @Override
    public PdfDocument loadDocument(final File pdfDocument)
            throws IOException {try{__CLR4_4_1ututl9ujsb6s.R.inc(1109);
        __CLR4_4_1ututl9ujsb6s.R.inc(1110);return new PdfDocument(pdfDocument.getAbsolutePath());
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public void writeDocument(final PdfDocument pdf, final String destination)
            throws IOException, FileNotFoundException {try{__CLR4_4_1ututl9ujsb6s.R.inc(1111);
        __CLR4_4_1ututl9ujsb6s.R.inc(1112);PdfStamper pdfStamper = new PdfStamper(pdf, new FileOutputStream(destination));
        __CLR4_4_1ututl9ujsb6s.R.inc(1113);pdfStamper.close();
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public PdfDocument removePage(final PdfDocument pdf, final int... pages)
            throws IOException {try{__CLR4_4_1ututl9ujsb6s.R.inc(1114);
        __CLR4_4_1ututl9ujsb6s.R.inc(1115);PdfDocument newPDF = new PdfDocument(pdf);
        __CLR4_4_1ututl9ujsb6s.R.inc(1116);int pagesTotal = newPDF.getNumberOfPages();
        __CLR4_4_1ututl9ujsb6s.R.inc(1117);List<Integer> allPages = new ArrayList<>(pagesTotal);
        __CLR4_4_1ututl9ujsb6s.R.inc(1118);for (int i = 1; (((i <= pagesTotal)&&(__CLR4_4_1ututl9ujsb6s.R.iget(1119)!=0|true))||(__CLR4_4_1ututl9ujsb6s.R.iget(1120)==0&false)); i++) {{
            __CLR4_4_1ututl9ujsb6s.R.inc(1121);allPages.add(i);
        }
        }__CLR4_4_1ututl9ujsb6s.R.inc(1122);for (Integer page : pages) {{
            __CLR4_4_1ututl9ujsb6s.R.inc(1123);allPages.remove(page);
        }
        }__CLR4_4_1ututl9ujsb6s.R.inc(1124);newPDF.selectPages(allPages);
        __CLR4_4_1ututl9ujsb6s.R.inc(1125);LOGGER.log("Document contains " + newPDF.getNumberOfPages() + " Pages",
                LogLevel.DEBUG);
        __CLR4_4_1ututl9ujsb6s.R.inc(1126);return newPDF;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public void renderDocumentFromHtml(final String file, final String template)
            throws FileNotFoundException {try{__CLR4_4_1ututl9ujsb6s.R.inc(1127);
        __CLR4_4_1ututl9ujsb6s.R.inc(1128);StringBuilder html = new StringBuilder();
        __CLR4_4_1ututl9ujsb6s.R.inc(1129);html.append("<html>")
                .append("<head>")
                .append("<meta charset=\"UTF-8\">")
                .append("<title>" + getTitle() + "</title>")
                .append("<meta name=\"author\" content=\"" + getAuthor() + "\">")
                .append("<meta name=\"subject\" content=\"" + getSubject() + "\">")
                .append("<meta name=\"keywords\" content=\"" + getKeywords() + "\">")
                .append("<style>")
                .append("@page {size: 21cm 29.7cm; margin: 20mm 20mm 20mm 20mm;}")
                .append("</style>")
                .append("</head>")
                .append("<body>")
                .append(template)
                .append("</body></html>");
        __CLR4_4_1ututl9ujsb6s.R.inc(1130);ITextRenderer renderer = new ITextRenderer();
        __CLR4_4_1ututl9ujsb6s.R.inc(1131);SharedContext sharedContext = renderer.getSharedContext();
        __CLR4_4_1ututl9ujsb6s.R.inc(1132);sharedContext.setPrint(true);
        __CLR4_4_1ututl9ujsb6s.R.inc(1133);sharedContext.setInteractive(false);
        __CLR4_4_1ututl9ujsb6s.R.inc(1134);sharedContext.setReplacedElementFactory(new PdfReplacedElementFactory());
        __CLR4_4_1ututl9ujsb6s.R.inc(1135);sharedContext.getTextRenderer().setSmoothingThreshold(0);
        __CLR4_4_1ututl9ujsb6s.R.inc(1136);renderer.setDocumentFromString(createWellFormedHtml(html.toString()));
        __CLR4_4_1ututl9ujsb6s.R.inc(1137);renderer.layout();
        __CLR4_4_1ututl9ujsb6s.R.inc(1138);OutputStream os = new FileOutputStream(file);
        __CLR4_4_1ututl9ujsb6s.R.inc(1139);renderer.createPDF(os);
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter / Setter">
    @Override
    public void setAuthor(final String author) {try{__CLR4_4_1ututl9ujsb6s.R.inc(1140);
        __CLR4_4_1ututl9ujsb6s.R.inc(1141);this.author = author;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public void setKeywords(final String keywords) {try{__CLR4_4_1ututl9ujsb6s.R.inc(1142);
        __CLR4_4_1ututl9ujsb6s.R.inc(1143);this.keywords = keywords;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public void setSubject(final String subject) {try{__CLR4_4_1ututl9ujsb6s.R.inc(1144);
        __CLR4_4_1ututl9ujsb6s.R.inc(1145);this.subject = subject;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public void setTitle(final String title) {try{__CLR4_4_1ututl9ujsb6s.R.inc(1146);
        __CLR4_4_1ututl9ujsb6s.R.inc(1147);this.title = title;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public String getAuthor() {try{__CLR4_4_1ututl9ujsb6s.R.inc(1148);
        __CLR4_4_1ututl9ujsb6s.R.inc(1149);return author;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public String getKeywords() {try{__CLR4_4_1ututl9ujsb6s.R.inc(1150);
        __CLR4_4_1ututl9ujsb6s.R.inc(1151);return keywords;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public String getSubject() {try{__CLR4_4_1ututl9ujsb6s.R.inc(1152);
        __CLR4_4_1ututl9ujsb6s.R.inc(1153);return subject;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}

    @Override
    public String getTitle() {try{__CLR4_4_1ututl9ujsb6s.R.inc(1154);
        __CLR4_4_1ututl9ujsb6s.R.inc(1155);return title;
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}
    //</editor-fold>

    private String createWellFormedHtml(final String html) {try{__CLR4_4_1ututl9ujsb6s.R.inc(1156);
        __CLR4_4_1ututl9ujsb6s.R.inc(1157);org.jsoup.nodes.Document content = org.jsoup.Jsoup.parse(html, "UTF-8");
        __CLR4_4_1ututl9ujsb6s.R.inc(1158);content.outputSettings().syntax(
                org.jsoup.nodes.Document.OutputSettings.Syntax.xml);
        __CLR4_4_1ututl9ujsb6s.R.inc(1159);return content.html();
    }finally{__CLR4_4_1ututl9ujsb6s.R.flushNeeded();}}
}
