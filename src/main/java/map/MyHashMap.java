package map;

import java.util.Objects;

public class MyHashMap<K, V> {

    // Internal node structure to represent key-value pairs
    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private static final int DEFAULT_CAPACITY = 4; // Intentionally small to force resizing during testing
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    private Node<K, V>[] table;
    private int size;
    private final float loadFactor;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        this.loadFactor = DEFAULT_LOAD_FACTOR;
        this.size = 0;
    }

    // Helper to calculate the array index based on the key's hash
    private int getBucketIndex(K key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % table.length;
    }

    // Insert or update a key-value pair
    public void put(K key, V value) {
        int index = getBucketIndex(key);
        Node<K, V> head = table[index];

        // 1. Check if the key already exists
        while (head != null) {
            if (Objects.equals(head.key, key)) {
                head.value = value; // Update value
                return;
            }
            head = head.next;
        }

        // 2. Insert new node at the head of the linked list
        Node<K, V> newNode = new Node<>(key, value, table[index]);
        table[index] = newNode;
        size++;

        // 3. Dynamic resizing check
        if ((float) size / table.length >= loadFactor) {
            resize();
        }
    }

    // Retrieve a value by its key
    public V get(K key) {
        int index = getBucketIndex(key);
        Node<K, V> head = table[index];

        while (head != null) {
            if (Objects.equals(head.key, key)) {
                return head.value;
            }
            head = head.next;
        }
        return null; // Key not found
    }

    // Remove a key-value pair
    public void remove(K key) {
        int index = getBucketIndex(key);
        Node<K, V> curr = table[index];
        Node<K, V> prev = null;

        while (curr != null) {
            if (Objects.equals(curr.key, key)) {
                if (prev == null) {
                    table[index] = curr.next; // Remove head node
                } else {
                    prev.next = curr.next; // Link past current node
                }
                size--;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

    // Double the array size and rehash existing entries
    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldTable = table;
        table = (Node<K, V>[]) new Node[oldTable.length * 2];
        size = 0; // Reset size since put() re-increments it

        for (Node<K, V> head : oldTable) {
            while (head != null) {
                put(head.key, head.value); // Rehash entries
                head = head.next;
            }
        }
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    // Helper method to look at internal bucket length during testing
    public int getBucketLength() {
        return this.table.length;
    }

    // ==========================================
    // TESTING SUITE
    // ==========================================
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        System.out.println("--- Starting Custom HashMap Tests ---");

        // Test 1: Basic insertion and retrieval
        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Orange", 30);

        assertTest("Get Apple", map.get("Apple") == 10);
        assertTest("Get Banana", map.get("Banana") == 20);
        assertTest("Size checking", map.size() == 3);

        // Test 2: Overwriting values (updating keys)
        map.put("Apple", 99);
        assertTest("Update Apple Value", map.get("Apple") == 99);
        assertTest("Size unchanged after update", map.size() == 3);

        // Test 3: Null Key Support
        map.put(null, 500);
        assertTest("Get Null Key", map.get(null) == 500);
        assertTest("Size after null addition", map.size() == 4);

        // Test 4: Dynamic Resizing validation
        // Initial internal capacity was set to 4.
        // 4 elements out of 4 capacity = 1.0 load factor, which exceeds 0.75.
        // It must have triggered resize() to capacity 8.
        assertTest("Internal array auto-resizing", map.getBucketLength() == 8);

        // Test 5: Value Deletion
        map.remove("Banana");
        assertTest("Get deleted key (should be null)", map.get("Banana") == null);
        assertTest("Size decreased after removal", map.size() == 3);

        // Test 6: Removing a non-existent key (should handle gracefully)
        map.remove("Grape");
        assertTest("Size unchanged after invalid removal", map.size() == 3);

        // Test 7: Empty state verification
        assertTest("Map is not empty", !map.isEmpty());
        map.remove("Apple");
        map.remove("Orange");
        map.remove(null);
        assertTest("Map is empty now", map.isEmpty());
        assertTest("Size drops to 0", map.size() == 0);

        System.out.println("--- All Tests Completed Successfully! ---");
    }

    private static void assertTest(String testName, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + testName);
        } else {
            System.err.println("[FAIL] " + testName);
            throw new AssertionError("Test verification failed for: " + testName);
        }
    }
}

