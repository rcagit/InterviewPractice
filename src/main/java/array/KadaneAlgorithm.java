package array;

public class KadaneAlgorithm {
    static void main() {
        /**
         * Input: arr[] = [2, 3, -8, 7, -1, 2, 3]
         * Output: 11
         * Explanation: The subarray [7, -1, 2, 3] has the largest sum 11.
         *
         * Input: arr[] = [-2, -4]
         * Output: -2
         * Explanation: The subarray [-2] has the largest sum -2.
         *
         * Input: arr[] = [5, 4, 1, 7, 8]
         * Output: 25
         * Explanation: The subarray [5, 4, 1, 7, 8] has the largest sum 25.
         */

        int[] input = {2, 3, -8, 7, -1, 2, 3};
        // Stores the result (maximum sum found so far)
        int res = input[0];

        // Maximum sum of subarray ending at current position
        int maxEnding = input[0];

        for (int i = 1; i < input.length; i++) {

            // Either extend the previous subarray or start
            // new from current element
            maxEnding = Math.max(maxEnding + input[i], input[i]);

            // Update result if the new subarray sum is larger
            res = Math.max(res, maxEnding);
        }

        System.out.println(res);
    }
}
