package array;

public class MyHashMap <K, V> {
    // Inner class representing a single key-value entry
    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry<K, V>[] table;
    private int capacity = 16; // Default initial capacity

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = new Entry[capacity];
    }

    // Basic hash function to find the bucket index
    private int getHash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Insert or update a key-value pair
    public void put(K key, V value) {
        int index = getHash(key);
        Entry<K, V> newEntry = new Entry<>(key, value);

        if (table[index] == null) {
            table[index] = newEntry;
        } else {
            Entry<K, V> current = table[index];
            Entry<K, V> prev = null;
            while (current != null) {
                if (current.key.equals(key)) {
                    current.value = value; // Update value if key exists
                    return;
                }
                prev = current;
                current = current.next;
            }
            prev.next = newEntry; // Add to the end of the linked list
        }
    }

    // Retrieve a value by its key
    public V get(K key) {
        int index = getHash(key);
        Entry<K, V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    // Remove a key-value pair
    public void remove(K key) {
        int index = getHash(key);
        Entry<K, V> current = table[index];
        Entry<K, V> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return;
            }
            prev = current;
            current = current.next;
        }
    }
}
