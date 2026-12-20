package SulthanLibrary.linkedlist;

/**
 * A generic singly linked list maintaining head and tail pointers
 * for O(1) insertions at both ends and O(1) size tracking.
 *
 * @param <T> the type of elements stored in this list
 */
public class SulthanLinkedList<T> {

    private static final class Node<T> {
        private final T value;
        private Node<T> next;

        private Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** Creates an empty linked list. */
    public SulthanLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /** Appends an element to the end of the list. */
    public void add(T value) {
        Node<T> node = new Node<>(value, null);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    /** Prepends an element to the beginning of the list. */
    public void addFirst(T value) {
        Node<T> node = new Node<>(value, head);
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    /**
     * Inserts an element at the specified zero-based position.
     *
     * @throws IndexOutOfBoundsException if index is outside [0, size]
     */
    public void insertAt(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            add(value);
            return;
        }
        Node<T> previous = nodeAt(index - 1);
        previous.next = new Node<>(value, previous.next);
        size++;
    }

    /**
     * Returns the element at the specified zero-based position.
     *
     * @throws IndexOutOfBoundsException if index is outside [0, size - 1]
     */
    public T getAt(int index) {
        checkElementIndex(index);
        return nodeAt(index).value;
    }

    /**
     * Returns the first element in the list.
     *
     * @throws IndexOutOfBoundsException if the list is empty
     */
    public T getFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return head.value;
    }

    /**
     * Returns the last element in the list.
     *
     * @throws IndexOutOfBoundsException if the list is empty
     */
    public T getLast() {
        if (tail == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return tail.value;
    }

    /**
     * Removes the first occurrence of the specified value if present.
     *
     * @return {@code true} if an element was removed, {@code false} otherwise
     */
    public boolean delete(T target) {
        Node<T> previous = null;
        Node<T> current = head;

        while (current != null) {
            if (valuesEqual(current.value, target)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                if (current == tail) {
                    tail = previous;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    /** Returns {@code true} if the list contains the specified value. */
    public boolean contains(T target) {
        return indexOf(target) >= 0;
    }

    /**
     * Returns the zero-based index of the first occurrence of the value,
     * or {@code -1} if not found.
     */
    public int indexOf(T target) {
        int index = 0;
        for (Node<T> current = head; current != null; current = current.next) {
            if (valuesEqual(current.value, target)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /** Returns {@code true} if the list contains no elements. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Returns the number of elements in the list. */
    public int size() {
        return size;
    }

    /** Removes all elements from the list. */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> current = head; current != null; current = current.next) {
            if (current != head) {
                sb.append(", ");
            }
            sb.append(current.value);
        }
        return sb.append(']').toString();
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
    }

    private Node<T> nodeAt(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    private boolean valuesEqual(T first, T second) {
        return first == null ? second == null : first.equals(second);
    }
}
