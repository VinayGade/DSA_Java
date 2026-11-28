package array.math.matrix;

public class RowsMax1 {
    /*

    codechef: practice/binary-search/problems

    Row with Maximum 1s

    Given a boolean 2D array, consisting of only 1's and 0's, where each row is sorted.
    Return the 0-based index of the first row that has the most number of 1s.
    If no such row exists, return -1.

Input: arr[][] = [[0, 1, 1, 1],
               [0, 0, 1, 1],
               [1, 1, 1, 1],
               [0, 0, 0, 0]]
Output: 2
Explanation: Row 2 contains 4 1's (0-based indexing).

Input: arr[][] = [[0, 0],
               [1, 1]]
Output: 1
Explanation: Row 1 contains 2 1's (0-based indexing).

LeetCode 2643. Row With Maximum Ones

Given a m x n binary matrix mat, find the 0-indexed position of the row that contains
the maximum count of ones, and the number of ones in that row.

In case there are multiple rows that have the maximum count of ones,
the row with the smallest row number should be selected.

Return an array containing the index of the row, and the number of ones in it.

Input: mat = [[0,0,0],[0,1,1]]
Output: [1,2]
Explanation: The row indexed 1 has the maximum count of ones (2).
So we return its index, 1, and the count. So, the answer is [1,2].

    * */

    public static int findRowWithMaxOnes(int[][] mat, int n, int m)
    {
        //int n = mat.length; // rows
        //int m = mat[0].length; // cols

        int maxCount = 0;
        int maxIndex = 0;

        for (int i=0; i<n; i++){
            int count = 0;
            for (int j=0; j<m; j++){
                if(mat[i][j] == 1){
                    count++;
                }
            }
            if(count > maxCount){
                maxCount=count;
                maxIndex=i;
            }
        }
        if(maxCount == 0){
            return -1;
        }
        return maxIndex;
    }

    public static void main(String[] args) {
        int [][] matrix = {{0, 1, 1, 1},
                {0, 0, 1, 1},
                {1, 1, 1, 1},
                {0, 0, 0, 0}};

        int n = 4, m = 4;

        int max1Index = findRowWithMaxOnes(matrix, n, m);
        System.out.println("max 1 index = "+max1Index);

        int[][] mat = new int[][]{{0,0,0},{0,1,1}};

        int[] result = rowAndMaximumOnes(mat);

        System.out.println("row index = "+ result[0] +", max count = "+ result[1]);

    }

    //LC- 2643. Row With Maximum Ones

    public static int[] rowAndMaximumOnes(int[][] mat) {
        int n = mat.length; // rows
        int m = mat[0].length; // cols

        int maxCount = 0;
        int maxIndex = 0;

        for (int i=0; i<n; i++){
            int count = 0;
            for (int j=0; j<m; j++){
                if(mat[i][j] == 1){
                    count++;
                }
            }
            if(count > maxCount){
                maxCount=count;
                maxIndex=i;
            }
        }
        return new int[] {maxIndex, maxCount};
    }
}
