# SulthanLibrary

A dependency-free Java data structures and algorithms library built from scratch as the final project for the Algorithms and Data Structures course.

Every data structure is generic (`<T>`), encapsulates its internal nodes as `private static final` nested classes, avoids `java.util` collections, avoids printing directly to the console, tracks `size` for O(1) queries, remains reusable after `clear()`, and provides a readable `toString()`.

## Project Overview

- **Zero external dependencies**: plain Java 8+ sources with no third-party libraries.
- **No `java.util` collections inside the library**: `SulthanBinaryTree` and `SulthanGraph` reuse `SulthanQueue` internally.
- **Consistent public API**: clear return values or explicit exceptions instead of console side effects.
- **Package-per-topic layout**: each assignment topic lives in its own folder with its own `README.md`.
- **Runnable demos**: `demo/` provides standalone driver programs for manual verification of every package.

## Topic Mapping

### Data Structures

| Class | Package | Order / Type | Internal Design |
|-------|---------|--------------|-----------------|
| `SulthanLinkedList<T>` | `SulthanLibrary.linkedlist` | Positional / sequential | Singly linked nodes with `head` and `tail` |
| `SulthanQueue<T>` | `SulthanLibrary.queue` | FIFO | Singly linked nodes with `front` and `rear` |
| `SulthanStack<T>` | `SulthanLibrary.stack` | LIFO | Singly linked nodes with `top` |
| `SulthanBinaryTree<T>` | `SulthanLibrary.tree` | Level-order insertion | Binary nodes with `left` and `right` |
| `SulthanGraph<T>` | `SulthanLibrary.graph` | Weighted undirected simple graph | Linked vertices, adjacency edges, global edge list |

### Sorting Algorithms

| Class | Package | Supported Types | Worst Time | Extra Space |
|-------|---------|-----------------|------------|-------------|
| `BubbleSort` | `SulthanLibrary.sorting` | `int[]`, `long[]`, `float[]`, `double[]` | O(n^2) | O(1) |
| `SelectionSort` | `SulthanLibrary.sorting` | `int[]`, `long[]`, `float[]`, `double[]` | O(n^2) | O(1) |
| `InsertionSort` | `SulthanLibrary.sorting` | `int[]`, `long[]`, `float[]`, `double[]` | O(n^2) | O(1) |
| `ShellSort` | `SulthanLibrary.sorting` | `int[]`, `long[]`, `float[]`, `double[]` | O(n^2) | O(1) |
| `MergeSort` | `SulthanLibrary.sorting` | `int[]`, `long[]`, `float[]`, `double[]` | O(n log n) | O(n) |
| `QuickSort` | `SulthanLibrary.sorting` | `int[]`, `long[]`, `float[]`, `double[]` | O(n^2) | O(log n) |

## Repository Layout

```text
SulthanLibrary/
├── README.md
├── .gitignore
├── linkedlist/
│   ├── README.md
│   └── SulthanLinkedList.java
├── queue/
│   ├── README.md
│   ├── EmptyQueueException.java
│   └── SulthanQueue.java
├── stack/
│   ├── README.md
│   ├── EmptyStackException.java
│   └── SulthanStack.java
├── sorting/
│   ├── README.md
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
├── tree/
│   ├── README.md
│   └── SulthanBinaryTree.java
├── graph/
│   ├── README.md
│   └── SulthanGraph.java
└── demo/
    ├── README.md
    ├── MainLinkedList.java
    ├── MainQueue.java
    ├── MainStack.java
    ├── MainSort.java
    ├── MainTree.java
    └── MainGraph.java
```

## Build and Run

From the `SulthanLibrary` root folder (keeping compiled classes cleanly in `build/`):

```powershell
javac -d build linkedlist\*.java queue\*.java stack\*.java sorting\*.java tree\*.java graph\*.java
javac -cp build -d build demo\*.java
```

On macOS/Linux (or Git Bash):

```bash
javac -d build linkedlist/*.java queue/*.java stack/*.java sorting/*.java tree/*.java graph/*.java
javac -cp build -d build demo/*.java
```

Run the demos:

```bash
java -cp build MainLinkedList
java -cp build MainQueue
java -cp build MainStack
java -cp build MainSort
java -cp build MainTree
java -cp build MainGraph
```

To package the library as a reusable JAR file:

```bash
javac -d build linkedlist/*.java queue/*.java stack/*.java sorting/*.java tree/*.java graph/*.java
jar cf sulthanlibrary.jar -C build .
```

## Usage Example

```java
import SulthanLibrary.linkedlist.SulthanLinkedList;
import SulthanLibrary.queue.SulthanQueue;
import SulthanLibrary.stack.SulthanStack;
import SulthanLibrary.tree.SulthanBinaryTree;
import SulthanLibrary.graph.SulthanGraph;
import SulthanLibrary.sorting.MergeSort;

SulthanQueue<Integer> queue = new SulthanQueue<>();
queue.add(10);
queue.add(20);
System.out.println(queue.remove()); // 10

SulthanStack<String> stack = new SulthanStack<>();
stack.push("A");
stack.push("B");
System.out.println(stack.peek());   // B

SulthanLinkedList<Double> list = new SulthanLinkedList<>();
list.add(1.5);
list.add(2.5);
System.out.println(list.getAt(1));  // 2.5

SulthanBinaryTree<Integer> tree = new SulthanBinaryTree<>();
tree.insert(1);
tree.insert(2);
tree.insert(3);
System.out.println(tree.inorder()); // [2, 1, 3]

SulthanGraph<String> graph = new SulthanGraph<>();
graph.addEdge("A", "B", 2);
graph.addEdge("B", "C", 1);
System.out.println(graph.shortestPath("A", "C")); // A -> B -> C (cost 3)

int[] data = {5, 2, 9, 1};
MergeSort.sort(data);
System.out.println(java.util.Arrays.toString(data)); // [1, 2, 5, 9]
```

## Design Rules and Limitations

- **Encapsulation**: Node and edge classes are `private static final` inside their owning classes.
- **No console output inside the library**: Invalid operations throw exceptions (`EmptyQueueException`, `EmptyStackException`, `IndexOutOfBoundsException`) or return clear sentinel values (`false`, `-1`, `"no path"`, `[]`).
- **Generic structures**: All data structures accept any reference type `T` and handle `null` elements safely in equality checks.
- **Binary tree**: `SulthanBinaryTree` uses level-order insertion; it is not a Binary Search Tree.
- **Graph**: `SulthanGraph` models a weighted undirected simple graph with `int` weights and rejects self-loops and duplicate edges. Dijkstra assumes non-negative edge weights. Vertex and edge removal are not implemented.
- **Sorting**: All six sorting classes support primitive numeric arrays (`int[]`, `long[]`, `float[]`, `double[]`) and safely ignore `null`, empty, or single-element arrays. Generic object sorting is not included.
