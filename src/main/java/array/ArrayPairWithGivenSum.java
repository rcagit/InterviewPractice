package array;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ArrayPairWithGivenSum {
    static void main() {
        int arr[] = {2, 7, 5, 4};
        int target = 9;

        for(int i = 0 ; i < arr.length ; i++) {
            for(int j = i ; j < arr.length ; j++) {
                if(i != j) {
                    if(arr[i]+arr[j] == target) {
                        System.out.println(arr[i] +" "+arr[j]);
                        break;
                    }
                }


            }
        }

        Set<Integer> set = new HashSet<>();
        int diff = 0;
        for (int i= 0 ;i < arr.length ; i++) {
            diff = target - arr[i];
            if(set.contains(diff)) {
                System.out.println(arr[i]+ " "+diff);
            }
            set.add(arr[i]);
        }
       twoSum(arr, target);
    }

    static void twoSum(int[] nums, int target) {
          Map<Integer,Integer> numberMap = new HashMap<>();
          int diff = 0;
          for(int i=0 ; i < nums.length ; i++) {
              diff = target - nums[i] ;
              if(numberMap.containsKey(diff)) {
                  System.out.println(i+ " "+numberMap.get(diff));

              }
              numberMap.put(nums[i],i);
          }
        //System.out.println(numberMap);
    }
}
