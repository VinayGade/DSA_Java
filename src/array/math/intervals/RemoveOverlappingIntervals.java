package array.math.intervals;

import java.util.ArrayList;
import java.util.List;

// Remove Overlapping Intervals

/*
Chef has a list of intervals where each interval is represented by a start and an end point.
Chef wants to remove the minimum number of intervals so that no two remaining intervals overlap.
Help Chef find the minimum count of intervals that must be removed to achieve this.

An interval is represented as [start, end], where start < end.

Two intervals are considered non-overlapping if they share any common point.
Intervals that touch at endpoints (e.g. [1,2] and [2,3]) are considered non-overlapping.

input:
3
3
[0 1]
[3 4]
[1 2]
3
[1 2]
[1 3]
[1 4]
3
[1 2]
[1 4]
[2 4]

output:
0
2
1

Explanation:

First test case: no need to remove any intervals as all are non overlapping. [0 1] [1 2] [3 4]

Second test case: we can choose any one of the intervals only as all of them are overlapping thus we have to remove any 2 intervals.

Third test case: we have to remove [1 4] as it is overlapping the whole interval but by removing it we can have non-overlapping interval: [1 2][2 4].

* */

public class RemoveOverlappingIntervals {

    public static int findMinimumRemovals(List<int[]> intervals) {

        intervals.sort((a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int end = intervals.get(0)[1];

        for(int i=1; i<intervals.size(); i++){
            if(intervals.get(i)[0] < end){
                count++;
            }else{
                end = intervals.get(i)[1];
            }
        }
        return count;
    }

    public static void main(String[] args) {

        List<int[]> intervals = new ArrayList<>();

        intervals.add(new int[] {1, 2});
        intervals.add(new int[] {1, 3});
        intervals.add(new int[] {1, 4});

        int count = findMinimumRemovals(intervals);

        System.out.print("intervals count = "+count);
    }

}
