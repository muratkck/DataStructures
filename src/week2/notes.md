# Abstract Data Types
An *Abstract Data Type (ADT)* is
- a set of values
- a set of operations, which can be applied uniformly to all these values

ADT is a data type whose internal representation is hidden. They are language independent.

## Java ADTs
- Keep data representation with *private* access modifier
- Define interface as operations having *public* access modifier.

**Advantage:** can switch to polar representation without changing client.
- All of the data types we have created are actually ADTs!

## Classes in Java
- The possible values of a class are called *objects*
- The operations on the objects are called *methods*
- The *data representation* is all the fields that are contained within the object
If there is no external access to the data representation(fields of a class), you have an *abstract data type*

## Setters and Getters
We can claim that a class is an abstract data type if we make all data private. However, if we then provide unlimited access by providing simple getters and setters for everything, we are only fooling ourselves.

### Rules
- Only supply getters and setters if there is a clear use for them
- Do no supply getters and setters that depend on the particular implementation you are using
- Never write a setter that could be used to create an invalid object!
  * Your setters should do all possible error checking before they change the object(age > 0 for age field).

## Contracts
Every ADT should have a contract (or specification) that:
- Specifies the set of valid values of the ADT
- Specifies, for each operation of the ADT:
  * Its name
  * Its parameter types
  * Its result type, if any
  * Its observable behavior
- Does not specify:
  * The data representation
  * The algorithms used to implement the operations


## Points
* Design Principle: "Program to an interface, not an implementation"
`List myList = new ArrayList();`


## Summary
- Data Type: values, representations, and operations
- Abstract Data Type: values and operations, not representations
- An ADT should provide *A contract*, and a necessary and sufficient set of operations for the intended use of the ADT
- Depend on the *abstraction*, not the particular *implementation*
- Hiding the details of the implementation is called *encapsulation (data hiding)*.
- **Constructors:** these operations are used whenever we want to create a new object of that particular type.
- **Destructors:** these are operations that are going to be executed when an object is removed from the system.
- **Inspectors:** these are operations that allows one to inspect the content of an object or test properties of the object without modif
- **Modifiers:** these are operations that either modify an object (Mutators) or generate new objects (Producers).