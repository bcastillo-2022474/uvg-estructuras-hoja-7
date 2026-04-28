# Hoja de Trabajo 7 — Árboles Binarios de Búsqueda

English-Spanish dictionary backed by a Binary Search Tree (BST).

## Project structure

```
hoja-7/
├── src/
│   ├── Association.java   # Generic key-value pair; BST node data
│   ├── BinaryTree.java    # Generic BST (insert, search, in-order)
│   └── Dictionary.java    # Main program
├── test/
│   └── BinaryTreeTest.java
├── lib/
│   └── junit-platform-console-standalone-1.10.2.jar
├── diccionario.txt        # Dictionary input (english, spanish) pairs
└── texto.txt              # English text to translate
```

## Requirements

- Java 11+

## Compile

```bash
mkdir -p out/src out/test

# Main classes
javac -d out/src src/Association.java src/BinaryTree.java src/Dictionary.java

# Tests
javac -cp out/src:lib/junit-platform-console-standalone-1.10.2.jar \
      -d out/test test/BinaryTreeTest.java
```

## Run

```bash
java -cp out/src Dictionary diccionario.txt texto.txt
```

Output:
1. **In-order traversal** — all dictionary entries sorted alphabetically by the English word.
2. **Translation** — each word in `texto.txt` translated to Spanish. Words not found in the dictionary are wrapped in asterisks (e.g. `*asked*`).

Example:

```
=== In-order traversal (sorted by English) ===
(book, libro) (car, coche) ... (woman, mujer) (yes, sí)

=== Translation ===
el mujer *asked* *me* *to* *do* *my* tarea *about* *my* pueblo.
```

> Note: lookup is case-insensitive.

## Run unit tests

```bash
java -jar lib/junit-platform-console-standalone-1.10.2.jar \
     --class-path out/src:out/test \
     --select-class BinaryTreeTest
```

10 tests covering `insert` and `search` — all should pass.

## Dictionary file format

One association per line:

```
(english_word, spanish_word)
```
