/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import org.apache.commons.imaging.ImageFormat;
import org.apache.commons.imaging.Imaging;
import org.apache.commons.imaging.common.ImageMetadata;
import org.apache.commons.imaging.common.ImageMetadata.ImageMetadataItem;
import org.europa.together.business.ImageProcessor;
import org.europa.together.business.Logger;
import org.europa.together.domain.LogLevel;
import org.europa.together.exceptions.MisconfigurationException;
import org.imgscalr.Scalr;
import org.springframework.stereotype.Repository;

/**
 * Implementation of a simple image processor.
 */
@Repository
public class ImgSclrProcessor implements ImageProcessor {public static class __CLR4_4_17k7kldd9g0pk{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,433,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 12L;
    private static final Logger LOGGER = new LogbackLogger(ImgSclrProcessor.class);

    private static final long MULTIPLIER = 4L;
    private static final int DIVISOR = 100;
    private BufferedImage image = null;
    private ImageMetadata metadata = null;
    private String fileName = null;
    private String fileExtension = null;
    private int height = 0;
    private int width = 0;

    /**
     * Constructor.
     */
    public ImgSclrProcessor() {try{__CLR4_4_17k7kldd9g0pk.R.inc(272);
        __CLR4_4_17k7kldd9g0pk.R.inc(273);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public boolean loadImage(final BufferedImage image) {try{__CLR4_4_17k7kldd9g0pk.R.inc(274);
        __CLR4_4_17k7kldd9g0pk.R.inc(275);boolean success = false;
        __CLR4_4_17k7kldd9g0pk.R.inc(276);if ((((isImageSet())&&(__CLR4_4_17k7kldd9g0pk.R.iget(277)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(278)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(279);this.clearImage();
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(280);if ((((image != null)&&(__CLR4_4_17k7kldd9g0pk.R.iget(281)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(282)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(283);this.image = image;
            __CLR4_4_17k7kldd9g0pk.R.inc(284);this.height = image.getHeight();
            __CLR4_4_17k7kldd9g0pk.R.inc(285);this.width = image.getWidth();
            __CLR4_4_17k7kldd9g0pk.R.inc(286);success = true;
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(287);return success;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public boolean loadImage(final File imageFile) {try{__CLR4_4_17k7kldd9g0pk.R.inc(288);
        __CLR4_4_17k7kldd9g0pk.R.inc(289);boolean success = false;
        __CLR4_4_17k7kldd9g0pk.R.inc(290);if ((((isImageSet())&&(__CLR4_4_17k7kldd9g0pk.R.iget(291)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(292)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(293);this.clearImage();
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(294);try {
            __CLR4_4_17k7kldd9g0pk.R.inc(295);this.image = Imaging.getBufferedImage(imageFile);
            __CLR4_4_17k7kldd9g0pk.R.inc(296);this.metadata = Imaging.getMetadata(imageFile);
            __CLR4_4_17k7kldd9g0pk.R.inc(297);this.fileName = imageFile.getName();
            __CLR4_4_17k7kldd9g0pk.R.inc(298);this.height = image.getHeight();
            __CLR4_4_17k7kldd9g0pk.R.inc(299);this.width = image.getWidth();
            __CLR4_4_17k7kldd9g0pk.R.inc(300);LOGGER.log("Load Image: " + this.fileName, LogLevel.DEBUG);
            __CLR4_4_17k7kldd9g0pk.R.inc(301);ImageFormat format = Imaging.guessFormat(imageFile);
            __CLR4_4_17k7kldd9g0pk.R.inc(302);this.fileExtension = format.getDefaultExtension();
            __CLR4_4_17k7kldd9g0pk.R.inc(303);LOGGER.log("Extension: " + this.fileExtension, LogLevel.DEBUG);
            __CLR4_4_17k7kldd9g0pk.R.inc(304);success = true;
        } catch (Exception ex) {
            __CLR4_4_17k7kldd9g0pk.R.inc(305);LOGGER.catchException(ex);
        }
        __CLR4_4_17k7kldd9g0pk.R.inc(306);return success;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public boolean saveImage(final BufferedImage renderedImage, final File file,
            final String format) throws MisconfigurationException {try{__CLR4_4_17k7kldd9g0pk.R.inc(307);
        __CLR4_4_17k7kldd9g0pk.R.inc(308);boolean success = false;
        __CLR4_4_17k7kldd9g0pk.R.inc(309);if ((((!isFormatAccepted(format))&&(__CLR4_4_17k7kldd9g0pk.R.iget(310)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(311)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(312);throw new MisconfigurationException(format + " is not supported.");
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(313);try {
            __CLR4_4_17k7kldd9g0pk.R.inc(314);if ((((format.equalsIgnoreCase("png"))&&(__CLR4_4_17k7kldd9g0pk.R.iget(315)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(316)==0&false))) {{
                __CLR4_4_17k7kldd9g0pk.R.inc(317);ImageIO.write(renderedImage, "PNG", file);
            }
            }__CLR4_4_17k7kldd9g0pk.R.inc(318);if ((((format.equalsIgnoreCase("gif"))&&(__CLR4_4_17k7kldd9g0pk.R.iget(319)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(320)==0&false))) {{
                __CLR4_4_17k7kldd9g0pk.R.inc(321);ImageIO.write(renderedImage, "GIF", file);
            }
            }__CLR4_4_17k7kldd9g0pk.R.inc(322);if ((((format.equalsIgnoreCase("jpg"))&&(__CLR4_4_17k7kldd9g0pk.R.iget(323)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(324)==0&false))) {{
                __CLR4_4_17k7kldd9g0pk.R.inc(325);int w = renderedImage.getWidth();
                __CLR4_4_17k7kldd9g0pk.R.inc(326);int h = renderedImage.getHeight();
                __CLR4_4_17k7kldd9g0pk.R.inc(327);BufferedImage newImage = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
                __CLR4_4_17k7kldd9g0pk.R.inc(328);int[] rgb = renderedImage.getRGB(0, 0, w, h, null, 0, w);
                __CLR4_4_17k7kldd9g0pk.R.inc(329);newImage.setRGB(0, 0, w, h, rgb, 0, w);
                __CLR4_4_17k7kldd9g0pk.R.inc(330);ImageIO.write(newImage, "JPG", file);
            }
            }__CLR4_4_17k7kldd9g0pk.R.inc(331);success = true;
            __CLR4_4_17k7kldd9g0pk.R.inc(332);String msg = "Image " + this.fileName + " successful to: "
                    + file.getPath() + " saved.";
            __CLR4_4_17k7kldd9g0pk.R.inc(333);LOGGER.log(msg, LogLevel.DEBUG);
        } catch (Exception ex) {
            __CLR4_4_17k7kldd9g0pk.R.inc(334);LOGGER.catchException(ex);
        }
        __CLR4_4_17k7kldd9g0pk.R.inc(335);return success;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public long getImageSize(final BufferedImage image) {try{__CLR4_4_17k7kldd9g0pk.R.inc(336);
        __CLR4_4_17k7kldd9g0pk.R.inc(337);long size = 0;
        __CLR4_4_17k7kldd9g0pk.R.inc(338);if ((((image != null)&&(__CLR4_4_17k7kldd9g0pk.R.iget(339)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(340)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(341);DataBuffer dataBuffer = image.getData().getDataBuffer();
            __CLR4_4_17k7kldd9g0pk.R.inc(342);size = ((long) dataBuffer.getSize()) * MULTIPLIER;
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(343);return size;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public int getHeight() {try{__CLR4_4_17k7kldd9g0pk.R.inc(344);
        __CLR4_4_17k7kldd9g0pk.R.inc(345);return this.height;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public int getWidth() {try{__CLR4_4_17k7kldd9g0pk.R.inc(346);
        __CLR4_4_17k7kldd9g0pk.R.inc(347);return this.width;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public void clearImage() {try{__CLR4_4_17k7kldd9g0pk.R.inc(348);
        __CLR4_4_17k7kldd9g0pk.R.inc(349);this.image = null;
        __CLR4_4_17k7kldd9g0pk.R.inc(350);this.metadata = null;
        __CLR4_4_17k7kldd9g0pk.R.inc(351);this.fileName = null;
        __CLR4_4_17k7kldd9g0pk.R.inc(352);this.fileExtension = null;
        __CLR4_4_17k7kldd9g0pk.R.inc(353);this.height = 0;
        __CLR4_4_17k7kldd9g0pk.R.inc(354);this.width = 0;
        __CLR4_4_17k7kldd9g0pk.R.inc(355);LOGGER.log("Loaded image reset.", LogLevel.TRACE);
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public BufferedImage crop(final int x, final int y, final int height, final int width)
            throws MisconfigurationException {try{__CLR4_4_17k7kldd9g0pk.R.inc(356);
        __CLR4_4_17k7kldd9g0pk.R.inc(357);BufferedImage renderedImg;
        __CLR4_4_17k7kldd9g0pk.R.inc(358);try {
            __CLR4_4_17k7kldd9g0pk.R.inc(359);renderedImg = Scalr.crop(this.image, x, y, width, height);

        } catch (Exception ex) {
            __CLR4_4_17k7kldd9g0pk.R.inc(360);LOGGER.catchException(ex);
            __CLR4_4_17k7kldd9g0pk.R.inc(361);throw new MisconfigurationException(ex.getMessage());
        }
        __CLR4_4_17k7kldd9g0pk.R.inc(362);return renderedImg;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public BufferedImage flipHorizontal() throws MisconfigurationException {try{__CLR4_4_17k7kldd9g0pk.R.inc(363);
        __CLR4_4_17k7kldd9g0pk.R.inc(364);BufferedImage renderdImg;
        __CLR4_4_17k7kldd9g0pk.R.inc(365);try {
            __CLR4_4_17k7kldd9g0pk.R.inc(366);renderdImg = Scalr.rotate(this.image, Scalr.Rotation.FLIP_HORZ);
        } catch (Exception ex) {
            __CLR4_4_17k7kldd9g0pk.R.inc(367);LOGGER.catchException(ex);
            __CLR4_4_17k7kldd9g0pk.R.inc(368);throw new MisconfigurationException(ex.getMessage());
        }
        __CLR4_4_17k7kldd9g0pk.R.inc(369);return renderdImg;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public BufferedImage flipVertical() throws MisconfigurationException {try{__CLR4_4_17k7kldd9g0pk.R.inc(370);
        __CLR4_4_17k7kldd9g0pk.R.inc(371);BufferedImage renderdImg;
        __CLR4_4_17k7kldd9g0pk.R.inc(372);try {
            __CLR4_4_17k7kldd9g0pk.R.inc(373);renderdImg = Scalr.rotate(this.image, Scalr.Rotation.FLIP_VERT);
        } catch (Exception ex) {
            __CLR4_4_17k7kldd9g0pk.R.inc(374);LOGGER.catchException(ex);
            __CLR4_4_17k7kldd9g0pk.R.inc(375);throw new MisconfigurationException(ex.getMessage());
        }
        __CLR4_4_17k7kldd9g0pk.R.inc(376);return renderdImg;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public BufferedImage getImage() {try{__CLR4_4_17k7kldd9g0pk.R.inc(377);
        __CLR4_4_17k7kldd9g0pk.R.inc(378);return this.image;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public BufferedImage resize(final int percentage) throws MisconfigurationException {try{__CLR4_4_17k7kldd9g0pk.R.inc(379);
        __CLR4_4_17k7kldd9g0pk.R.inc(380);BufferedImage renderdImg;
        __CLR4_4_17k7kldd9g0pk.R.inc(381);if ((((percentage < 1)&&(__CLR4_4_17k7kldd9g0pk.R.iget(382)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(383)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(384);throw new MisconfigurationException(
                    "The size of the new Image have to have minimum 1%.");
        } }else {{
            __CLR4_4_17k7kldd9g0pk.R.inc(385);try {
                __CLR4_4_17k7kldd9g0pk.R.inc(386);int newHeight = (this.height * percentage) / DIVISOR;
                __CLR4_4_17k7kldd9g0pk.R.inc(387);int newWidth = (this.width * percentage) / DIVISOR;
                __CLR4_4_17k7kldd9g0pk.R.inc(388);String msg = "Image " + this.fileName + " resize (" + percentage + "%)"
                        + " to height:" + newHeight
                        + " width:" + newWidth;
                __CLR4_4_17k7kldd9g0pk.R.inc(389);LOGGER.log(msg, LogLevel.DEBUG);

                __CLR4_4_17k7kldd9g0pk.R.inc(390);renderdImg = Scalr.resize(this.image, newWidth, newHeight);

            } catch (Exception ex) {
                __CLR4_4_17k7kldd9g0pk.R.inc(391);LOGGER.catchException(ex);
                __CLR4_4_17k7kldd9g0pk.R.inc(392);throw new MisconfigurationException(ex.getMessage());
            }
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(393);return renderdImg;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public BufferedImage rotateRight() throws MisconfigurationException {try{__CLR4_4_17k7kldd9g0pk.R.inc(394);
        __CLR4_4_17k7kldd9g0pk.R.inc(395);BufferedImage renderedImg;
        __CLR4_4_17k7kldd9g0pk.R.inc(396);try {
            __CLR4_4_17k7kldd9g0pk.R.inc(397);renderedImg = Scalr.rotate(this.image, Scalr.Rotation.CW_90);
        } catch (Exception ex) {
            __CLR4_4_17k7kldd9g0pk.R.inc(398);LOGGER.catchException(ex);
            __CLR4_4_17k7kldd9g0pk.R.inc(399);throw new MisconfigurationException(ex.getMessage());
        }
        __CLR4_4_17k7kldd9g0pk.R.inc(400);return renderedImg;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public List<ImageMetadataItem> getMetaData() {try{__CLR4_4_17k7kldd9g0pk.R.inc(401);
        __CLR4_4_17k7kldd9g0pk.R.inc(402);List<ImageMetadataItem> collection = new ArrayList<>();
        __CLR4_4_17k7kldd9g0pk.R.inc(403);if ((((this.metadata != null)&&(__CLR4_4_17k7kldd9g0pk.R.iget(404)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(405)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(406);collection.addAll(metadata.getItems());
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(407);return collection;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override
    public String toString() {try{__CLR4_4_17k7kldd9g0pk.R.inc(408);
        __CLR4_4_17k7kldd9g0pk.R.inc(409);StringBuilder out = new StringBuilder();
        __CLR4_4_17k7kldd9g0pk.R.inc(410);List<ImageMetadataItem> metaList = new ArrayList<>();
        __CLR4_4_17k7kldd9g0pk.R.inc(411);metaList.addAll(getMetaData());

        __CLR4_4_17k7kldd9g0pk.R.inc(412);if ((((!metaList.isEmpty())&&(__CLR4_4_17k7kldd9g0pk.R.iget(413)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(414)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(415);for (final ImageMetadataItem item : metaList) {{
                __CLR4_4_17k7kldd9g0pk.R.inc(416);out.append("\n\t" + item);
            }
        }} }else {{
            __CLR4_4_17k7kldd9g0pk.R.inc(417);out.append("No meta data from " + fileName + " extracted.");
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(418);return out.toString();
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    @Override //make private
    public boolean isImageSet() {try{__CLR4_4_17k7kldd9g0pk.R.inc(419);
        __CLR4_4_17k7kldd9g0pk.R.inc(420);boolean success = false;
        __CLR4_4_17k7kldd9g0pk.R.inc(421);if ((((this.image != null)&&(__CLR4_4_17k7kldd9g0pk.R.iget(422)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(423)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(424);success = true;
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(425);return success;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}

    private boolean isFormatAccepted(final String imageFormat) {try{__CLR4_4_17k7kldd9g0pk.R.inc(426);
        __CLR4_4_17k7kldd9g0pk.R.inc(427);boolean accept = false;
        __CLR4_4_17k7kldd9g0pk.R.inc(428);if ((((imageFormat.equalsIgnoreCase("jpg")
                || imageFormat.equalsIgnoreCase("jpeg")
                || imageFormat.equalsIgnoreCase("png")
                || imageFormat.equalsIgnoreCase("gif"))&&(__CLR4_4_17k7kldd9g0pk.R.iget(429)!=0|true))||(__CLR4_4_17k7kldd9g0pk.R.iget(430)==0&false))) {{
            __CLR4_4_17k7kldd9g0pk.R.inc(431);accept = true;
        }
        }__CLR4_4_17k7kldd9g0pk.R.inc(432);return accept;
    }finally{__CLR4_4_17k7kldd9g0pk.R.flushNeeded();}}
}
