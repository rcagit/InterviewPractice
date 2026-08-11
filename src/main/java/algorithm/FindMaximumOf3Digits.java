package algorithm;


public class FindMaximumOf3Digits {
    public static int getNextHighest(int num) {
        char[] digits = String.valueOf(num).toCharArray();
        int n = digits.length;

        // 1. Find the first digit smaller than the one to its right
        int i = n - 2;
        while (i >= 0 && digits[i] >= digits[i + 1]) {
            i--;
        }

        // If no such digit exists, it is already the highest
        if (i < 0) return -1;

        // 2. Find the smallest digit on the right greater than digits[i]
        int j = n - 1;
        while (digits[j] <= digits[i]) {
            j--;
        }

        // 3. Swap them
        swap(digits, i, j);

        // 4. Reverse the digits after index i
        reverse(digits, i + 1, n - 1);

        return Integer.parseInt(new String(digits));
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void reverse(char[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int input = 312;
        System.out.println(getNextHighest(input)); // Outputs: 132
    }
}

