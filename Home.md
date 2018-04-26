This is an short introducion for the implemented functionality. A full explanation (PDF) is in process and written with LaTex. It describes all aspects of Architecture, usage and so on. These full documentation will be available on the Wordpress Blog [enRebaja](https://enrebaja.wordpress.com/diaries-in-digital/together-platform/).

# Introduction
The CORE Artifact contains typical basic functions for Java Applications. The Module is elaborated as library and packed as JAR file. It is possible to use this Artifact in JavaEE and JavaSE (Desktop) Applications. All other Artifacts use CORE as Dependency, but CORE has **NO Dependencies** to any other together Platform Artifact! The organization and implementation of CORE follows guidelines of the architecture documentation. This library is implemented with the goal, to create an useful and compact toolbox. For this reason are just functions added, which covers the design strategy of the given Architecture.

Each functionality has her own task identifier inside the SCM. The prefix of this module for the identifiers are CORE.

The usage of this library is strict defined by the implicit API. All functions
are described in the Java Docs Comments of the Interfaces. This means
inside the package business are all available Interfaces, which can be used.


    <dependency>
        <groupId>io.github.together.modules</groupId>
        <artifactId>core</artifactId>
        <version>1.0.2</version>
    </dependency>

All released Artifacts are deployed to Maven Central. [Here](https://search.maven.org/#search%7Cga%7C1%7Cio.github.together) you will find an overview. Each deployed Release is tagged.

# Application Configuration
The together platform use the Maven filter technology for token replacement.
The specific property files **database** and **mail** holds configuration parameters
which are changeble during the build. This files can be found in src/main/filter
and the usage is implicit. The necessity of a change is only for configure an own workspace to run your own builds. The in the JAR included configuration files can be used as Templates to integrate functionality in your own project.

# Exceptions
The module contains a set of custom Exceptions, who was defined for the
implemented services. The following Table gives an overview which Exception
is available and for which case they should used.

* DAOException Data Access
* MisconfigurationException
* TimeOutException
* UnsupportedVersionException

# Utils
org.europa.together.utils.**Validator**: is an simple helper based on Regular
Expressions (RegEx). The most checks are defined as RegEx Pattern wich
can be used in the validate() Method. Check the API for detailed information.

org.europa.together.utils.**StringUtils**: contains a collection of some useful
methods e. g. Hash, UUID, Converters and a File Write. A full desecription
of the implemented functionality will be found in the API documentation.

org.europa.together.utils.**FileUtils**: provides some simple file operations like
read, write and append.