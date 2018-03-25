@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: Hibernate 3CPO 4.3.11.Final

DatabaseActions implements a direct JDBC Access to the configured DBMS. This allows to send direct SQL Statements out of the DAO. The Connection Pool 3CPO holds the Database connection alive and optimize with this strategy, the performance of the whole Application. 3CPO is the same Connection Pool which is used in the configuration for the DAO.

Configuration Items: [see here for configuration values](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/filter/database.properties)
* jdbc.main.schema
* jdbc.main.user
* jdbc.main.password
* hibernate.dialect.database 
* jdbc.driverClassName
* jdbc.main.url

**FileList:**
* **API Interface** org.europa.together.business.[DatabaseActions](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/DatabaseActions.java)
* **Implementation** org.europa.together.application.[DatabaseActionsImpl](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/DatabaseActionsImpl.java)
* **Configuration** [jdbc.properties](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/resources/org/europa/together/configuration/jdbc.properties)

**Sample:**
```java
DatabaseActions actions = new DatabaseActionsImpl();
dbms.connect("jdbc.properties");
actions.executeQuery("DROP TABLE IF EXISTS test;");
```