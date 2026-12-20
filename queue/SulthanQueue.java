package SulthanLibrary.queue;

/**
 * A generic FIFO (first-in, first-out) queue backed by singly linked nodes.
 * All core operations run in O(1) time.
 *
 * @param <T> the type of elements stored in this queue
 */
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

    /** Creates an empty queue. */
    public SulthanQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /** Inserts an element at the rear of the queue. */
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

    /**
     * Removes and returns the front element of the queue.
     *
     * @throws EmptyQueueException if the queue is empty
     */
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

    /**
     * Returns the front element without removing it.
     *
     * @throws EmptyQueueException if the queue is empty
     */
    public T getFront() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot inspect front of an empty queue");
        }
        return front.value;
    }

    /** Returns {@code true} if the queue contains no elements. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Returns the number of elements in the queue. */
    public int size() {
        return size;
    }

    /** Removes all elements from the queue. */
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
