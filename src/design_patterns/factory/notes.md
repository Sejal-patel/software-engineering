- a factory method is the one who returns objects at runtime basedon the client's requirement.
- in DI, the high-level modules(business logic) should not directly depend on the low-level modules(implementation details). instead both should depend on the abstraction(interfaces or abstract classes).

### without pattern

- the User Service object is tightly coupled or dependent on MySQLDb object. If we want to use the MongoDb then we have to replace the Db instantiation with MongoDb object instantiation.
This is primarily violating dependency inversion principle.
- Business logic depends directly on concrete tools (new MySQLDb()).
- For adding new tools it requires editing existing business logic classes(UserService class).
- Testing becomes hard to run as it runs the low level code.

- we will use abstract Database class as we have properties also such as url, DB password, pool size, etc.
- Create a Query interface and Transaction interface as well.

Problem: 
- Database class is violating SRP. it has both non-factory methods and factory methods. Ideally we must seggregate factory methods and non-factoery methods.
- This seggregation of factory methods into a separate factory class is called Abstract Factory pattern.
- a business class must have all non-factory methods.



### With pattern

- To implement DI, or loosely couple the user service class with Db class is to implement abstraction i.e either interface or abstract class.
- if we only have to provide abstract method then go with interface but if you want to have some attributes along with the methods then go with abstract class.


- Abstract Factory pattern - 