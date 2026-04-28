import java.util.ArrayList;
import java.util.List;

/**
 * Generic Binary Search Tree.
 * Reference: Data Structures & Problem Solving Using Java, Mark Allen Weiss, 4th ed.
 *
 * @param <E> element type, must be Comparable
 */
public class BinaryTree<E extends Comparable<E>> {

    private Node<E> root;

    private static class Node<E> {
        E data;
        Node<E> left;
        Node<E> right;

        Node(E data) {
            this.data = data;
        }
    }

    public BinaryTree() {
        root = null;
    }

    // -------------------------------------------------------------------------
    // Insert
    // -------------------------------------------------------------------------

    public void insert(E element) {
        root = insertRec(root, element);
    }

    private Node<E> insertRec(Node<E> node, E element) {
        if (node == null) return new Node<>(element);
        int cmp = element.compareTo(node.data);
        if (cmp < 0)
            node.left = insertRec(node.left, element);
        else if (cmp > 0)
            node.right = insertRec(node.right, element);
        // duplicate keys are ignored
        return node;
    }

    // -------------------------------------------------------------------------
    // Search — returns the element stored in the tree, or null if not found
    // -------------------------------------------------------------------------

    public E search(E element) {
        return searchRec(root, element);
    }

    private E searchRec(Node<E> node, E element) {
        if (node == null) return null;
        int cmp = element.compareTo(node.data);
        if (cmp == 0) return node.data;
        if (cmp < 0) return searchRec(node.left, element);
        return searchRec(node.right, element);
    }

    // -------------------------------------------------------------------------
    // In-order traversal — returns elements sorted ascending
    // -------------------------------------------------------------------------

    public List<E> inOrder() {
        List<E> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(Node<E> node, List<E> result) {
        if (node == null) return;
        inOrderRec(node.left, result);
        result.add(node.data);
        inOrderRec(node.right, result);
    }

    public boolean isEmpty() {
        return root == null;
    }
}
