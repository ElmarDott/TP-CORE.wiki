@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: Logback 1.2.3 | SLF4j 1.7.25

The Application Logger is a wrapper class for the SLF4j 6 and Logback
Logging Framework 7 . The decision for Logback come with the possibility to
define a reload of the configuration file to change entries without an restart of
the application. The configuration comes with a XML file called logback.xml
and is placed in the root classpath of the application. The default entries
comes with the LogLevel DEBUG, a reload scan period of 30 seconds and a
console appender.

Our Idea behind wrapping the Logger in a own class, is the flexibility
we win in the case we want to change the logging framework. With the
encapsulation of the logger in a wrapper class we also have the ability to
extent future functionality.

The Logger supports the following LogLevels in the given order from low
to hight: TRACE | DEBUG | INFO | WARN | ERROR. The default
LogLevel for productive systems should be WARN. INFO is useful for test
stages to get detail information about class loading and possible performance
optimizations. In the context of the together Platform we recommend a
strategy for use the LogLevels to get higher understandable log messages.
* all Constructors (and just Constructors) will be logged with INFO
* Exceptions in the Catch Block will be logged with ERROR
* Exceptions caught in the finally block will be logged with WARN
* Developer output typical will logged as DEBUG

The application contains many external libraries. It is possible and even
recommended to manage the logging of these libraries with logback too. As
we already recommended should for this libraries the log level as ERROR
configured. Frameworks like Hibernate and Spring uses the SLF4J Interface,
wich allows an centralized logging configuration for each module.

**FileList:**
* **API Interface** org.europa.together.business.Logger
* **Domain Object** ENUM org.europa.together.domain.LogLevel
* **Implementation** org.europa.together.application.LoggerImpl
* **Configuration** logback.xml

**Usage:**

`import org.europa.together.business.Logger;`
`import org.europa.together.application.LoggerImpl;`
`public class FooImpl implements Foo {`
  `private static final Logger LOGGER`
                       `= new LoggerImpl(Foo.class);`
  `public Foo() {`
    `try {`
      `LOGGER.log("instance class", LogLevel.INFO);`
    `} catch(Exception ex) {`
      `LOGGER.catchException(ex);`
    `}`
  `}`
`}`