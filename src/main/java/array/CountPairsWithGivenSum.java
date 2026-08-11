package array;

import java.util.HashSet;
import java.util.Set;

public class CountPairsWithGivenSum {
    static void main() {
        int[] input = {1,2,3,4,5};
        int targetSum = 7;
        //Two for loop
        for(int i =0  ; i < input.length ; i++) {
            for(int j = i ; j < input.length  ; j++) {
                if (i != j) {
                    //System.out.println("i " + i + " j " + j);
                    if(input[i]+input[j] == targetSum) {
                        System.out.println(" Result i " + input[i] + " j " + input[j]);
                        break;
                    }
                }
            }
        }

        //One for loop
        Set<Integer> set = new HashSet<>();
        int diff = 0;
        for (int i= 0 ;i < input.length ; i++) {
            diff = targetSum - input[i];
            if(set.contains(diff)) {
                System.out.println(input[i]+ " "+diff);
            }
            set.add(input[i]);
        }

    }
}
