@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: flexJSON 3.3 | Hibernate Validator 5.4.1 | Hibernate 4.3.11 | Spring 4.3.11

This implementation of the DAO organize all Database operations for the
defined Domain Objects. Domain Object are placed in the package domain
and can be identified by the @Entity Annotation above the Class definition.
The Basic operations are CRUD (Create, Read, Update and Delete). The
DAO implementation covers besides the main CRUD operations serialization
and deserialization as JSON Objects. This strategy avoiding code duplications.
All specialized DAO implementation objects inherit these generic Methods
from the the DAO Interface.

**FileList**:
* **API Interface** org.europa.together.business.GenericDAO
* **Implementation** org.europa.together.application.GenericDAOImpl
* **Configuration** spring-dao.xml