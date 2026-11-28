package array.math.intervals;

// Maximum number of overlapping Intervals
/*
You are given an array of intervals arr[][], where each interval is represented by two integers
[start, end] (inclusive). Return the maximum number of intervals that overlap at any point in time.

Input: arr[][] = [[1, 2], [2, 4], [3, 6]]
Output: 2
Explanation: The maximum overlapping intervals are 2(between (1, 2) and (2, 4) or between (2, 4) and (3, 6))

Input: arr[][] = [[1, 8], [2, 5], [5, 6], [3, 7]]
Output: 4
Explanation: The maximum overlapping intervals are 4 (between (1, 8), (2, 5), (5, 6) and (3, 7))
*/

import java.util.Arrays;

public class MaximumOverlappingIntervals {

    public static int overlapInt(int[][] arr) {

        Arrays.sort(arr, (x, y) -> x[0] - y[0]);

        int n = arr.length;

        int[] start = new int[n];
        int[] end = new int[n];

        for(int i=0; i<n; i++){
            start[i] = arr[i][0];
            end[i] = arr[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int i=0, j=0;
        int maxOverlap = 0;
        int overlap = 0;

        while(i<n && j<n){
            if(start[i] <= end[j]){
                overlap++;
                maxOverlap = Math.max(overlap, maxOverlap);
                i++;
            }
            else{
                overlap--;
                j++;
            }
        }
        return maxOverlap;
    }

    public static void main(String[] args) {

        int[][] arr = {{1,2}, {2,4}, {3,6}};
        int maxOverlap = overlapInt(arr);

        int[][] arr2 = {{1,8}, {2,5}, {5,6}, {3,7}};
        int maxOverlap2 = overlapInt(arr);

        System.out.println(maxOverlap);
        System.out.println(maxOverlap2);
    }
}
