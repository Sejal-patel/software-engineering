### Structural design patterns:

- class orchestration
- how do we structure the classes so that the classes can comunicate with each other.
- it helps to structure the classes or your code bases to make it highly reusable and maintainable code.

- Adapter
- Facade
- Flyweight
- Decorator

### Adapter pattern

- it helps you to communicate between two incompatible surfaces.
- what are incompatible surfaces? 

- Target interface: interface which is implemented by the Adapters. Example : BankAPI
- Adapters: the classes which implements the target interface to provide communication between 2 incompatible classes such as Phonepe and Yes bank API or ICICI bank API. Example: YesBankAdapter
- Adaptees: the concrete classes which is used by the adapters. Example YesBankAPI.

### Facade pattern:

- when you call multiple sub-systems within a single function or interface then this is called a facade system.
- facade is an outer boundary to a multiple steps.
- 
