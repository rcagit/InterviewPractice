package algorithm;

import java.util.Arrays;

public class FindMaximumOf3DigitsSimplifiedAnotherOne {
    static void main() {
        System.out.println(getTheNextHighest(312));
    }

    static int getTheNextHighest(int num) {

        int d1 = num /100;
        int d2 = (num /10) % 10;
        int d3 = num % 10 ;
        int p1 = d1 * 100 + d3 *10 + d2;
        int p2 = d2 * 100 + d3 *10 + d1;
        int p3 = d2 * 100 + d1 *10 + d3;
        int p4 = d3 * 100 + d1 *10 + d2;
        int p5 = d3 * 100 + d2 *10 + d1;

        int[] p = {p1,p2,p3,p4,p5};

        Arrays.sort(p);
        for(int i : p) {
            if(i > num) return i;
        }
        //System.out.println(d1+ " "+d2+" "+d3);


        return num;
    }
}
