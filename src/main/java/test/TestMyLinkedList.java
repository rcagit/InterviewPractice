package test;

public class TestMyLinkedList {
    public static void main(String[] args) {
        MyLinkedList<Integer> numbers = new MyLinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.print("Original list: ");
        numbers.display();  // Output: [10 -> 20 -> 30 -> 40]

        numbers.reverse();

        System.out.print("Reversed list: ");
        numbers.display();  // Output: [40 -> 30 -> 20 -> 10]

    }
}

