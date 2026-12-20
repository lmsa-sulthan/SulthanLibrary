# `demo`

Standalone driver programs (in the default package) that exercise every class in `SulthanLibrary` and serve as manual black-box verification tests.

## Compile and Run

From the `SulthanLibrary` root folder:

```bash
javac -d build linkedlist/*.java queue/*.java stack/*.java sorting/*.java tree/*.java graph/*.java
javac -cp build -d build demo/*.java
```

```bash
java -cp build MainLinkedList
java -cp build MainQueue
java -cp build MainStack
java -cp build MainSort
java -cp build MainTree
java -cp build MainGraph
```

## Expected Output

### `MainLinkedList`

```text
List content      : [A, B, C]
Size              : 3
First             : A
Last              : C
getAt(1)          : B
Empty             : false
After addFirst(Z) : [Z, A, B, C]
After insertAt(2) : [Z, A, X, B, C]
contains(B)       : true
indexOf(C)        : 4
delete(B)         : true -> [Z, A, X, C]
delete(Q)         : false
After head/tail rm: [A, X]
After clear       : size=0, empty=true
Reused list       : [new]
Expected exception: Index out of range: 5
Integer list      : [10, 20], contains(10)=true
```

### `MainQueue`

```text
Initially empty   : true
Queue content     : [First, Second, Third]
Size              : 3
Front element     : First
Removed           : First
After remove      : [Second, Third], size=2
After clear       : [], empty=true
Reused queue      : [Restart], front=Restart
Expected exception: Cannot remove from an empty queue
Integer queue     : [100, 200], remove=100
```

### `MainStack`

```text
Initially empty   : true
Stack content     : bottom [Alpha, Beta, Gamma] top
Size              : 3
Peek top          : Gamma
Popped            : Gamma
After pop         : bottom [Alpha, Beta] top, size=2
After clear       : bottom [] top, empty=true
Reused stack      : bottom [Reused] top, peek=Reused
Expected exception: Cannot pop from an empty stack
Integer stack     : bottom [7, 14] top, pop=14
```

### `MainSort`

```text
Random        : [5, 2, 9, 1, 5, 6]
  Bubble      : [1, 2, 5, 5, 6, 9]
  Selection   : [1, 2, 5, 5, 6, 9]
  Insertion   : [1, 2, 5, 5, 6, 9]
  Shell       : [1, 2, 5, 5, 6, 9]
  Merge       : [1, 2, 5, 5, 6, 9]
  Quick       : [1, 2, 5, 5, 6, 9]

Reversed      : [5, 4, 3, 2, 1]
  Bubble      : [1, 2, 3, 4, 5]
  Selection   : [1, 2, 3, 4, 5]
  Insertion   : [1, 2, 3, 4, 5]
  Shell       : [1, 2, 3, 4, 5]
  Merge       : [1, 2, 3, 4, 5]
  Quick       : [1, 2, 3, 4, 5]

Already sorted: [1, 2, 3, 4, 5]
  Bubble      : [1, 2, 3, 4, 5]
  Selection   : [1, 2, 3, 4, 5]
  Insertion   : [1, 2, 3, 4, 5]
  Shell       : [1, 2, 3, 4, 5]
  Merge       : [1, 2, 3, 4, 5]
  Quick       : [1, 2, 3, 4, 5]

With negatives: [-3, 0, -10, 7, -3]
  Bubble      : [-10, -3, -3, 0, 7]
  Selection   : [-10, -3, -3, 0, 7]
  Insertion   : [-10, -3, -3, 0, 7]
  Shell       : [-10, -3, -3, 0, 7]
  Merge       : [-10, -3, -3, 0, 7]
  Quick       : [-10, -3, -3, 0, 7]

== Other Primitive Types ==
Long input    : [5000000000, 12, 750]
InsertionSort : [12, 750, 5000000000]
Double input  : [3.5, 1.2, 9.9, 2.0]
MergeSort     : [1.2, 2.0, 3.5, 9.9]
Float input   : [2.5, 0.5, 4.0]
ShellSort     : [0.5, 2.5, 4.0]

== Edge Cases ==
Empty array   : []
Single element: [42]
Null array    : handled safely
```

### `MainTree`

```text
Level-order : [1, 2, 3, 4, 5, 6, 7]
Preorder    : [1, 2, 4, 5, 3, 6, 7]
Inorder     : [4, 2, 5, 1, 6, 3, 7]
Postorder   : [4, 5, 2, 6, 7, 3, 1]
Size        : 7
Height      : 3
Leaf count  : 4
contains(5) : true
contains(99): false
After clear : size=0, empty=true, height=0
Reused tree : [10, 20], leaves=1
String tree : [Left, Root, Right]
```

### `MainGraph`

```text
Graph           : {A=[B(2), C(5)], B=[A(2), C(1), D(4)], C=[A(5), B(1), D(2)], D=[B(4), C(2)]}
Vertices/Edges  : 4 / 5
Self-loop added : false
Duplicate added : false
Neighbors of B  : [A(2), C(1), D(4)]
BFS from A      : [A, B, C, D]
DFS from A      : [A, B, C, D]
Dijkstra from A : {A=0, B=2, C=3, D=5}
Path A -> D     : A -> B -> C -> D (cost 5)
Prim MST (A)    : [A-B(2), B-C(1), C-D(2)] total=5
Kruskal MST     : [B-C(1), C-D(2), A-B(2)] total=5
With island E-F : {A=0, B=2, C=3, D=5, E=INF, F=INF}
Path A -> F     : no path
Kruskal forest  : [B-C(1), C-D(2), A-B(2), E-F(3)] total=8
After clear     : empty=true, edges=0
Reused graph    : X -> Y (cost 7)
```
