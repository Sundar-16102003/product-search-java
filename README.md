<div align="center">

# Product Search in Java

![Java](https://img.shields.io/badge/Java-Core-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Console App](https://img.shields.io/badge/Console-App-black?style=for-the-badge)
![Fresher Project](https://img.shields.io/badge/Fresher-Project-green?style=for-the-badge)

A simple Java console program to search for a product by ID.

</div>

## What it does

- Stores products in an `ArrayList`
- Takes a product ID from the user with `Scanner`
- Checks each product ID using a loop and the `==` operator
- Prints `found` when the ID matches
- Prints `not found` when no product matches

## Try these inputs

| Input ID | Output |
| --- | --- |
| `1` | `found` |
| `2` | `found` |
| `3` | `found` |
| `5` | `not found` |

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

<details>
<summary><b>How the search works</b></summary>

1. The user enters a product ID.
2. The loop checks products one by one.
3. `getByprodId()` gives each product's ID.
4. `==` checks whether it matches the entered `prodId`.
5. If it matches, the program prints `found` and stops with `return;`.
6. If no product matches, it prints `not found`.

</details>

## Concepts used

- Classes and objects
- Constructor
- Getter method
- `ArrayList`
- `Scanner`
- Loop and condition
- `return;` to stop the `main` method
