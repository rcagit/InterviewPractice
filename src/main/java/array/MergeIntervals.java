package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {
    static void main() {
        int[][] intervals = {{9,18},{1,3}, {2,6}, {8,10}};

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));



        System.out.println(Arrays.deepToString(intervals));

        List<int[]> merged = new ArrayList<>();

        int[] currentInterval = intervals[0];
        merged.add(currentInterval);
        for(int i = 1 ; i < intervals.length ; i++) {
            int currentIntervalEnd = currentInterval[1];
            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];
            if(currentIntervalEnd >= nextStart) {
                currentInterval[1] = nextEnd;
            }
            else {
                currentInterval = intervals[i];
                merged.add(intervals[i]);
            }
        }
        System.out.println(merged.stream().map(Arrays::toString).toList());
// Output: [,]

    }
}
