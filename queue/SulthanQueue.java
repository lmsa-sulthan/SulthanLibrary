package SulthanLibrary.queue;

public class SulthanQueue<T> {

    private static final class Node<T> {
        private final T value;
        private Node<T> next;

        private Node(T value) {
            this.value = value;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public SulthanQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void add(T item) {
        Node<T> node = new Node<>(item);
        if (rear == null) {
            front = node;
            rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size++;
    }

    public T remove() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot remove from an empty queue");
        }
        T value = front.value;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return value;
    }

    public T getFront() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot inspect front of an empty queue");
        }
        return front.value;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> current = front; current != null; current = current.next) {
            if (current != front) {
                sb.append(", ");
            }
            sb.append(current.value);
        }
        return sb.append(']').toString();
    }
}
