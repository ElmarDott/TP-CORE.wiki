@**since**: 1.0 > @**api-version**: 2.0 > **Dependencies**: flexJSON 3.3 | Hibernate Validator 5.4.3 | Hibernate 5.3.10 | Spring 5.1.6

This implementation of the DAO organize all Database operations for the
defined Domain Objects. Domain Object are placed in the package domain
and can be identified by the _@Entity_ Annotation above the Class definition.
The Basic operations are CRUD (Create, Read, Update and Delete). The
DAO implementation covers besides the main CRUD operations serialization
and deserialization as JSON Objects. This strategy avoiding code duplications.
All specialized DAO implementation objects inherit these generic Methods
from the the DAO Interface.

To use the DAO in your project you need to activate the Spring Context.
In Web applications packaged as WAR, this will be one in the WEB-INF/web.xml
file. In pure Java Applications you can set in your executable class the
context:
```java
ApplicationContext context = 
   new ClassPathXmlApplicationContext("/applicationContext.xml");
```
```xml
<context-param>
  <param-name>contextConfigLocation</param-name>
  <param-value>/WEB-INF/spring-dao.xml</param-value>
</context-param>
```
The library comes with a included spring configuration for a postgres DBMS. the configured schemata is **together** with user **together** and the **password** together.

You can manipulate during the compile time the DBMS for your needs. Supported systems are: PostgreSQL, MariaDB, MySQL, Oracle, DB2, H2, SQLlite and Derby. The configuration to change the DB settings you will find in [database.properties](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/filter/database.properties)

**A detailed example how to use the DAO is [CORE 0005] Application Configuration implementation.**

**FileList**:
* **API Interface** org.europa.together.business.[GenericDAO](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/GenericDAO.java)
* **Implementation** org.europa.together.application.[GenericHbmDAO](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/GenericHbmDAO.java)
* **Configuration** [spring-dao.xml](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/resources/org/europa/together/configuration/spring-dao.xml)

**Sample:**
This sample demonstrate the basic concept how to deal with DAO objects. The DomainObject (DO) correspondence with your database table. In other words this is the object mapping to your database. The DAO interface is the API of your functionality supported by your Domain Object. The DAOImpl is the implementation of the DAO interface.

```java
package org.europa.together.domain;

@Entity
@Table(name = "DOMAIN_OBJECT")
public class DomainObject implements Serializable {
  @Id
  @Column(name = "IDX")
  private String uuid;
}

package org.europa.together.business;

@Component
public interface ObjectDAO 
    extends GenericDAO<DomainObject, String> {
  /** JavaDoc. */
  void daoOpeationA();
	
  /** JavaDoc. */ 
  void daoOpertionB();
}

package org.europa.together.application;

@Repository
public class ObjectDAOImpl 
    extends GenericHbmDAO<DomainObject, String>
    implements ObjectDAO {
  @Override
  void daoOpeationA() {
    //foo ...
  }
		
  @Override
  void daoOpeationB() {
    //foo ...
  }
}
```
**SPRING Configuration**
The whole configuration of Hibernate is managed by spring JPA. A extra (additional) Hibernate configuration is not needed.
```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:tx="http://www.springframework.org/schema/tx"
       xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="
           http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd
           http://www.springframework.org/schema/context http://www.springframework.org/schema/context/spring-context.xsd
           http://www.springframework.org/schema/tx http://www.springframework.org/schema/tx/spring-tx.xsd">

    <!-- Package needed to be scanned for annotation for @autowired DI-->
    <context:component-scan base-package="org.europa.together">
        <context:include-filter type="annotation"
                                expression="org.springframework.stereotype.Component" />
        <context:include-filter type="annotation"
                                expression="org.springframework.stereotype.Service" />
        <context:include-filter type="annotation"
                                expression="org.springframework.stereotype.Repository" />
        <context:include-filter type="annotation"
                                expression="org.springframework.stereotype.Controller" />
    </context:component-scan>

    <bean id="mainSchemata" class="com.mchange.v2.c3p0.ComboPooledDataSource">
        <property name="jdbcUrl" value="**${jdbc.main.url}**"/>
        <property name="driverClass" value="**${jdbc.driverClassName}**"/>
        <property name="user" value="**${jdbc.main.user}**"/>
        <property name="password" value="**${jdbc.main.password}**"/>
        <!-- 3CPO Connection POOL -->
        <property name="acquireIncrement" value="1"/>
        <property name="acquireRetryAttempts" value="10"/>
        <property name="acquireRetryDelay" value="3000"/>
        <property name="idleConnectionTestPeriod" value="300"/>
        <property name="maxStatements" value="1000"/>
        <property name="initialPoolSize" value="3"/>
        <property name="minPoolSize" value="3"/>
        <property name="maxPoolSize" value="10"/>
        <property name="maxIdleTimeExcessConnections" value="1800"/>
    </bean>

    <!-- ENTITY MANAGER for MAIN Database Schemata -->
    <bean id="mainEntityManagerFactory" class="org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean">
        <property name="persistenceUnitName" value="defaultPersistenceUnit"/>
        <property name="dataSource" ref="mainSchemata" />
        <property name="packagesToScan">
            <list>
                <value>eu.freeplace.infrastructure.domain</value>
            </list>
        </property>

        <property name="jpaVendorAdapter">
            <bean class="org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter">
                <property name="generateDdl" value="true" />
            </bean>
        </property>

        <property name="jpaProperties">
            <props>
                <prop key="hibernate.dialect">${hibernate.dialect.database}</prop>
                <!--
                    validate: validate the schema, makes no changes to the database.
                    update: update the schema.
                    create: creates the schema, destroying previous data.
                    create-drop: drop the schema at the end of the session.
                -->
                <prop key="hibernate.hbm2ddl.auto">update</prop>
                <prop key="hibernate.show_sql">false</prop>
            </props>
        </property>
    </bean>

    <!-- TRANSACTION MANAGER -->
    <bean id="mainTransactionManager" class="org.springframework.orm.jpa.JpaTransactionManager">
        <property name="persistenceUnitName" value="defaultPersistenceUnit"/>
        <property name="entityManagerFactory" ref="mainEntityManagerFactory" />
    </bean>

    <tx:annotation-driven transaction-manager="mainTransactionManager"/>
</beans>
```