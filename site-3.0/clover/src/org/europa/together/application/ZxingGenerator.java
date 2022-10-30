/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import org.europa.together.business.Logger;
import org.europa.together.business.QrCodeGenerator;
import org.europa.together.domain.LogLevel;
import org.springframework.stereotype.Repository;

/**
 * Implementation of the QR Code Generator.
 */
@Repository
public class ZxingGenerator implements QrCodeGenerator {public static class __CLR4_4_113t13tl9ujsb80{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,1474,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 7L;
    private static final Logger LOGGER = new LogbackLogger(ZxingGenerator.class);

    private final String charset;
    private int dimensionHeight;
    private int dimensionWidth;
    private String fileOutputPath;
    private final Map<EncodeHintType, Object> errorMap = new HashMap<>();

    /**
     * Constructor.
     */
    public ZxingGenerator() {try{__CLR4_4_113t13tl9ujsb80.R.inc(1433);
        __CLR4_4_113t13tl9ujsb80.R.inc(1434);errorMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
        __CLR4_4_113t13tl9ujsb80.R.inc(1435);charset = "UTF-8";
        __CLR4_4_113t13tl9ujsb80.R.inc(1436);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public void setup(final String fileOutputPath, final int dimensions) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1437);
        __CLR4_4_113t13tl9ujsb80.R.inc(1438);this.dimensionHeight = dimensions;
        __CLR4_4_113t13tl9ujsb80.R.inc(1439);this.dimensionWidth = dimensions;
        __CLR4_4_113t13tl9ujsb80.R.inc(1440);this.fileOutputPath = fileOutputPath;
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public String generateDataForvCard(final Map<String, String> contact) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1441);
        __CLR4_4_113t13tl9ujsb80.R.inc(1442);String data = null;
        __CLR4_4_113t13tl9ujsb80.R.inc(1443);if ((((contact == null || contact.isEmpty())&&(__CLR4_4_113t13tl9ujsb80.R.iget(1444)!=0|true))||(__CLR4_4_113t13tl9ujsb80.R.iget(1445)==0&false))) {{
            __CLR4_4_113t13tl9ujsb80.R.inc(1446);LOGGER.log("Contact information are empty.", LogLevel.WARN);
        } }else {{
            __CLR4_4_113t13tl9ujsb80.R.inc(1447);LocalDateTime now = LocalDateTime.now();
            __CLR4_4_113t13tl9ujsb80.R.inc(1448);String dateStr
                    = now.format(DateTimeFormatter.ofPattern("yyyy-mm-dd hh:mm:ss"));
            __CLR4_4_113t13tl9ujsb80.R.inc(1449);data = "BEGIN:VCARD\n VERSION:3.0\n PROFILE:VCARD\n"
                    + "N:" + contact.get("name") + ";"
                    + contact.get("surname") + ";;" + contact.get("gender") + ";\n"
                    + "FN:" + contact.get("surname") + " " + contact.get("name") + "\n"
                    + "ORG:" + contact.get("organization") + "\n"
                    + "TITLE:" + contact.get("title") + "\n"
                    + "TEL;TYPE=WORK,CELL:" + contact.get("work-mobile") + "\n"
                    + "TEL;TYPE=WORK,VOICE:" + contact.get("work-phone") + "\n"
                    + "TEL;TYPE=HOME,CELL:" + contact.get("home-mobile") + "\n"
                    + "TEL;TYPE=HOME,VOICE:" + contact.get("home-phone") + "\n"
                    + "ADR;TYPE=WORK,PREF:;;" + contact.get("home-street") + ";"
                    + contact.get("home-city") + ";" + contact.get("home-state") + ";"
                    + contact.get("home-zipcode") + ";" + contact.get("home-country") + "\n"
                    + "LABEL;TYPE=WORK,PREF:" + contact.get("work-street") + "\\n"
                    + contact.get("work-city") + "\\, " + contact.get("work-state") + " "
                    + contact.get("work-zipcode") + "\\n " + contact.get("work-country") + "\n"
                    + "ADR;TYPE=WORK,PREF:;;" + contact.get("work-street") + ";"
                    + contact.get("work-city") + ";" + contact.get("work-state") + ";"
                    + contact.get("work-zipcode") + ";" + contact.get("work-country") + "\n"
                    + "ADR;TYPE=HOME:;;" + contact.get("home-street") + ";"
                    + contact.get("home-city") + ";" + contact.get("home-state") + ";"
                    + contact.get("home-zipcode") + ";" + contact.get("home-country") + "\n"
                    + "LABEL;TYPE=HOME:" + contact.get("home-street") + "\\n"
                    + contact.get("home-city") + "\\, " + contact.get("home-state") + " "
                    + contact.get("home-zipcode") + "\\n " + contact.get("home-country") + "\n"
                    + "URL:" + contact.get("homepage") + "\n"
                    + "EMAIL:" + contact.get("e-mail") + "\n"
                    + "REV:" + dateStr + "\nEND:VCARD";
        }
        }__CLR4_4_113t13tl9ujsb80.R.inc(1450);return data;
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public String generateDataForCalendarEvent(final String event,
            final ZonedDateTime start, final ZonedDateTime end) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1451);
        __CLR4_4_113t13tl9ujsb80.R.inc(1452);String data = "BEGIN:VEVENT\n"
                + "SUMMARY:" + event
                + "\n DTSTART:" + start.format(DateTimeFormatter.ofPattern("yyyy-mm-dd hh:mm:ss"))
                + "\n DTEND: " + end.format(DateTimeFormatter.ofPattern("yyyy-mm-dd hh:mm:ss"))
                + "\n END:VEVENT";
        __CLR4_4_113t13tl9ujsb80.R.inc(1453);return data;
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public String generateDataForUrl(final String url) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1454);
        __CLR4_4_113t13tl9ujsb80.R.inc(1455);String data = url.replace("//", "");
        __CLR4_4_113t13tl9ujsb80.R.inc(1456);return "URLTO:" + data;
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public String generateDataForGeoLocation(final String latitude, final String longitude) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1457);
        __CLR4_4_113t13tl9ujsb80.R.inc(1458);return "geo:" + latitude + "," + longitude + ",100";
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public boolean encode(final String data) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1459);
        __CLR4_4_113t13tl9ujsb80.R.inc(1460);boolean success = false;
        __CLR4_4_113t13tl9ujsb80.R.inc(1461);try {
            __CLR4_4_113t13tl9ujsb80.R.inc(1462);BitMatrix matrix = new MultiFormatWriter().encode(
                    new String(data.getBytes(charset), charset),
                    BarcodeFormat.QR_CODE,
                    dimensionWidth,
                    dimensionHeight,
                    errorMap);
            __CLR4_4_113t13tl9ujsb80.R.inc(1463);MatrixToImageWriter.writeToPath(matrix, "png", Paths.get(fileOutputPath));
            __CLR4_4_113t13tl9ujsb80.R.inc(1464);success = true;
        } catch (Exception ex) {
            __CLR4_4_113t13tl9ujsb80.R.inc(1465);LOGGER.catchException(ex);
        }
        __CLR4_4_113t13tl9ujsb80.R.inc(1466);return success;
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}

    @Override
    public String decode(final File qrCode) {try{__CLR4_4_113t13tl9ujsb80.R.inc(1467);
        __CLR4_4_113t13tl9ujsb80.R.inc(1468);String decode = null;
        __CLR4_4_113t13tl9ujsb80.R.inc(1469);try {
            __CLR4_4_113t13tl9ujsb80.R.inc(1470);BinaryBitmap binaryBitmap
                    = new BinaryBitmap(
                            new HybridBinarizer(
                                    new BufferedImageLuminanceSource(
                                            ImageIO.read(new FileInputStream(qrCode)))));
            __CLR4_4_113t13tl9ujsb80.R.inc(1471);decode = new MultiFormatReader().decode(binaryBitmap).getText();
        } catch (Exception ex) {
            __CLR4_4_113t13tl9ujsb80.R.inc(1472);LOGGER.catchException(ex);
        }
        __CLR4_4_113t13tl9ujsb80.R.inc(1473);return decode;
    }finally{__CLR4_4_113t13tl9ujsb80.R.flushNeeded();}}
}
