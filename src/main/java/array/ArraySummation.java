package array;

public class ArraySummation {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        // Start the recursion from the beginning (index 0)
        int totalSum = sumArray(numbers, 0);

        System.out.println("Total Sum: " + totalSum); // Output: 15
    }

    /**
     * Recursive method to calculate the sum of an array.
     * @param arr The input array of integers.
     * @param index The current index being processed.
     * @return The accumulated sum of the array elements.
     */
    public static int sumArray(int[] arr, int index) {
        // 1. Base Case: If the index matches the array length, stop.
        if (index >= arr.length) {
            return 0;
        }

        // 2. Recursive Case: Add current element to the sum of the rest of the array.
        return arr[index] + sumArray(arr, index + 1);
    }

}
