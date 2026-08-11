package test;

public class TestMyDoublyLinkedList {
    public static void main(String[] args) {
        MyDoublyLinkedList<String> list = new MyDoublyLinkedList<>();

        list.add("Alpha");
        list.add("Beta");
        list.add("Delta");

        list.add(2, "Gamma"); // Insert in middle

        list.displayForward();  // Output: Forward: [Alpha <-> Beta <-> Gamma <-> Delta]
        list.displayBackward(); // Output: Backward: [Delta <-> Gamma <-> Beta <-> Alpha]

        list.remove(1); // Remove "Beta"
        System.out.println("\n--- After Removing Index 1 ---");
        list.displayForward();  // Output: Forward: [Alpha <-> Gamma <-> Delta]

        list.reverse(); // Reverse in place
        System.out.println("\n--- After Reversal ---");
        list.displayForward();  // Output: Forward: [Delta <-> Gamma <-> Alpha]
        list.displayBackward(); // Output: Backward: [Alpha <-> Gamma <-> Delta]
    }
}

