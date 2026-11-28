package array.math.intervals;

// LeetCode 1288. Remove Covered Intervals

/*
Given an array intervals where intervals[i] = [li, ri] represent the interval [li, ri),
remove all intervals that are covered by another interval in the list.

The interval [a, b) is covered by the interval [c, d) if and only if c <= a and b <= d.

Return the number of remaining intervals.

Example 1:
Input: intervals = [[1,4],[3,6],[2,8]]
Output: 2
Explanation: Interval [3,6] is covered by [2,8], therefore it is removed.

Example 2:
Input: intervals = [[1,4],[2,3]]
Output: 1

* */

import java.util.Arrays;

public class RemoveCoveredIntervals {

    public static int removeCoveredIntervals(int[][] intervals) {

        if(intervals.length == 1)
            return 1;

        Arrays.sort(intervals, (a, b) -> {
            return a[0] == b[0] ? b[1] - a[1] : a[0] - b[0];
        });

        int max = intervals[0][1];
        int count = 1;

        for(int[] interval: intervals){

            /*
            Rule :  (a, b) covered by (c, d)
                           if (c <= a AND b <= d)

            (3, 6) covered by (2, 8) since (2 <= 3 AND 6 <= 8)
            */

            if(interval[1] > max){
                count++;
                max = interval[1];
            }
        }
        return count;
    }

    public static void main(String[] args) {

        int[][] intervals = {{1,4},{3,6},{2,8}};

        int count = removeCoveredIntervals(intervals);

        System.out.print(count);
    }
}
