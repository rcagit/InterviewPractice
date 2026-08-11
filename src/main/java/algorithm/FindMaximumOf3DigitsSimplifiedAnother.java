package algorithm;

import java.util.ArrayList;
import java.util.Collections;

public class FindMaximumOf3DigitsSimplifiedAnother {
    public static int getNextHighestThreeDigit(int num) {
        String s = String.valueOf(num);
        char[] d = s.toCharArray();
        ArrayList<Integer> numbers = new ArrayList<>();

        // Generate all 6 possible permutations for 3 digits
        numbers.add(Integer.parseInt("" + d[0] + d[1] + d[2]));
        numbers.add(Integer.parseInt("" + d[0] + d[2] + d[1]));
        numbers.add(Integer.parseInt("" + d[1] + d[0] + d[2]));
        numbers.add(Integer.parseInt("" + d[1] + d[2] + d[0]));
        numbers.add(Integer.parseInt("" + d[2] + d[0] + d[1]));
        numbers.add(Integer.parseInt("" + d[2] + d[1] + d[0]));

        // Sort them from smallest to largest
        Collections.sort(numbers);

        // Find our number and return the next highest unique number
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) > num) {
                return numbers.get(i);
            }

        }
        return -1; // No higher number exists (e.g., 321)
    }

        public static void main (String[]args){
            System.out.println(getNextHighestThreeDigit(123)); // Outputs: 132
        }
    }

