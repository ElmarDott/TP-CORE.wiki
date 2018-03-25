@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: XZing 3.3.0

Quick Response Codes (QR Codes) allows a direct communication between different devices. For example you are be able to generate an QR Code with address information as an simple image. Afterwards you can take a picture with you mobile device of this code. Then the QR Code Reader Application of your mobile device extract the information from the Code and store the address in the addresses of your mobile device. So we can see this technique is very helpful for a fast information excange between devices.

FileList:
* **API Interface** org.europa.together.business.[QrCodeGenerator](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/QrCodeGenerator.java)
* **Implementation** org.europa.together.application.[QrCodeGeneratorImpl](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/QrCodeGeneratorImpl.java)

**Sample:**
```java
QrCodeGenerator generator = new QrCodeGeneratorImpl();
generator.setup("url.png", 100);
generator.encode(
  generator.generateDataForUrl("http://www.sample.org")
);
```