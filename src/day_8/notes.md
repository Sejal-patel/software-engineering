## Day 8 — Classes & Objects (Part 1)

**Today's Topics**

1. Why Classes Exist
2. What is an Object?
3. What is a Class?
4. Class vs Object
5. Creating Objects using new
6. Instance Variables
7. Memory-Level Intuition (High Level)


### 1. Why clases exist?

**Imagine a World Without Classes**

Suppose we want to store information about a student.

```java
String name1 = "Rahul";
int age1 = 20;
double marks1 = 85.5;
```

Now second student:

```java
String name2 = "Priya";
int age2 = 21;
double marks2 = 91.0;
```

Third student:

```java
String name3 = "John";
int age3 = 19;
double marks3 = 78.5;
```

Problem?

As students increase:

```
name100
age100
marks100
```

Code becomes:

```
messy
hard to maintain
hard to model reality
Observation
```

All students have:

```
name
age
marks
```

Same structure.

Only values differ.

This Leads To A Big Idea

Instead of repeatedly creating variables:

Let's create a: `Student template`

This template is called: `Class`

**Java Equivalent**

Blueprint: `Class`

Actual Car: `Object`

First Definition

A class is:

```
A blueprint/template used to create objects.
Object
```

An object is:

```
A real instance created from a class.
```

Example

Blueprint:

```java
class Student {

}
```

Actual object:

```java
Student s1 = new Student();
```

**Important Question**

Does the class itself represent an actual student? **`No.`**

It only describes:

```what a student should look like```

Think Like Architecture

Blueprint of a house:

**```NOT a house```**

Actual built house:

**```House object```**

Same idea.

### 5. Creating Objects

```java
Student s1 = new Student();
```

Read this like:

```
Create a new Student object
and store its reference in s1
```

1. so `new Student()` creates an object and `s1` holds the reference to the object.

2. s1 is a reference variable of type Student.

3. The s1 reference variable gets created in stack memory and the object get created in Heap memory along with its data members.
   
### 6. Instance variables

```java
String name;
int age;
double mark;
```

name, age, marks are the instance or non-static variables of the object. These are also called data members of the object.

```java
Student s2 = new Student();
```

When an object gets created without explicit initializatio, then java initializes it with default initial values.

```
Student Object

name = null
age = 0
marks = 0.0
```

When data members are assigned values then the object looks like below in heap memory.

```java
s2.name = "Priya";
s2.age = 21;
s2.marks = 91.0;
```
```
Student Object

name = Priya
age = 21
marks = 91.0
```

