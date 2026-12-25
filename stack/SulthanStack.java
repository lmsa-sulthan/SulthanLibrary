package SulthanLibrary.stack;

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

    public SulthanStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Cannot pop from an empty stack");
        }
        T value = top.value;
        top = top.next;
        size--;
        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Cannot peek an empty stack");
        }
        return top.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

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
