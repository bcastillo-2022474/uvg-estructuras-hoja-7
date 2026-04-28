# Hoja de Trabajo 7 — Árboles Binarios de Búsqueda

English-Spanish dictionary backed by a Binary Search Tree (BST).

---

## Requirements

- Java 11 or higher
- Maven 3.6 or higher

Check your versions:
```bash
java -version
mvn -version
```

---

## Project structure

```
hoja-7/
├── src/
│   ├── main/java/
│   │   ├── Association.java      # Generic key-value pair used as BST node data
│   │   ├── BinaryTree.java       # Generic BST: insert, search, in-order traversal
│   │   └── Dictionary.java       # Main program
│   └── test/java/
│       └── BinaryTreeTest.java   # Unit tests for insert and search
├── diccionario.txt               # Dictionary: (english, spanish) pairs
├── texto.txt                     # English text to translate
└── pom.xml
```

---

## Step 1 — Compile

```bash
mvn compile
```

Maven will automatically download JUnit and any other dependencies on the first run.

---

## Step 2 — Run the tests

```bash
mvn test
```

There are 10 tests covering `insert` and `search`. Expected result: all 10 pass, 0 fail.

---

## Step 3 — Run the program

```bash
mvn exec:java -Dexec.mainClass=Dictionary -Dexec.args="diccionario.txt texto.txt"
```

Or compile a jar first and run it directly:

```bash
mvn package
java -cp target/hoja7-1.0.jar Dictionary diccionario.txt texto.txt
```

**What it prints:**

1. **In-order traversal** — every entry in the dictionary sorted alphabetically by the English word.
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

## Dictionary file format

One association per line:

```
(english_word, spanish_word)
```

Example:
```
(house, casa)
(dog, perro)
(homework, tarea)
```
