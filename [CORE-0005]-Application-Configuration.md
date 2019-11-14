@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: none

The Application Configuration is a central registry, who allows to storage
changeable settings for functionality. As persistence layer we use a simple
database table. To secure the data integrity, all entries will be managed by
the application. Configuration keys in the database are hashed by SHA 256.
This strategy try to protect the entries against a manual manipulation. The
mapping between readable configuration keys and the hashes is only in the
Configuration Domain Object defined.

The Configuration Registry is an general implementation. The specialization
of functionality have to be done in the concrete service. The ConfigurationDAO
and it’s corresponding ConfigurationService will be the fundamental implementation
for each other Service to access the Configuration Registry.

The implementation of the ConfigurationDAO supports four different views
of an configuration entry:
* single key value entry
* configuration set to combine all entries of a service
* module set with all entries of the module e.g. ACL
* full get all entries of the whole application e.g. import / export

Key functions of the ConfigurationDAO are:
* CRUD functions of the DAO
* get a single Configuration Object by Key
* get all Configuration Objects of a Set
* get all DEPECATED entries of the Registry
* get the full history of an entry
* restore a single entry to his default value
* update a list of configuration entries
* get a value of an entry by his key

In compliance of the given architecture have the ConfigurationService an
higher level than the DAO Object. That means also, it is not possible to
use service objects in the DAO Layer to mix concerns between functionality.
The access from other functionality like E-Mail to the Registry happen in this
example in the E-MailService. There you are be able to use other Services and
even the full access to the DAO Objects. For this reason the implementation
of import, export, restore default values and filters for deprecated and mandatory
are placed inside the service.

The database table of the ConfigurationDO is APP_CONFIG. The constant
<DomainObject>.TABLE_NAME contains the information about the table
name for this Domain Object.

In the case a service change his API and an entry will be obsolete in
the next version, it can declared as deprecated. The Flag mandatory mark
an entry as necessary. This information is specially for GUI form
descriptions. The Versioning for configuration entries follows the version
of the module which define them.

The Configuration Application is used for the [CORE 0006] SMTP E Mail Client
implementation for the database configuration.

**FileList:**
* **API Interface** org.europa.together.business.[ConfigurationDAO](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/ConfigurationDAO.java)
* **Implementation** org.europa.together.application.[ConfigurationHbmDAO](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/ConfigurationHbmDAO.java)
* **DomainObject** org.europa.together.domain.[ConfigurationDO](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/domain/ConfigurationDO.java)
* **Service** org.europa.together.service.[ConfigurationService](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/service/ConfigurationService.java)

**Sample:**
```java
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.service.ConfigurationService

public class FooImpl implements Foo {

  @Autowired
  @Qualifier("configurationService")
  private ConfigurationService configService;          

  @Autowired
  @Qualifier("configurationHbmDAO")
  private ConfigurationDAO configurationDAO;

  public void FooImpl() {

    String module = "Module_A";
    String version = "1.0";
    String configSet = "Set_1";

    configurationDAO = 
          configService.filterMandatoryFieldsOfConfigSet(module, version, configSet);

    configurationDAO.setValue("no value");
    configService.resetModuleToDefault(module);
  }

}
```