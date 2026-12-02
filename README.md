<div align="center">

# ☕ Java Mastery: From Core Fundamentals to Advanced DSA

[![Java](https://img.shields.io/badge/Language-Java%208%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![DSA](https://img.shields.io/badge/Focus-Data%20Structures%20%26%20Algorithms-007396?style=for-the-badge&logo=java&logoColor=white)](#)
[![Lectures](https://img.shields.io/badge/Curriculum-37%20Structured%20Lectures-2EA44F?style=for-the-badge)](#)
[![Maintenance](https://img.shields.io/badge/Maintained-Yes-blue?style=for-the-badge)](https://github.com/navdeep-moundekar/java-mastery)

**A comprehensive, code-first repository documenting an end-to-end journey through Java programming, Object-Oriented Design, custom data structure implementations, and classic algorithmic paradigms.**

[Explore the Code](#-curriculum--architecture-breakdown) • [Getting Started](#-getting-started) • [Algorithmic Highlights](#-key-implementations--complexity-reference)

</div>

---

## 📖 Overview

**Java Mastery** is a structured, lecture-by-lecture archive of **37 progressive modules** organized across four core files (`part1.java` through `part4.java`). Rather than relying solely on built-in libraries, this repository emphasizes **first-principles understanding**—building foundational data structures like `ArrayList`, `LinkedList`, `Stack`, `Queue`, `HashMap`, and `Trie` completely from scratch before leveraging the Java Collections Framework.

### ✨ What Makes This Repository Stand Out
* **Zero-to-Hero Progression:** Seamless transition from `"Hello World"` and console I/O to advanced graph theory algorithms like Tarjan's Articulation Points and Kosaraju's Strongly Connected Components.
* **Built-From-Scratch Internals:** Manual memory/pointer manipulation for Linked Lists, dynamic array resizing for `ArrayList`, circular array indexing for Queues, and separate-chaining bucket rehashing for `HashMap`.
* **Interview-Ready Problem Solving:** Includes classic algorithmic patterns such as Backtracking (N-Queens, Sudoku), Divide & Conquer (Merge & Quick Sort), Floyd's Cycle Detection, and Subarray Prefix Sums.

---

## 🗺️ Curriculum & Architecture Breakdown

### 🟢 Part 1: Java Fundamentals & Core Syntax ([`part1.java`](./part1.java))
> **Lectures 1 – 13** | *Building a rock-solid foundation in procedural programming, memory types, and string manipulation.*

* **Environment, I/O & Type System:**
  * Package declarations, `main` method anatomy, and standard output streams (`print` vs. `println`).
  * Primitive data types (`byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`), constants using the `final` keyword, and interactive user input via `java.util.Scanner`.
* **Control Flow & Iterative Logic:**
  * Conditional branching using `if-else-if` ladders and multi-branch `switch-case` statements.
  * Entry-controlled (`for`, `while`) and exit-controlled (`do-while`) loops, including nested interactive menu loops.
* **Algorithmic Pattern Printing (14 Classic Patterns):**
  * Mastering nested loop coordinate geometry through solid/hollow rectangles, half/inverted pyramids, Floyd's triangle, $0$-$1$ binary triangles, butterfly matrices, palindromic number pyramids, and full diamonds.
* **Functions, Methods & Modularity:**
  * Method signatures, return types (`void` vs. primitives/objects), parameter passing, and mathematical utilities (factorials, prime verification using $\sqrt{n}$ optimization, parity checks, and formatted multiplication tables).
* **Arrays & String Internals:**
  * **1D & 2D Arrays:** Static vs. dynamic initialization, jagged arrays, matrix traversal, and linear search.
  * **Strings & `StringBuilder`:** Understanding String Pool immutability (`.equals()` vs. `==`), lexicographical comparison (`.compareTo()`), substring extraction, type parsing (`Integer.parseInt`), and $O(1)$ amortized mutable string mutations using `StringBuilder`.

---

### 🟡 Part 2: Bit Manipulation, Sorting, Recursion & Backtracking ([`part2.java`](./part2.java))
> **Lectures 14 – 22** | *Transitioning from iterative logic to binary operations, recursive state trees, and divide-and-conquer.*

* **Operators & Bitwise Manipulation:**
  * Unary pre/post increment-decrement mechanics, relational/logical operators, and base conversions (Binary, Octal, Hexadecimal).
  * Low-level bitmasking techniques: **Get Bit** (`(n >> i) & 1`), **Set Bit** (`n | (1 << i)`), **Clear Bit** (`n & ~(1 << i)`), and **Update Bit**.
* **Elementary Sorting Algorithms:**
  * In-place comparison sorting implementations with step-by-step index swapping: **Bubble Sort**, **Selection Sort**, and **Insertion Sort**.
* **Recursion Mastery (Parts 1 – 3):**
  * *Mathematical Recursion:* Counting sequences, cumulative sums, factorials, Fibonacci series, and fast exponentiation optimizing $O(n)$ down to $O(\log n)$.
  * *String & Array Recursion:* **Tower of Hanoi**, recursive string reversal, first/last character occurrence tracking, sorted array verification, shifting target characters to the end, deduplication via boolean frequency maps, **Subsequences**, **Unique Subsequences** (using `HashSet`), and **T9 Keypad Combinations**.
  * *Combinatorics & State Exploration:* String permutations, grid path counting from $(0,0) \to (n,m)$, $1 \times m$ floor tiling combinations, single/pair party invitation ways, and power-set subset generation.
* **Backtracking & Constraint Satisfaction:**
  * **N-Queens Problem:** Placing $N$ queens on an $N \times N$ chessboard without mutual attacks across rows, columns, and diagonals.
  * **Sudoku Solver:** Recursive $9 \times 9$ grid solver validating row, column, and $3 \times 3$ sub-box constraints.
* **Divide & Conquer Sorting:**
  * **Merge Sort:** Recursive array halving and linear two-pointer merging ($O(n \log n)$).
  * **Quick Sort:** Pivot partitioning and in-place sub-array sorting.

---

### 🟠 Part 3: Object-Oriented Programming & Linked Lists ([`part3.java`](./part3.java))
> **Lectures 23 – 27** | *Designing modular software systems and mastering dynamic pointer-based memory structures.*

* **Object-Oriented Programming (OOP) Pillars:**
  * **Classes, Objects & Constructors:** Blueprint instantiation, `this` keyword reference, Non-Parameterized, Parameterized, and Copy Constructors.
  * **Polymorphism:** Compile-time static binding (**Method Overloading**) and runtime dynamic binding (**Method Overriding**).
  * **Inheritance Hierarchies:** Single-level, Multi-level, Hierarchical, and Multiple Inheritance achieved via `interface` contracts.
  * **Encapsulation & Abstraction:** Data hiding using `public`, `protected`, and `private` access modifiers with getters/setters; blueprint enforcement via `abstract` classes and interfaces; class-level memory sharing with `static`.
* **Dynamic Arrays (`ArrayList`):**
  * Standard `java.util.ArrayList` operations (`add`, `get`, `set`, `remove`, `Collections.sort`) alongside problem-solving exercises (min/max bounds, ascending sort validation).
  * **Custom `MyArrayList` From Scratch:** Built internally with a backing primitive array and automatic $2\times$ capacity `grow()` reallocation.
* **Singly Linked Lists:**
  * Built-in `java.util.LinkedList` deque methods (`addFirst`, `addLast`, `removeFirst`, `removeLast`).
  * **Custom `LL` From Scratch:** Node pointer manipulation supporting head/tail/middle/indexed insertions, deletions, value searching, and threshold filtering.
  * **Core Linked List Algorithms:**
    * In-place **Iterative Reversal** and **Recursive Reversal**.
    * **One-Pass Removal** of the $N^{\text{th}}$ node from the end.
    * **Palindrome Verification** using slow/fast midpoint discovery and second-half reversal.
    * **Floyd's Cycle-Finding Algorithm** to detect and break loops in cyclic lists.

---

### 🔴 Part 4: Advanced Data Structures & Graph Theory ([`part4.java`](./part4.java))
> **Lectures 28 – 37** | *Mastering hierarchical trees, prefix tries, hash tables, and complex network algorithms.*

* **Stacks (LIFO) & Queues (FIFO):**
  * **Stacks:** Implemented using Linked Lists, ArrayLists, and Java's `Stack` class—featuring recursive **Push at Bottom** and **Stack Reversal**.
  * **Queues:** Standard Array Queue, **Circular Queue** (modulo wrap-around arithmetic), Linked List Queue, Java Collections (`LinkedList` & `ArrayDeque`), and **Queue using Two Stacks**.
* **Binary Trees & Binary Search Trees (BST):**
  * **Binary Trees:** Preorder array deserialization, DFS traversals, **BFS Level-Order Traversal** using `null` level delimiters, node count, node sum, tree height, tree diameter ($O(n^2)$ naive vs. $O(n)$ single-pass `TreeInfo`), and subtree matching.
  * **Binary Search Trees:** Ordered insertion, binary search, **3-Case Node Deletion** (leaf node, single child, and two children via Inorder Successor), range queries $[X, Y]$, and root-to-leaf path enumeration.
* **Hashing & Custom HashMap Internals:**
  * `HashSet` iteration and `HashMap` key-value operations.
  * **Custom `HashMap<K, V>` From Scratch:** Generic hash table implementing `hashCode()` bucket indexing, **Separate Chaining** via `ArrayList<LinkedList<Node>>`, load-factor monitoring ($\lambda > 2.0$), and dynamic **Rehashing**.
  * **HashMap Interview Problems:** Majority Element ($> \lfloor n/3 \rfloor$), Set Union & Intersection, Reconstructing Travel Itineraries from tickets, and Subarray Sum Equals $K$ using prefix sums.
* **Trie (Prefix Tree):**
  * $26$-way character node architecture supporting `insert`, `search`, `startsWith` prefix matching, **Word Break** segmentation, counting unique substrings via suffix insertion, and finding the **Longest Word with All Prefixes**.
* **Graph Theory & Network Algorithms:**
  * **Representations & Traversals:** Unweighted and weighted Adjacency Lists (`ArrayList<Edge>[]`), **BFS** (with disconnected component handling), **DFS**, and **All Paths from Source to Target** via backtracking.
  * **Cycle Detection & Ordering:** Cycle detection in **Directed Graphs** (recursion stack tracking) and **Undirected Graphs** (parent tracking), plus **Topological Sorting** on DAGs.
  * **Shortest Paths & Minimum Spanning Trees (MST):**
    * **Dijkstra's Algorithm:** Greedy shortest path using a `PriorityQueue` (`Comparable`).
    * **Bellman-Ford Algorithm:** Dynamic edge relaxation supporting negative edge weights.
    * **Prim's Algorithm:** Greedy Minimum Spanning Tree cost calculation.
  * **Advanced Connectivity:**
    * **Kosaraju's Algorithm:** Finding Strongly Connected Components (SCCs) using topological ordering and graph transposition.
    * **Tarjan's Algorithm:** Identifying **Bridges** and **Articulation Points** using discovery time (`dt`) and lowest reachable ancestor (`low`).

---

## 📊 Key Implementations & Complexity Reference

| Data Structure / Algorithm | Location | Time Complexity | Space Complexity |
| :--- | :--- | :---: | :---: |
| **Binary Exponentiation (`powlog`)** | `part2.java` | $O(\log n)$ | $O(\log n)$ |
| **Merge Sort / Quick Sort** | `part2.java` | $O(n \log n)$ | $O(n)$ / $O(\log n)$ |
| **N-Queens Backtracking** | `part2.java` | $O(N!)$ | $O(N^2)$ |
| **Floyd's Cycle Detection & Removal** | `part3.java` | $O(n)$ | $O(1)$ |
| **Fast Tree Diameter (`TreeInfo`)** | `part4.java` | $O(n)$ | $O(h)$ |
| **Custom HashMap (`put` / `get`)** | `part4.java` | $O(1)$ amortized | $O(n)$ |
| **Trie Search & Prefix Lookup** | `part4.java` | $O(L)$ | $O(N \cdot L)$ |
| **Dijkstra's Shortest Path** | `part4.java` | $O((V + E) \log V)$ | $O(V)$ |
| **Bellman-Ford Shortest Path** | `part4.java` | $O(V \cdot E)$ | $O(V)$ |
| **Kosaraju's SCC & Tarjan's Bridges** | `part4.java` | $O(V + E)$ | $O(V)$ |

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher (`javac -version` to verify).
* **IDE / Editor:** IntelliJ IDEA, Eclipse, VS Code (with Extension Pack for Java), or any terminal.

### Installation & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com/navdeep-moundekar/java-mastery.git
   cd java-mastery
   ```

2. **Running Individual Programs:**
   > **💡 Important Note:** Each `.java` file (`part1.java` – `part4.java`) acts as a multi-lecture compendium containing multiple standalone `public class` definitions. Because Java requires one public class per compiled file matching the filename:
   * Copy the specific class block you wish to execute into a temporary `Main.java` file (or an IDE Scratch File).
   * Ensure standard imports (`import java.util.*;`) are active at the top of the file.
   * Compile and run from your terminal:
     ```bash
     javac Main.java
     java Main
     ```

---

## 📁 Repository Map

```text
java-mastery/
├── part1.java      # Lectures 01–13: Basics, Loops, 14 Patterns, Functions, 1D/2D Arrays, Strings
├── part2.java      # Lectures 14–22: Bit Manipulation, Basic Sorts, Recursion, Backtracking, Merge/Quick Sort
├── part3.java      # Lectures 23–27: OOP Pillars, Custom ArrayList, LinkedLists & Cycle Algorithms
├── part4.java      # Lectures 28–37: Stacks, Queues, Trees, BST, Custom HashMap, Tries & Graph Algorithms
└── README.md       # Project documentation and curriculum guide
```

---

<div align="center">

### 🤝 Contributing & Connect

Found a bug, edge case, or an even cleaner optimization? Feel free to open an **Issue** or submit a **Pull Request**!

**Maintained by [Navdeep Moundekar](https://github.com/navdeep-moundekar)**  
*If this repository helped you on your Java & DSA journey, consider giving it a ⭐!*

</div>
