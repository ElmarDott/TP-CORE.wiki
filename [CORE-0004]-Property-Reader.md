@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: none

The Property Reader reads ASCII text files in the key=value format.
These files contains the extension property. Values can converted into Boolean,
String, Integer, Float and Double data types, this allows a correct usage inside
JAVA Applications.

The property files can be loaded from an external File or from the Classpath.
In the case its necessary to load the properties from a Database or Web
Service, its possible to read the specific Data in a new Map<String, String>
and add the List with addList(Map poperties).

The main functions to load properties operates on a HashMap. That
means when an new List get loaded the whole list get updated (extended) and
existing entries will overwritten with the new value.

The Implementation of the Property List is a HashMap. For optimal
usage is the standard procedure to append new Properties to the List. The
Method clear() allows to empty the whole list. In the case a property already
exist, the entry get updated with the new value. Best flexibility we reached
with options to manipulate the property list: add, addList, remove and update.
The Implementation provides no sorting strategy for the property list. The
method add() protect the List in the case an entry already exist the method
return false.

**FileList:**
* **API Interface** org.europa.together.business.[PropertyReader](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/PropertyReader.java)
* **Implementation** org.europa.together.application.[PropertyReaderImpl](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/PropertyReaderImpl.java)

**Sample:**
```java
PropertyReader propertyReader = new PropertyReaderImpl();

propertyReader
    .appendPropertiesFromFile("dir/file.properties");

if(propertyReader.count() > 0) {

    boolean test = propertyReader
        .getPropertyAsBoolean("test.type.boolean");
    int number = propertyReader
        .getPropertyAsInt("test.type.int");
    String text = propertyReader
        .getPropertyAsString("test.type.string");
    float digit = propertyReader
        .getPropertyAsFloat("test.type.float");
    double bigNumber = propertyReader
        .getPropertyAsDouble("test.type.double");
}

propertyReader.addProperty("key", "value");
propertyReader.updateProperty("key", "new value");
propertyReader.removeProperty("key");

```