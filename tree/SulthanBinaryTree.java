package SulthanLibrary.tree;

import SulthanLibrary.queue.SulthanQueue;

/**
 * A generic binary tree using level-order insertion.
 * Uses {@link SulthanQueue} internally so the library has zero {@code java.util} dependencies.
 *
 * @param <T> the type of elements stored in this tree
 */
public class SulthanBinaryTree<T> {

    private static final class Node<T> {
        private final T value;
        private Node<T> left;
        private Node<T> right;

        private Node(T value) {
            this.value = value;
        }
    }

    private Node<T> root;
    private int size;

    /** Creates an empty binary tree. */
    public SulthanBinaryTree() {
        this.root = null;
        this.size = 0;
    }

    /** Inserts an element into the first available level-order slot. */
    public void insert(T value) {
        Node<T> node = new Node<>(value);
        if (root == null) {
            root = node;
            size++;
            return;
        }
        SulthanQueue<Node<T>> queue = new SulthanQueue<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.remove();
            if (current.left == null) {
                current.left = node;
                size++;
                return;
            }
            queue.add(current.left);
            if (current.right == null) {
                current.right = node;
                size++;
                return;
            }
            queue.add(current.right);
        }
    }

    /** Returns {@code true} if the specified value exists anywhere in the tree. */
    public boolean contains(T target) {
        if (root == null) {
            return false;
        }
        SulthanQueue<Node<T>> queue = new SulthanQueue<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.remove();
            if (valuesEqual(current.value, target)) {
                return true;
            }
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        return false;
    }

    /** Returns a preorder traversal (root, left, right) formatted as {@code [a, b, c]}. */
    public String preorder() {
        StringBuilder sb = new StringBuilder("[");
        collectPreorder(root, sb);
        return sb.append(']').toString();
    }

    /** Returns an inorder traversal (left, root, right) formatted as {@code [a, b, c]}. */
    public String inorder() {
        StringBuilder sb = new StringBuilder("[");
        collectInorder(root, sb);
        return sb.append(']').toString();
    }

    /** Returns a postorder traversal (left, right, root) formatted as {@code [a, b, c]}. */
    public String postorder() {
        StringBuilder sb = new StringBuilder("[");
        collectPostorder(root, sb);
        return sb.append(']').toString();
    }

    /** Returns a breadth-first (level-order) traversal formatted as {@code [a, b, c]}. */
    public String levelOrder() {
        StringBuilder sb = new StringBuilder("[");
        if (root != null) {
            SulthanQueue<Node<T>> queue = new SulthanQueue<>();
            queue.add(root);
            while (!queue.isEmpty()) {
                Node<T> current = queue.remove();
                appendValue(sb, current.value);
                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }
        }
        return sb.append(']').toString();
    }

    /** Returns the height of the tree (0 for empty, 1 for a single root node). */
    public int height() {
        return computeHeight(root);
    }

    /** Returns the number of leaf nodes (nodes with no children). */
    public int countLeaves() {
        return countLeafNodes(root);
    }

    /** Returns the total number of nodes in the tree. */
    public int size() {
        return size;
    }

    /** Returns {@code true} if the tree contains no nodes. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Removes all nodes from the tree. */
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public String toString() {
        return inorder();
    }

    private void collectPreorder(Node<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        appendValue(sb, node.value);
        collectPreorder(node.left, sb);
        collectPreorder(node.right, sb);
    }

    private void collectInorder(Node<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        collectInorder(node.left, sb);
        appendValue(sb, node.value);
        collectInorder(node.right, sb);
    }

    private void collectPostorder(Node<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        collectPostorder(node.left, sb);
        collectPostorder(node.right, sb);
        appendValue(sb, node.value);
    }

    private int computeHeight(Node<T> node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(computeHeight(node.left), computeHeight(node.right));
    }

    private int countLeafNodes(Node<T> node) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return 1;
        }
        return countLeafNodes(node.left) + countLeafNodes(node.right);
    }

    private void appendValue(StringBuilder sb, T value) {
        if (sb.length() > 1) {
            sb.append(", ");
        }
        sb.append(value);
    }

    private boolean valuesEqual(T first, T second) {
        return first == null ? second == null : first.equals(second);
    }
}
