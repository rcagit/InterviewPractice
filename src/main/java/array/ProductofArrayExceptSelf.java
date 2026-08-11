package array;

import java.util.Arrays;

public class ProductofArrayExceptSelf {
    public static void main(String[] args) {
        int[] input = {10, 3, 5, 6, 2};
        int[] expectedOutput = {180, 600, 360, 300, 900};

        int[] productArray = getProductExceptSelf(input);

        // Verification
        System.out.println("Arrays match expected: " + (Arrays.compare(productArray, expectedOutput) == 0));
        System.out.println("Result: " + Arrays.toString(productArray));
    }

    public static int[] getProductExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Step 1: Calculate prefix products
        // result[i] will store the product of all elements to the left of index i
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Step 2: Calculate suffix products on the fly and multiply with prefix products

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * suffix;
            suffix *= nums[i];
        }


        return result;
    }
}

