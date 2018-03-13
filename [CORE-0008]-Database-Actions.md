@**since**: 1.0 > @**api-version**: 1.0 > **Dependencies**: Hibernate 3CPO 4.3.11.Final

DatabaseActions implements a direct JDBC Access to the configured DBMS.
This allows to send direct SQL Statements out of the DAO. The Connection
Pool 3CPO holds the Database connection alive and optimize with this strategy
the performance of the whole Application. The 3CPO is the same Connection
Pool which is used in the configuration for the DAO.
