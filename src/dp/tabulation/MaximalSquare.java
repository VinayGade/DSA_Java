package dp.tabulation;

// LeetCode 221. Maximal Square

/*
Given an m x n binary matrix filled with 0's and 1's
find the largest square containing only 1's and return its area.

Input: matrix =
[["1","0","1","0","0"],
["1","0","1","1","1"],
["1","1","1","1","1"],
["1","0","0","1","0"]]

Output: 4
* */
public class MaximalSquare {

    public static int maximalSquare(char[][] matrix) {

        if(matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;

        int max = 0;
        int n = matrix.length;
        int m = matrix[0].length;

        // dp(i, j) = min( dp(i-1, j-1), dp(i-1, j), dp(i, j-1)) + 1

        int[][] dp = new int[n+1][m+1];

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                if(matrix[i-1][j-1] == '1'){
                    dp[i][j] = Math.min(dp[i-1][j-1],
                            Math.min(dp[i-1][j], dp[i][j-1])) + 1;
                    max = Math.max(max, dp[i][j]);
                }
            }
        }
        return max * max;
    }

    public static void main(String[] args) {

        char[][] matrix = new char[][]{
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}};

        int maxArea = maximalSquare(matrix);

        System.out.println(maxArea);
    }
}
