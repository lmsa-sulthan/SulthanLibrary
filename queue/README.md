# `SulthanLibrary.queue`

Generic FIFO (First-In, First-Out) queue backed by singly linked nodes with `front`, `rear`, and `size` tracking.

## Classes

- `SulthanQueue<T>`: queue implementation.
- `EmptyQueueException`: unchecked exception thrown when removing from or inspecting an empty queue.

## Public API (`SulthanQueue<T>`)

| Method | Description | Time |
|--------|-------------|------|
| `SulthanQueue()` | Creates an empty queue | O(1) |
| `void add(T item)` | Enqueues `item` at the rear | O(1) |
| `T remove()` | Dequeues and returns the front element | O(1) |
| `T getFront()` | Returns the front element without removing it | O(1) |
| `boolean isEmpty()` | Returns `true` when `size == 0` | O(1) |
| `int size()` | Returns element count | O(1) |
| `void clear()` | Drops all references and resets `size` | O(1) |
| `String toString()` | Formats from front to rear as `[a, b, c]` | O(n) |

## Exceptions

- `EmptyQueueException` is thrown by `remove()` and `getFront()` when the queue is empty.
