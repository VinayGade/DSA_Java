package dp.tabulation;

/*
LeetCode 63. Unique Paths II

You are given an m x n integer array grid.
There is a robot initially located at the top-left corner (i.e., grid[0][0]).
The robot tries to move to the bottom-right corner (i.e., grid[m - 1][n - 1]).
The robot can only move either down or right at any point in time.

An obstacle and space are marked as 1 or 0 respectively in grid.
A path that the robot takes cannot include any square that is an obstacle.

Return the number of possible unique paths that the robot can take to reach the bottom-right corner.

The testcases are generated so that the answer will be less than or equal to 2 * 10^9

Input: obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
Output: 2
Explanation: There is one obstacle in the middle of the 3x3 grid above.
There are two ways to reach the bottom-right corner:
1. Right -> Right -> Down -> Down
2. Down -> Down -> Right -> Right

Input: obstacleGrid = [[0,1],[0,0]]
Output: 1

* */

public class UniquePathsII {

    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int width = obstacleGrid[0].length;
        int[] dp = new int[width];
        dp[0] = 1;

        for(int[] row: obstacleGrid){
            for(int j=0; j<width; j++){
                if(row[j] == 1){
                    dp[j] = 0;
                }else if(j > 0){
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[width - 1];
    }

    public static void main(String[] args) {

        int[][] obstacleGrid =  {{0,0,0},{0,1,0},{0,0,0}};

        int count = uniquePathsWithObstacles(obstacleGrid);

        System.out.println(count);
    }
}
