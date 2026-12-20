# `SulthanLibrary.stack`

Generic LIFO (Last-In, First-Out) stack backed by singly linked nodes with `top` and `size` tracking.

## Classes

- `SulthanStack<T>`: stack implementation.
- `EmptyStackException`: unchecked exception thrown when popping from or peeking an empty stack.

## Public API (`SulthanStack<T>`)

| Method | Description | Time |
|--------|-------------|------|
| `SulthanStack()` | Creates an empty stack | O(1) |
| `void push(T item)` | Pushes `item` onto the top | O(1) |
| `T pop()` | Removes and returns the top element | O(1) |
| `T peek()` | Returns the top element without removing it | O(1) |
| `boolean isEmpty()` | Returns `true` when `size == 0` | O(1) |
| `int size()` | Returns element count | O(1) |
| `void clear()` | Drops all references and resets `size` | O(1) |
| `String toString()` | Formats as `bottom [a, b, c] top` | O(n) |

## Exceptions

- `EmptyStackException` is thrown by `pop()` and `peek()` when the stack is empty.
