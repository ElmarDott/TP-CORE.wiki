@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: Velocity 1.7

As template engine we had decided for the velocity project. Our arguments
for velocity was an good documentation, an active community and a successful
usage in many other projects. This implementation allows three different
ways where the content can get loaded, to process the final output.

Template content can be loaded from a Classpath resource, from the File
System or from a String. Specially the last option to load content from a
19String give a high flexibility to handle other Resource types in a general way.
During this design we not wanted to decide structures for Databasemodels or
Microservices. This liberty od choices we give you in your Application, to
read the content in a String and our implementation will do the job.

**FileList:**
* **API Interface** org.europa.together.business.VelocityRenderer
* **Implementation** org.europa.together.application.VelocityRendererImpl