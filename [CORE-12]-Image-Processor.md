# ImageProcessor

@**since**: 1.0 > @**api-version**: 2.0 > **Dependencies**: imgscalr

Files:

* **API Interface** org.europa.together.business.[ImageProcessor](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/ImageProcessor.java)
* **Implementation** org.europa.together.application.[ImgSclrProcessor](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/ImgSclrProcessor.java)

---

Application needs often an simple way to manipulate images. The Image Processor is a Wrapper for the imgsclr Library to support basic functions to resize or crop an image.

**Sample:**

```java
ImageProcessor processor = new ImgSclrProcessor();
processor.loadImage(new File("duke_java_mascot.png"));
if(processor.isImageSet()) {
  BufferedImage img = processor.resize(50);
  processor.saveImage(img, new File("resize.png"), ImageProcessor.FORMAT_PNG));
}
processor.clearImage();
```