# Student Record Management Using a Binary Search Tree

A Java data-structures assignment that models student records with a **Binary Search Tree (BST)**, then demonstrates searching, deletion cases, tree traversals, sorting, utility statistics, and a small performance experiment.

## Value proposition

This project is a compact, executable demonstration of how a BST can organize student records by matriculation number while supporting core CRUD-style operations. It is especially useful for reviewing recursive tree algorithms, deletion by child count, traversal-based ordering, comparison searching, and basic algorithm-performance instrumentation in Java.

## Overview

`StudentBSTSystem.java` contains the complete implementation and demonstration program. Each record stores a matric number, student name, and CGPA. The BST orders nodes by matric number. The `main` method runs functional examples, edge cases, all four traversal styles, utility/statistics methods, a randomized 1,000-node performance test, CSV generation, and focused demonstrations for duplicate handling and the three BST deletion cases.

The repository also includes `students.csv`, a 20-record sample dataset with the columns `ID_Number`, `Name`, and `CGPA`, plus the course-provided report-format PDF. No external dataset or package manifest is present.

## Features

- Insert student records into a BST ordered by matric number.
- Search by matric number and print found/not-found results.
- Delete nodes using the standard three cases:
  - a leaf node;
  - a node with one child; and
  - a node with two children, replaced with its in-order successor.
- Detect duplicate matric numbers and reject duplicate insertion.
- Traverse the tree using in-order, pre-order, post-order, and level-order traversal.
- Render a text-based BST diagram.
- Report height, node count, empty-tree state, minimum node, and maximum node.
- Convert the tree to a list in in-order sequence.
- Apply merge sort by student name (A–Z) and quicksort by CGPA in descending order.
- Exercise empty-tree, single-node, duplicate, and missing-key edge cases.
- Measure insertion of 1,000 randomized records, 100 random searches, 100 deletions, and in-order traversal using `System.nanoTime()`.
- Generate a CSV file containing 20 randomly generated student records when the program runs.

## Tech stack

| Area | Technology evidenced in the repository |
|---|---|
| Language | Java |
| Core library usage | `ArrayList`, `List`, `Collections`, `LinkedList`, `Queue`, `Random`, `PrintWriter`, and formatted console output from the Java standard library |
| Data structure | Custom binary search tree with linked `Node` objects |
| Input/output | Console output and CSV file generation |
| Sample data | `students.csv` with 20 student records |

## Repository structure

```text
.
├── StudentBSTSystem.java                         # BST, sorting helpers, demos, tests, CSV generation
├── students.csv                                  # 20-record sample student dataset
└── CCC2133_Assignment 2_Report_Format_SEM 1 (1).pdf  # Course report-format appendix
```

The Java source is intentionally self-contained: it has no Maven/Gradle project, dependency manifest, or separate test framework configuration.

## Workflow

```mermaid
flowchart LR
    A[Create StudentBST] --> B[Insert records by matric number]
    B --> C{Demonstrations}
    C --> D[Search and delete]
    C --> E[In-order, pre-order, post-order, level-order]
    C --> F[Merge sort by name / quicksort by CGPA]
    C --> G[Height, count, min, max, empty check]
    D --> H[Performance test with 1,000 randomized records]
    E --> H
    F --> H
    G --> H
    H --> I[Generate students.csv with 20 records]
```

## Setup and usage

### Prerequisites

Install a Java Development Kit (JDK) that provides both `javac` and `java`. The repository does not pin a Java version; the source uses standard Java APIs and `String.repeat`, so use a current JDK (Java 11 or newer is appropriate).

### Compile and run

From the repository root:

```bash
javac StudentBSTSystem.java
java StudentBSTSystem
```

The program is a scripted console demonstration rather than an interactive menu application. It prints the functional and edge-case demonstrations, traversals, statistics, and performance timings in sequence. During execution, `generateCSV("students.csv", 20)` rewrites `students.csv` with a newly generated 20-record sample; preserve a copy if you need to keep the checked-in sample unchanged.

### Clean compiled output

```bash
rm -f *.class
```

There are no package-manager install steps or deploy commands because no package manifest or web/runtime deployment configuration is included.

## Scope and artifacts

The course report-format PDF identifies the assignment scope as **Student Record Management Using Binary Search Tree (BST), Searching & Sorting**. The implemented artifact is the Java source file and its executable demonstrations; the CSV is supporting sample/generated data. The PDF is a report template/format appendix, not an implementation report or a benchmark result.

## Results and current status

The implementation contains demonstrations for the requested BST operations and includes a performance section for `n = 1000` that reports insertion, search, deletion, traversal time, remaining node count, and tree height. Because those timings are generated at runtime and are not stored as a results file, this repository does not establish a reproducible benchmark baseline. The source also randomizes insertion order and generated CGPAs, so observed timings and generated CSV values vary between runs.

At repository inspection time, the project contained meaningful source and data artifacts and no README or dependency manifest. Compilation could not be executed in this environment because `javac` was unavailable; validate with a locally installed JDK before relying on runtime output. No automated test suite or CI configuration is present.

## Future improvements

- Add a `README`-independent build configuration or a small `Makefile`/Gradle project and document the supported Java version explicitly.
- Separate the BST, sorting utilities, demo runner, and CSV generator into focused classes and packages.
- Add automated unit tests for duplicate insertion, missing-key search/deletion, all deletion cases, traversal ordering, and sorting order.
- Make benchmark inputs and random seeds configurable, and persist results so runs can be compared meaningfully.
- Validate CSV input and handle I/O with try-with-resources rather than rewriting the sample file unconditionally.
- Add an interactive command-line interface if the assignment evolves from a scripted demonstration into a reusable student-record tool.

## License

No license file is included in the repository.
