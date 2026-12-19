Encapsulation : Encapsulation is binding data members and methods together inside a class to achieve a desired level of access.

- Access modifiers: these are the keywords required to achieve desired level of access of data members and methods of a class.

  - private : the private members can be accessible only inside the class.
    ex: balance is required to be private.
  - default: data members and methods can be accessed within the class and its package.
  - public : data members and methods can be accessed anywhere in the entore project.
    ex.: rate of interest can be accessible anywhere in the project.
  - protected :
   
- a single .java file can have multiple classes but one java file can have only one public class.
- the name of the java file should be public class name. if there is no public class then the file can have any class name.
  

- Getters and Setters:
  - methods that are used to read and write the private members.
  - getters and setters are used to add validations on data members. if we make it public then it will be misused by any developer or users. it helps you achieve granular level of control on variables.
  - when you want to avoid overwriting values to any data member then you can only expose a getter method such as rate of interest data member.
  - generally, these methods are public.

- Constructors:
  -  `Student s = new Student();`
     -  Student : data type
     -  s : reference variable, created on stack memory
     -  new : used to allocate memory for data members. assigns default values.
     -  Student() : a special function called constructor which is used to assign the values to the data members.
  - Constructor is called while creating the object.
  - Constructor has same name as class name.
  - there is no return type of constructor, which means it doesnt have void type also.
  - Constructor helps you to initialize the datamembers in a single line instead of wrting multiple lines to assigns the values by creating an arg-constructor.
  - setters can also be used to initliaze the values but sometimes you need to initialize values while object creation only.
  - Either Java or the programmer will write the constructor. if we do not write any constructor then Java will provide a default no-arg constructor. But if we have defined any type of construcotr then java will not provide a default constructor.
  - a class can have multiple constructors.
  
- this keyword: `this` is used to refer the current object.