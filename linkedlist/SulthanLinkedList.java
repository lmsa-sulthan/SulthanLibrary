package SulthanLibrary.linkedlist;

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

    public SulthanLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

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

    public void addFirst(T value) {
        Node<T> node = new Node<>(value, head);
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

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

    public T getAt(int index) {
        checkElementIndex(index);
        return nodeAt(index).value;
    }

    public T getFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return head.value;
    }

    public T getLast() {
        if (tail == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return tail.value;
    }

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

    public boolean contains(T target) {
        return indexOf(target) >= 0;
    }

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

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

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
