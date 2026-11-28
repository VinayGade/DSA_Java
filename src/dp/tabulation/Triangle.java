package dp.tabulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
LeetCode 120. triangle:
Given a triangle array, return the minimum path sum from top to bottom.

For each step, you may move to an adjacent number of the row below.
More formally, if you are on index i on the current row,
you may move to either index i or index i + 1 on the next row.


Example 1:

Input: triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
Output: 11Explanation: The triangle looks like:

2
3 4
6 5 7
4 1 8 3

The minimum path sum from top to bottom is 2 + 3 + 5 + 1 = 11 (underlined above).

Example 2:

Input: triangle = [[-10]]Output: -10
Constraints:

1 <= triangle.length <= 200
triangle[0].length == 1
triangle[i].length == triangle[i - 1].length + 1
-10^4 <= triangle[i][j] <= 10^4

* */

public class Triangle {

    public static int minimumTotal(List<List<Integer>> triangle) {
        int rows = triangle.size();

        int[][] dp = new int[rows][rows];

        for(int j = 0; j<rows; j++){
            dp[rows-1][j] = triangle.get(rows-1).get(j);
        }

        // Bottom-Up DP
        for (int i = rows - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) { // Valid row range: 0 to i
                int below = dp[i + 1][j];
                int belowRight = dp[i + 1][j + 1];
                dp[i][j] = triangle.get(i).get(j) + Math.min(below, belowRight);
            }
        }

        return dp[0][0];
    }

    public static void main(String[] args) {

        List<List<Integer>> triangle = new ArrayList<>();
        triangle.add(Arrays.asList(2));
        triangle.add(Arrays.asList(3, 4));
        triangle.add(Arrays.asList(6, 5, 7));
        triangle.add(Arrays.asList(4, 1, 8, 3));

        int total = minimumTotal(triangle);
        System.out.print(total);
    }
}
