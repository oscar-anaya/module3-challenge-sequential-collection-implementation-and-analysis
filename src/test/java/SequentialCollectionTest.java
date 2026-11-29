/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Programming Challenge Module 3 - Sequential Collection Implementation and Analysis
 *
 * @author Oscar Anaya
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SequentialCollectionTest {

    /**
     * Default-capacity Constructor
     */
    private SequentialCollection<String> createCollection() {

        return new ArraySequentialCollection<>(0);
    }

    /**
     * Explicit-capacity Constructor
     * @param initialCapacity int value
     * @return ArraySequentialCollection of initalCapacity initial capacity
     */
    private SequentialCollection<String> createCollection(int initialCapacity) {

        return new ArraySequentialCollection<>(initialCapacity);
    }

    /**
     * New collection is empty.
     */
    @Test
    void newListIsEmpty() {
        SequentialCollection<String> collection = createCollection();

        assertEquals(0, collection.size());
        assertTrue(collection.isEmpty());
    }

    /**
     * Append one element.
     * Append several elements and preserve order.
     */
    @Test
    void appendPreservesOrder() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        assertEquals(3, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
    }

    /**
     * Insert at the beginning.
     */
    @Test
    void insertAtBeginningPreservesOrder() {
        SequentialCollection<String> collection = createCollection();

        collection.add("B");
        collection.add("C");
        collection.add(0, "A");

        assertEquals(3, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
    }

    /**
     * Insert in the middle.
     */
    @Test
    void insertionInMiddlePreservesOrder() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("C");
        collection.add("D");

        collection.add(1, "B");

        assertEquals(4, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
        assertEquals("D", collection.get(3));
    }

    /**
     * Insert at the current size.
     */
    @Test
    void insertAtCurrentSizeAppends() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add(1, "B");

        assertEquals(2, collection.size());
        assertEquals("B", collection.get(1));
    }

    /**
     * Replace an element and return the previous value.
     */
    @Test
    void setReturnsPreviousElement() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");

        String previous = collection.set(1, "X");

        assertEquals("B", previous);
        assertEquals("X", collection.get(1));
        assertEquals(2, collection.size());
    }

    /**
     * Remove the first element.
     */
    @Test
    void removeFirstReturnsElementAndUpdatesList() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        String removed = collection.remove(0);

        assertEquals("A", removed);
        assertEquals(2, collection.size());
        assertEquals("B", collection.get(0));
        assertEquals("C", collection.get(1));
    }

    /**
     * Remove a middle element.
     */
    @Test
    void removeMiddleReturnsValueAndClosesGap() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        String removed = collection.remove(1);

        assertEquals("B", removed);
        assertEquals(2, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("C", collection.get(1));
    }

    /**
     * Remove the final element.
     */
    @Test
    void removeFinalReturnsElementAndUpdatesList() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        String removed = collection.remove(collection.size() - 1);

        assertEquals("C", removed);
        assertEquals(2, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
    }

    /**
     * Search returns the first matching index.
     * Search returns -1 for a missing element.
     */
    @Test
    void indexOfReturnsFirstMatch() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");
        collection.add("A");

        assertEquals(0, collection.indexOf("A"));
        assertEquals(1, collection.indexOf("B"));
        assertEquals(-1, collection.indexOf("X"));
    }

    /**
     * Null search and retrieval work correctly.
     */
    @Test
    void nullElementsAreSupported() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add(null);
        collection.add("B");

        assertTrue(collection.contains(null));
        assertEquals(1, collection.indexOf(null));
        assertNull(collection.get(1));
    }

    /**
     * Clear creates a reusable empty collection.
     */
    @Test
    void clearCreatesReusableEmptyList() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");
        collection.add("B");

        collection.clear();

        assertEquals(0, collection.size());
        assertTrue(collection.isEmpty());

        collection.add("C");

        assertEquals(1, collection.size());
        assertEquals("C", collection.get(0));
    }

    /**
     * Invalid indices throw the required exception.
     */
    @Test
    void invalidIndicesThrowException() {
        SequentialCollection<String> collection = createCollection();

        collection.add("A");

        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(-1));

        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(1));

        assertThrows(IndexOutOfBoundsException.class, () -> collection.add(2, "B"));

        assertThrows(IndexOutOfBoundsException.class, () -> collection.remove(1));
    }

    /**
     * Growth from zero capacity
     * Array-specific test
     */
    @Test
    void growthFromZeroCapacityExpandsAndPreservesOrder() {

        ArraySequentialCollection<String> collection = new ArraySequentialCollection<>(0);

        assertEquals(0, collection.capacity());

        collection.add("A");
        assertEquals(1, collection.capacity());

        collection.add("B");
        assertEquals(2, collection.capacity());

        collection.add("C");
        assertEquals(4, collection.capacity());

        assertEquals(3, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
    }

    /**
     * Append that triggers resizing
     * Order preservation after resizing
     * Multiple resizing events
     * Capacity remains at least as large as size
     * Array-specific test
     */
    @Test
    void appendTriggersResizing() {

        ArraySequentialCollection<String> collection = new ArraySequentialCollection<>(0);

        assertEquals(0, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("A");
        assertEquals(1, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("B");
        assertEquals(2, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("C");
        assertEquals(4, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("D");
        assertEquals(4, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
        assertEquals("D", collection.get(3));
    }
}