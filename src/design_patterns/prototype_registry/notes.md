### Prototype 

- creational design pattern
- used to create a template object and copy of template objects using dependency inversion principle.
- the heavy template object creation happens once and uses it to create multiple copies of template object as the base template object will be available in memory. This helps as we dont have to query the db, or call API, etc to initialize certain attributes which are common for every object we can create a template object with the common attributes once and store it in memory and everytime when copying a template object we get the common attributes from template object and you can assign different values for attributes that requires specific values for every different copy we create.
- Basically we use reigstry to store the template objects, so any class which requires to create a copy, we pass the reference of that class to give the copy of the template object.
- Instead of creating objects of Iron man, THor, etc in clinet class, we create an interface between client class and other classes, so we get a common clone method to create object of desired type. i.e either thor or iron man
- Registry should be a singleton object.
- 