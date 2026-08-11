package array;

public class FindSecondSmallest {
    static void main() {
        int[] input = {1,2,3,4,5};

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int i = 0; i < input.length ; i++) {
            if(input[i] < smallest) {
                secondSmallest = smallest;
                smallest = input[i];
            }
            if(input[i] < secondSmallest && input[i] != smallest) {
                secondSmallest = input[i];
            }
        }

        System.out.println("smallest "+smallest);
        System.out.println("secondSmallest "+secondSmallest);
    }
}
