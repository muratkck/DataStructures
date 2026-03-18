# Generics
- Generic class = parameterized class = clas with a parameter for a type

## Limitations on Type Parameter Usage
- The type parameter cannot be used in simple expressions using new to create a new object
- For instance, the type parameter cannot be used as a constructor name or like a constructor:
`T object = new T();`
`T[] a = new T[10];`
These are not allowed!

## Limitations on Type Parameter Instantiation
- Arrays such as the following are illegal:
`Pair<String>[] a = new Pair<String>[10];`
This type of usage is not allowed!