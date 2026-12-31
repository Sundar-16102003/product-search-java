# Product Search in Java

A simple Java console program to search for a product by ID.

## What it does

- Stores products in an `ArrayList`
- Takes a product ID from the user with `Scanner`
- Checks each product ID using a loop and the `==` operator
- Prints `found` when the ID matches
- Prints `not found` when no product matches

## Run

```sh
javac -d out src/Main.java
java -cp out Main
```

## Example

```text
Enter ProductId:2
found
```

## Concepts used

- Classes and objects
- Constructor
- Getter method
- `ArrayList`
- `Scanner`
- Loop and condition
