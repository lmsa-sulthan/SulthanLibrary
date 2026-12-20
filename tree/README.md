# `SulthanLibrary.tree`

Generic binary tree using level-order insertion. Internally uses `SulthanLibrary.queue.SulthanQueue` for breadth-first operations so no `java.util` collections are needed.

> **Note:** This is a plain binary tree (complete-tree fill order), not a Binary Search Tree. Elements are not ordered by value.

## Public API

| Method | Description | Time |
|--------|-------------|------|
| `SulthanBinaryTree()` | Creates an empty tree | O(1) |
| `void insert(T value)` | Inserts into the first open level-order slot | O(n) |
| `boolean contains(T target)` | Breadth-first search for `target` | O(n) |
| `String preorder()` | Root, left, right traversal | O(n) |
| `String inorder()` | Left, root, right traversal | O(n) |
| `String postorder()` | Left, right, root traversal | O(n) |
| `String levelOrder()` | Breadth-first traversal | O(n) |
| `int height()` | Tree height (0 empty, 1 single node) | O(n) |
| `int countLeaves()` | Number of nodes with no children | O(n) |
| `int size()` | Total number of nodes | O(1) |
| `boolean isEmpty()` | Returns `true` when `size == 0` | O(1) |
| `void clear()` | Drops root reference and resets `size` | O(1) |
| `String toString()` | Delegates to `inorder()` | O(n) |
