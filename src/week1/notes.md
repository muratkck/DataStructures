# Notes

## Public/ Private
- They are good practice to:
	– keep data private
	– keep most methods private
- **Well-defined interface** between classes - helps to eliminate errors

## Overloading
- Can have several versions of a method in class with different types/numbers of arguments
Fruit() {grams=50;}
Fruit(a,b) { grams=a; cals_per_gram=b;} 
- By looking at arguments Java decides which version to use

## Structure of a Java Program
- By convention, all class names in Java begin with a capital letter. 

## Variable
Java has two kinds of types
- primitive 
- reference

**Reference type** is associated with an object. The type of an object is a user-defined class.
**Primitive types** are predefined in the Java language and designate variables the have simple integer or real number values, character values, or logical values(true or false).


## Boolean Operators
**Short-circuit evaluation:** The computer evaluates the operands from left to right and stops as soon as the logical value of the entire expression is known.
`x != 0.0 && 20/x < 1`
- The division is not done if x is 0.0.

## Conditional Expression Operator
__Syntax__: condition ? expression(True) : expression(False)
`max = (x >= y) ? x : y;`


## Arrays
- An array is a different kind of entity called a reference variable
- It contains a value which is a reference (address) to the first location in the associated block of memory.
- A simple declaration of an array assigns it the value null. The array does not point to any actual memory locations.
- To allocate a block of memory for the array and assign the address of the block to the array variable, use the *new* operator. For instance, the following statement allocates four integer elements:
`int[] intArr = new int[4];`
- Java provides an "enhanced for" statement that allows for a *read-only scan* of an array without using indices.
**Syntax:** `for (Type varName : arrayName) {...}`

### Arrays as Method Parameters
- In a declaration of an array, the name is a reference that designates the address of the block of memory that holds the array elements.
- When a method has an array parameter, call the method by passing the name of an existing array argument.
- This has the effect of passing a reference to the method identifying the sequence of elements

## Buffering
**Not buffered:** each byte is read/written from/to distk as soon as possible
- little delay for each byte
- a disk operation per byte -> *higher overhead*
**Buffered:** reading/writing in *chunks*
- some delay for some bytes
- a disk operation per a buffer of bytes -> *lower overhead*


## StringTokenizer
Can be used to parse a line into words:
- default delimiters are *white space(space, tabl, and newline)*

## Path Names
**Path name:** gives name of file and tells which directory the file is in
**Relative path name:** gives the path starting with the directory that  the program is in

## File & Streams Summary
* Text files contain strings of printable characters; they look intelligible to humans when opened in a text editor.
* Binary files contain numbers or data in non-printable codes; they look unintelligible to humans when opened in a text editor.
* Java can process both binary and text files, but binary files are more common when doing file I/O.
* The class *ObjectOutputStream* is used to write output to a binary file.
* The class *ObjectInputStream* is used to read input from a binary file.
* Always check for the end of the file when reading from a file.
* A file name can be read from the keyboard into a string variable and the variable used in place of a file name.
* The class *File* has methods to test if a file exists and if it is read-and/or write-enabled.
* Serializable class objects can be written to a binary file.


