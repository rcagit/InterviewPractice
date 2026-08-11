package algorithm;

import java.util.*;

public class FindAllPermutaionof3Digits {
    static void main() {
        int num = 123;
        int[] array = {num/100 , (num/10) % 10 , num %10};
        Set<Integer> permutations = new HashSet<>();
        for(int i=0 ; i <3 ; i++) {
            for(int j=0 ; j < 3 ; j ++){
                for(int k=0 ; k < 3 ; k++) {
                    if(i != j && j != k && i!=k) {
                        int perm = array[i] * 100 + array[j] * 10 + array[k];
                        permutations.add(perm);
                    }
                }
            }
        }

        System.out.println(permutations);

    }
}
