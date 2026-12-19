### OOPs doubts

- why do we need constructor overloading? what is the practical use of it?
- what is the need of copy constrcutor?
- How is that i can assign the parent class type ref but child class object to a child class ref in copy constructor
    - no, we cannot assign the parent ref child class construcotr to Child ref. you must downcast it first to assign.

- Why do we need ocnstructor overloading?
- Ans: Constructor overloading gives callers flexible ways to initialize an object depending on what data is available at creation time, without forcing them to pass dummy values like null or 0.
In real-world Java applications, constructor overloading is typically handled via telescoping constructors (chaining simpler constructors to a main "master" constructor using this(...)).
    - Required vs optional parameters: create a minimal constructor with required parameters and a master constructor with all parameters.
    - Accepting different input formats: ReportReader constructor can get source file path string or File object.
    - Dependency injection
    - new object creation vs copy constructor
    - Testing vs Production environment: a default/public constructor wires up the real production dependency. new PaymentService() creates a real StripeClient.
    a package-private constructor lets your unit tests pass mock object.
