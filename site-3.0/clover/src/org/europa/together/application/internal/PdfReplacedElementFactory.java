/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application.internal;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.w3c.dom.Element;
import org.xhtmlrenderer.extend.FSImage;
import org.xhtmlrenderer.extend.ReplacedElement;
import org.xhtmlrenderer.extend.ReplacedElementFactory;
import org.xhtmlrenderer.extend.UserAgentCallback;
import org.xhtmlrenderer.layout.LayoutContext;
import org.xhtmlrenderer.pdf.ITextFSImage;
import org.xhtmlrenderer.pdf.ITextImageElement;
import org.xhtmlrenderer.render.BlockBox;
import org.xhtmlrenderer.simple.extend.FormSubmissionListener;
import com.lowagie.text.BadElementException;
import com.lowagie.text.Image;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.FileUtils;

/**
 * Helper class to replace elements f\u00fcrm HTML content to include them in PDF.
 */
public class PdfReplacedElementFactory implements ReplacedElementFactory {public static class __CLR4_4_1152152ldd9g0u0{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1516,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(PdfReplacedElementFactory.class);

    private final int height = 250;
    private final int width = 150;

    @Override
    public ReplacedElement createReplacedElement(final LayoutContext c, final BlockBox box,
            final UserAgentCallback uac, final int cssWidth, final int cssHeight) {try{__CLR4_4_1152152ldd9g0u0.R.inc(1478);
        __CLR4_4_1152152ldd9g0u0.R.inc(1479);Element e = box.getElement();
        __CLR4_4_1152152ldd9g0u0.R.inc(1480);if ((((e == null)&&(__CLR4_4_1152152ldd9g0u0.R.iget(1481)!=0|true))||(__CLR4_4_1152152ldd9g0u0.R.iget(1482)==0&false))) {{
            __CLR4_4_1152152ldd9g0u0.R.inc(1483);return null;
        }
        }__CLR4_4_1152152ldd9g0u0.R.inc(1484);String nodeName = e.getNodeName();
        __CLR4_4_1152152ldd9g0u0.R.inc(1485);if ((((nodeName.equals("img"))&&(__CLR4_4_1152152ldd9g0u0.R.iget(1486)!=0|true))||(__CLR4_4_1152152ldd9g0u0.R.iget(1487)==0&false))) {{
            __CLR4_4_1152152ldd9g0u0.R.inc(1488);String imagePath = e.getAttribute("src");
            __CLR4_4_1152152ldd9g0u0.R.inc(1489);LOGGER.log("imagePath-- " + imagePath.substring(imagePath.indexOf("/") + 1),
                    LogLevel.DEBUG);
            __CLR4_4_1152152ldd9g0u0.R.inc(1490);FSImage fsImage;
            __CLR4_4_1152152ldd9g0u0.R.inc(1491);try {
                __CLR4_4_1152152ldd9g0u0.R.inc(1492);fsImage = getImageInstance(imagePath);
            } catch (BadElementException e1) {
                __CLR4_4_1152152ldd9g0u0.R.inc(1493);fsImage = null;
            } catch (IOException e1) {
                __CLR4_4_1152152ldd9g0u0.R.inc(1494);fsImage = null;
            }
            __CLR4_4_1152152ldd9g0u0.R.inc(1495);if ((((fsImage != null)&&(__CLR4_4_1152152ldd9g0u0.R.iget(1496)!=0|true))||(__CLR4_4_1152152ldd9g0u0.R.iget(1497)==0&false))) {{
                __CLR4_4_1152152ldd9g0u0.R.inc(1498);if ((((cssWidth != -1 || cssHeight != -1)&&(__CLR4_4_1152152ldd9g0u0.R.iget(1499)!=0|true))||(__CLR4_4_1152152ldd9g0u0.R.iget(1500)==0&false))) {{
                    __CLR4_4_1152152ldd9g0u0.R.inc(1501);fsImage.scale(cssWidth, cssHeight);
                } }else {{
                    __CLR4_4_1152152ldd9g0u0.R.inc(1502);fsImage.scale(height, width);
                }
                }__CLR4_4_1152152ldd9g0u0.R.inc(1503);return new ITextImageElement(fsImage);
            }
        }}
        }__CLR4_4_1152152ldd9g0u0.R.inc(1504);return null;
    }finally{__CLR4_4_1152152ldd9g0u0.R.flushNeeded();}}

    private FSImage getImageInstance(final String imagePath)
            throws IOException, BadElementException {try{__CLR4_4_1152152ldd9g0u0.R.inc(1505);
        __CLR4_4_1152152ldd9g0u0.R.inc(1506);InputStream input = null;
        __CLR4_4_1152152ldd9g0u0.R.inc(1507);FSImage fsImage;
        // Removing "../" from image path like "../images/ExceptionPropagation.png"
        __CLR4_4_1152152ldd9g0u0.R.inc(1508);input = new FileInputStream(getClass().getClassLoader().getResource(
                imagePath.substring(imagePath.indexOf("/") + 1)).getFile());
        __CLR4_4_1152152ldd9g0u0.R.inc(1509);final byte[] bytes = FileUtils.inputStreamToByteArray(input);
        __CLR4_4_1152152ldd9g0u0.R.inc(1510);final Image image = Image.getInstance(bytes);
        __CLR4_4_1152152ldd9g0u0.R.inc(1511);fsImage = new ITextFSImage(image);
        __CLR4_4_1152152ldd9g0u0.R.inc(1512);return fsImage;
    }finally{__CLR4_4_1152152ldd9g0u0.R.flushNeeded();}}

    @Override
    public void reset() {try{__CLR4_4_1152152ldd9g0u0.R.inc(1513);
        // Auto-generated method stub
    }finally{__CLR4_4_1152152ldd9g0u0.R.flushNeeded();}}

    @Override
    public void remove(final Element e) {try{__CLR4_4_1152152ldd9g0u0.R.inc(1514);
        // Auto-generated method stub
    }finally{__CLR4_4_1152152ldd9g0u0.R.flushNeeded();}}

    @Override
    public void setFormSubmissionListener(final FormSubmissionListener listener) {try{__CLR4_4_1152152ldd9g0u0.R.inc(1515);
        // Auto-generated method stub
    }finally{__CLR4_4_1152152ldd9g0u0.R.flushNeeded();}}
}
