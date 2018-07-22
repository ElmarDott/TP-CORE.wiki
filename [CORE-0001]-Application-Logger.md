@**since**: 1.0 > @**api-version**: 1.1 > **Dependencies**: Logback 1.2.3 | SLF4j 1.7.25

The Application Logger is a wrapper class for the [SLF4j](https://www.slf4j.org/) and [Logback](https://logback.qos.ch/) Logging Framework. The decision for Logback came with the possibility, to
define a reload time of the configuration file to change entries without an
restart of the application.

Our Idea behind wrapping the Logger in a own class, is the flexibility
we win, in the case we want to change the logging framework. With the
encapsulation of the logger in a wrapper class we also have the ability to
extent functionality in the future.

The Logger supports the following LogLevels in the given order from low
to hight: **TRACE** | **DEBUG** | **INFO** | **WARN** | **ERROR**. The default
LogLevel for productive systems should be WARN. INFO is useful for test
stages to get detail information about class loading and possible performance
optimizations. In the context of the together Platform is the recommended
strategy to use LogLevels, to get higher understandable log messages:
* all Constructors (and just Constructors) will be logged with INFO
* Exceptions in the Catch Block will be logged with ERROR
* Exceptions caught in the finally block will be logged with WARN
* Developer output typical will logged as DEBUG

The configuration comes with a XML file called logback.xml and is placed
in the root classpath of the application. The default entry comes with the
LogLevel DEBUG, a reload scan period of 30 seconds and a console appender.
Each Module contains an independent log configuration and the log output is
piped to an log file name like the module name. WAR Modules have an rolling
policy which cuts the log files in parts of 5 mega byte. For more details about
the Configuration please check the Documentation of Logback.

The application contains many external libraries. It is possible and even
recommended to manage the logging of these libraries with logback too. Our
recommendation for the LogLevel of external libraries in productive systems
is: WARN or ERROR.

With the service created in version 1.1 it is possible to create and change 
the log configuration by the application. The Logger is used overall the project
there are many examples for usage. Also the Test Cases and Scenarios for the 
Service demonstrate the full usage.

**FileList:**
* **API Interface** org.europa.together.business.[Logger](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/Logger.java)
* **Domain Object** ENUM org.europa.together.domain.[LogLevel](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/domain/LogLevel.java)
* **Implementation** org.europa.together.application.[LoggerImpl](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/LoggerImpl.java)
* **Service** org.europa.together.service.[LoggingService](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/service/LoggingService.java)
* **Configuration** [logback.xml](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/resources/logback.xml)

**Sample:**
```java
import org.europa.together.business.Logger;
import org.europa.together.application.LoggerImpl;

public class FooImpl implements Foo {

  private static final Logger LOGGER
                       = new LoggerImpl(Foo.class);
  private String configFile = Constraints.SYSTEM_APP_DIR + "/logback.xml";
  private LoggingService service = new LoggingService();

  public FooImpl() {
    try {
      LOGGER.log("instance class", LogLevel.INFO);
    } catch(Exception ex) {
      LOGGER.catchException(ex);
    }
  }

  public void changeConfig() {

       service.createLogConfiguration();
       String config = service.readLogConfiguration(configFile);
       String update = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "\n"
                + "<configuration debug=\"true\" scan=\"false\">\n"
                + "\n"
                + "    <statusListener class=\"ch.qos.logback.core.status.OnConsoleStatusListener\" />\n"
                + "\n"
                + "    <appender name=\"CONSOLE\" class=\"ch.qos.logback.core.ConsoleAppender\">\n"
                + "        <encoder>\n"
                + "            <pattern>%5p %date{yyyy-MM-dd HH:mm:ss} %-50logger{50} | %m%n</pattern>\n"
                + "        </encoder>\n"
                + "    </appender>\n"
                + "\n"
                + "    <logger name=\"com.tngtech.jgiven\" level=\"WARN\" />\n"
                + "\n"
                + "    <root level=\"TRACE\">\n"
                + "        <appender-ref ref=\"CONSOLE\" />\n"
                + "    </root>\n"
                + "</configuration>";
       service.writeLogConfiguration(update, configFile);
  }
}
```
Configuration:
```xml
<?xml version="1.0" encoding="UTF-8"?>

<configuration debug="true" scan="false">

  <statusListener class="ch.qos.logback.core.status
.OnConsoleStatusListener"/>

  <appender name="CONSOLE"
            class="ch.qos.logback.core.ConsoleAppender">
    <encoder>
      <pattern>%5p %date{yyyy-MM-dd HH:mm:ss}
            %-50logger{50} | %m%n</pattern>
    </encoder>
  </appender>

  <root level="TRACE">
    <appender-ref ref="CONSOLE" />
  </root>
</configuration>
```
