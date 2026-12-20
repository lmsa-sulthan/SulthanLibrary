# `SulthanLibrary.linkedlist`

Generic singly linked list maintaining `head`, `tail`, and `size` fields.

## Public API

| Method | Description | Time |
|--------|-------------|------|
| `SulthanLinkedList()` | Creates an empty list | O(1) |
| `void add(T value)` | Appends `value` to the tail | O(1) |
| `void addFirst(T value)` | Prepends `value` to the head | O(1) |
| `void insertAt(int index, T value)` | Inserts `value` at `[0, size]` | O(n) (O(1) at ends) |
| `T getAt(int index)` | Returns element at `[0, size - 1]` | O(n) |
| `T getFirst()` | Returns the head element | O(1) |
| `T getLast()` | Returns the tail element | O(1) |
| `boolean delete(T target)` | Removes the first matching element | O(n) |
| `boolean contains(T target)` | Returns `true` if `target` is present | O(n) |
| `int indexOf(T target)` | Returns first index or `-1` | O(n) |
| `boolean isEmpty()` | Returns `true` when `size == 0` | O(1) |
| `int size()` | Returns element count | O(1) |
| `void clear()` | Drops all references and resets `size` | O(1) |
| `String toString()` | Formats as `[a, b, c]` | O(n) |

## Exceptions

- `IndexOutOfBoundsException` is thrown by `insertAt`, `getAt`, `getFirst`, and `getLast` when called with an invalid index or on an empty list.
