package SulthanLibrary.stack;

/**
 * A generic LIFO (last-in, first-out) stack backed by singly linked nodes.
 * All core operations run in O(1) time.
 *
 * @param <T> the type of elements stored in this stack
 */
public class SulthanStack<T> {

    private static final class Node<T> {
        private final T value;
        private final Node<T> next;

        private Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    /** Creates an empty stack. */
    public SulthanStack() {
        this.top = null;
        this.size = 0;
    }

    /** Pushes an element onto the top of the stack. */
    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }

    /**
     * Removes and returns the element at the top of the stack.
     *
     * @throws EmptyStackException if the stack is empty
     */
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Cannot pop from an empty stack");
        }
        T value = top.value;
        top = top.next;
        size--;
        return value;
    }

    /**
     * Returns the element at the top without removing it.
     *
     * @throws EmptyStackException if the stack is empty
     */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Cannot peek an empty stack");
        }
        return top.value;
    }

    /** Returns {@code true} if the stack contains no elements. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Returns the number of elements in the stack. */
    public int size() {
        return size;
    }

    /** Removes all elements from the stack. */
    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("bottom [");
        appendBottomToTop(sb, top);
        return sb.append("] top").toString();
    }

    private void appendBottomToTop(StringBuilder sb, Node<T> node) {
        if (node == null) {
            return;
        }
        appendBottomToTop(sb, node.next);
        sb.append(node.value);
        if (node != top) {
            sb.append(", ");
        }
    }
}
