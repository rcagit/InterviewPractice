package array;

public class FindSecondLargestNumberInAnArray {
    public static void main() {
        int[] input = {1,2,3,4,5};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0; i < input.length ; i++) {
            if(input[i] > largest) {
                secondLargest = largest;
                largest = input[i];
            } 
            if(input[i] > secondLargest && input[i] != largest) {
                secondLargest = input[i];
            }
        }

        System.out.println("largest "+largest);
        System.out.println("secondLargest "+secondLargest);
    }
}
