# Hoja de Trabajo 7 — Árboles Binarios de Búsqueda

English-Spanish dictionary backed by a Binary Search Tree (BST).

---

## Requirements

- Java 11 or higher

Check your version with:
```bash
java -version
```

---

## Project structure

```
hoja-7/
├── src/
│   ├── Association.java      # Generic key-value pair used as BST node data
│   ├── BinaryTree.java       # Generic BST: insert, search, in-order traversal
│   └── Dictionary.java       # Main program
├── test/
│   └── BinaryTreeTest.java   # Unit tests for insert and search
├── lib/
│   └── junit-platform-console-standalone-1.10.2.jar
├── diccionario.txt           # Dictionary: (english, spanish) pairs
├── texto.txt                 # English text to translate
└── README.md
```

---

## Step 1 — Create output directories

Run this once before compiling:

```bash
mkdir -p out/src out/test
```

---

## Step 2 — Compile

Compile the main classes:

```bash
javac -d out/src src/Association.java src/BinaryTree.java src/Dictionary.java
```

Compile the tests:

```bash
javac -cp out/src:lib/junit-platform-console-standalone-1.10.2.jar \
      -d out/test test/BinaryTreeTest.java
```

---

## Step 3 — Run the program

```bash
java -cp out/src Dictionary diccionario.txt texto.txt
```

You can replace `diccionario.txt` and `texto.txt` with any other files as long as they follow the same format.

**What it prints:**

1. **In-order traversal** — every entry in the dictionary, sorted alphabetically by the English word.
2. **Translation** — every word in `texto.txt` translated to Spanish. Words not found in the dictionary are wrapped in asterisks.

**Example output:**

```
=== In-order traversal (sorted by English) ===
(book, libro) (car, coche) (cat, gato) ... (woman, mujer) (yes, sí)

=== Translation ===
el mujer *asked* *me* *to* *do* *my* tarea *about* *my* pueblo.
```

> Lookup is case-insensitive: "The", "THE", and "the" all match the same entry.

---

## Step 4 — Run the unit tests

```bash
java -jar lib/junit-platform-console-standalone-1.10.2.jar \
     --class-path out/src:out/test \
     --select-class BinaryTreeTest
```

There are 10 tests covering `insert` and `search`. Expected result: all 10 pass, 0 fail.

---

## Dictionary file format

One association per line, using this exact format:

```
(english_word, spanish_word)
```

Example:
```
(house, casa)
(dog, perro)
(homework, tarea)
```
