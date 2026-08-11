package test;

public class MyDoublyLinkedList<T> {

    // Internal Node class with bidirectional pointers
    private static class Node<T> {
        private T data;
        private Node<T> next;
        private Node<T> prev; // Added for Doubly Linked List

        public Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<T> head;
    private Node<T> tail; // Track tail for instant end-operations
    private int size;

    public MyDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // 1. Add element to the end of the list (Append) - O(1) Time
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail; // Link back to old tail
            tail = newNode;      // Move tail pointer forward
        }
        size++;
    }

    // 2. Add element at a specific index
    public void add(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == size) {
            add(data); // Append at tail
            return;
        }

        Node<T> newNode = new Node<>(data);
        if (index == 0) { // Insert at head
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else { // Insert in middle
            Node<T> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            // Splice the node in
            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
        }
        size++;
    }

    // 3. Get element by index
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<T> current;
        // Optimization: Optimize search by choosing the closer end
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current.data;
    }

    // 4. Remove element by index
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == 0) { // Remove head
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null; // List became empty
            }
        } else if (index == size - 1) { // Remove tail
            tail = tail.prev;
            tail.next = null;
        } else { // Remove middle node
            Node<T> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        size--;
    }

    // 5. Reverse the doubly linked list in-place - O(n) Time
    public void reverse() {
        Node<T> current = head;
        Node<T> temp = null;

        // Swap next and prev pointers for every single node
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // Move forward (using updated prev pointer)
        }

        // Swap head and tail pointers
        temp = head;
        head = tail;
        tail = temp;
    }

    public int size() {
        return size;
    }

    // 6. Display forward from head
    public void displayForward() {
        Node<T> current = head;
        System.out.print("Forward: [");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println("]");
    }

    // 7. Display backward from tail
    public void displayBackward() {
        Node<T> current = tail;
        System.out.print("Backward: [");
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) System.out.print(" <-> ");
            current = current.prev;
        }
        System.out.println("]");
    }
}
