### Builder pattern

- It is a creational design pattern
- Builder is used to cerate a complex object step-by-step.

### problem with constructors with lot of attributes:
- difficult to read and understand.
- on adding new attributes, existing constructor breaks so you need to write all possible constructors, which cant be possible all the time.
- order of inputs can go wrong.
- if you create a map of String type key and Object type value, still you may get parsing error when user passes value of mismatched data type.
- Create a Builder class and add setter and getter for all the attritbutes, so that it enables client to set a partial set of attributes, set attribtues in any order, also add support for a new attribute and it will still not break the existing client code.
- whichever client consumes this as API or wants to create the Student object has to first create a Builder object, but the client must not be responsible to create the Builder object and set the values.
- As per SRP, it should be Student class's responsibility to create and return the Builder class object, so we add a static method - getBuilder() in Student class.
- Writing setters for every attribute in multiple lines looks tedious, so we can instead write the entire setter methods in the same line. So we set the attribute value and return the Builder object from every setter methods. This way every next setter method gets the same builder object for which previous setter has already set the attributes.
- So now the builder is completely responsible for creating the Student object and set the attributes of student and return Student object.
- Even the validation of the attributes will be handled in Builder class only.
- Now, the client can pass a new Builder object to create a Student object, but we should not allow them to create a Student object only, so we make the Student constructors private, and hence we need to move all the Builder class into the Student class, as we cannot build a Student object in Builder class now.
- Since the Builder class is now an inner class of Student class, and we need to create a object of Builder class without making an object of Student class so we make the Builder class static.


Note: best replacement for map or dictionary is a class.