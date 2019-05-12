@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: Velocity 1.7

As template engine we had decided for the velocity project. Our arguments
for velocity was an good documentation, an active community and a successful
usage in many other projects. This implementation allows three different
ways where the content can get loaded, to process the final output.

Template content can be loaded from a Classpath resource, from the File
System or from a String. Specially the last option to load content from a
String give a high flexibility to handle other Resource types in a general manner.
During this design we not wanted to decide structures for Database models or
Microservices. This liberty of choices we give, you to your Application, to
process the template as a String and the implementation will do the job.

**FileList:**
* **API Interface** org.europa.together.business.[VelocityRenderer](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/VelocityRenderer.java)
* **Implementation** org.europa.together.application.[VelocityRendererImpl](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/VelocityRendererImpl.java)

**Sample:**
```java
VelocityRenderer velocityRenderer =
                        new VelocityRendererImpl();

String resourcePath = "org/europa/together/velocity";
String template = "template.vm";

Map<String, String> model = new HashMap<>();
model.put("property_key", "value");

String content = velocityRenderer
            .generateContentByClasspathResource(
                resourcePath, template, model);
```
**Template:**
```xml
<h1>Velocity Example</h1>
Hello World? : $property_key
```
As output will be generated the String: **Hello World? : value**. The HashTable demonstrate how simple it is to use variables inside the template. The full processed template is placed inside the String content and can be used to write inside a file or displayed in a HTML page. in the context of TP-CORE, we use Velocity for the E-Mail templates, send by the SMTP E-Mail Client [TP-0006]. The Velocity template engine is much more powerful to just use variables. To dive in the full possibilities of velocity template language check the documentation. You will get functionalities like loops or conditions, equal to a scripting language.