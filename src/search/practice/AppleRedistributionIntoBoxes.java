package search.practice;

// LeetCode 3074: Apple Redistribution into Boxes

/*
You are given an array apple of size n and an array capacity of size m.

There are n packs where the ith pack contains apple[i] apples.
There are m boxes as well, and the ith box has a capacity of capacity[i] apples.

Return the minimum number of boxes you need to select to redistribute
these n packs of apples into boxes.

Note that, apples from the same pack can be distributed into different boxes.

Example 1:

Input: apple = [1,3,2], capacity = [4,3,1,5,2]
Output: 2
Explanation: We will use boxes with capacities 4 and 5.
It is possible to distribute the apples as the total capacity is greater than or equal to the total number of apples.

Example 2:

Input: apple = [5,5,5], capacity = [2,4,2,7]
Output: 4
Explanation: We will need to use all the boxes.

* */

import java.util.Arrays;

public class AppleRedistributionIntoBoxes {

    public static int minimumBoxes(int[] apple, int[] capacity) {

        int n = apple.length;
        int m = capacity.length;

        Arrays.sort(capacity);

        int apples = 0;
        int boxes = 0;

        for (int j : apple) {
            apples += j;
        }

        int sum = apples;
        for(int i=m-1; i>=0; i--){
            if(sum <= 0){
                break;
            }
            sum -= capacity[i];
            boxes++;
        }

        return boxes;
    }

    public static void main(String[] args) {

        int[] capacity = {4,3,1,5,2};
        int[] apple = {1,3,2};

        // apple = [5,5,5], capacity = [2,4,2,7]  // output: 4

        int count = minimumBoxes(apple, capacity);

        System.out.print(count);
    }
}
