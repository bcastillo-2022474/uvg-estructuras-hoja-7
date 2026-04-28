import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    private BinaryTree<Association<String, String>> bst;

    @BeforeEach
    void setUp() {
        bst = new BinaryTree<>();
        bst.insert(new Association<>("house", "casa"));
        bst.insert(new Association<>("dog", "perro"));
        bst.insert(new Association<>("homework", "tarea"));
        bst.insert(new Association<>("woman", "mujer"));
        bst.insert(new Association<>("town", "pueblo"));
        bst.insert(new Association<>("yes", "sí"));
    }

    // -------------------------------------------------------------------------
    // Insert tests
    // -------------------------------------------------------------------------

    @Test
    void insertIntoEmptyTree() {
        BinaryTree<Association<String, String>> empty = new BinaryTree<>();
        empty.insert(new Association<>("cat", "gato"));
        assertNotNull(empty.search(new Association<>("cat", null)));
    }

    @Test
    void insertMultipleAndInOrderIsSorted() {
        List<Association<String, String>> sorted = bst.inOrder();
        for (int i = 1; i < sorted.size(); i++) {
            assertTrue(sorted.get(i - 1).getKey().compareTo(sorted.get(i).getKey()) < 0,
                    "In-order should be ascending");
        }
    }

    @Test
    void insertedKeysAreAllPresent() {
        String[] keys = {"house", "dog", "homework", "woman", "town", "yes"};
        for (String key : keys) {
            assertNotNull(bst.search(new Association<>(key, null)),
                    "Key should be found: " + key);
        }
    }

    @Test
    void insertDuplicateKeyDoesNotCreateDuplicate() {
        bst.insert(new Association<>("dog", "can"));
        List<Association<String, String>> sorted = bst.inOrder();
        long count = sorted.stream().filter(a -> a.getKey().equals("dog")).count();
        assertEquals(1, count, "Duplicate key should not be inserted twice");
    }

    @Test
    void inOrderProducesCorrectOrder() {
        List<Association<String, String>> sorted = bst.inOrder();
        assertEquals("dog", sorted.get(0).getKey());
        assertEquals("homework", sorted.get(1).getKey());
        assertEquals("house", sorted.get(2).getKey());
        assertEquals("town", sorted.get(3).getKey());
        assertEquals("woman", sorted.get(4).getKey());
        assertEquals("yes", sorted.get(5).getKey());
    }

    // -------------------------------------------------------------------------
    // Search tests
    // -------------------------------------------------------------------------

    @Test
    void searchExistingKeyReturnsCorrectValue() {
        Association<String, String> result = bst.search(new Association<>("homework", null));
        assertNotNull(result);
        assertEquals("tarea", result.getValue());
    }

    @Test
    void searchMissingKeyReturnsNull() {
        assertNull(bst.search(new Association<>("cat", null)));
    }

    @Test
    void searchRootReturnsCorrectValue() {
        Association<String, String> result = bst.search(new Association<>("house", null));
        assertNotNull(result);
        assertEquals("casa", result.getValue());
    }

    @Test
    void searchLeafNodeReturnsCorrectValue() {
        Association<String, String> result = bst.search(new Association<>("yes", null));
        assertNotNull(result);
        assertEquals("sí", result.getValue());
    }

    @Test
    void searchEmptyTreeReturnsNull() {
        BinaryTree<Association<String, String>> empty = new BinaryTree<>();
        assertNull(empty.search(new Association<>("house", null)));
    }
}
