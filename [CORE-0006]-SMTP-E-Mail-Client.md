@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: Java Mail 1.6.0

The implementation of a simple SMTP E-Mail Client (simple mail transfer
protocol) is an important basic functionality, to allow an application to communicate
with their user. Typical usage could be a newsletter, inform the administrator
about abnormalities and so on.

To send e-mails, you will need to configure your SMTP Server which
get connected by the Client. The SMTP Server is responsible to send the
E-Mail. This Module does not provide an own SMTP server. The important
configuration parameters are:
* **mailer.host** e.g.: smtp.gmail.com
* **mailer.port** e.g.: 465
* **mailer.sender** e.g.: your.email@gmail.com
* **mailer.user** e.g.: your gmail account
* **mailer.password** e.g.: your gmail password
* **mailer.ssl** e.g.: true
* **mailer.tls** e.g.: true
* **mailer.count** default: 1
* **mailer.wait** default: 0 (milliseconds)

The Example shows a configuration of an gmail SMTP Server. The optional
parameters mailer.count and mailer.wait are important for mass e-mail sending.
Usually public providers like Google Mail have an Spam protection. That
means, in a defined time (e.g. a day) you can not send unlimited e-mails.
Typical limitations are 100 mails in a short time and then you have to wait
a specified time until you are be able to continue. If you run your own
SMTP Server you are out of this restrictions. In this context the parameter
mailer.count set the amount of E-Mails you can sent at once. The default
value is 1. With the parameter mailer.wait you define the time interval in
milliseconds the application interrupt the sending queue. Both parameters
comes together.

There are several ways how to inject the configuration parameters into
the application. The most easy option is to use the mail.properties file. This
file can be placed inside the classpath or sored somewhere in your file system.
Another possibility is to use the Application Configuration, which stores the
24information in a database table.

The SMTP Client provides the import of a list of Recipients to support
newsletter and so. The behavior of this function is implemented to send a
single mail to each receiver. The Option of the e-mail specification ( Internet
Message Format RFC 2822 8 ) CC and BCC will not used, to protect the
maximum privacy. Other available requirements are: attachments, Plain
Text or HTML Format and usage of Velocity Templates.

**FileList:**
* **API Interface** org.europa.together.business.[MailClient](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/MailClient.java)
* **Implementation** org.europa.together.application.[JavaMailClient](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/JavaMailClient.java)
* **Service** org.europa.together.service.[MailService](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/service/MailClientService.java)
* **Configuration** [mail.properties](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/resources/org/europa/together/configuration/mail.properties)

**Sample:**
```java
MailClient client = new JavaMailClient();
client.loadConfigurationFromProperties("org/europa/together/properties/mail-test.properties");
 //COMPOSE MAIL
client.setSubject("Test E-Mail");
client.setContent(StringUtils.generateLoremIpsum(0));
client.addAttachment(DIRECTORY + "/Attachment.pdf");
client.addRecipent("otto@sample.org");

MailClientService service = new MailClientService();
service.sendEmail(client);
```