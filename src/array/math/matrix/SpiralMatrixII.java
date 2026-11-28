package array.math.matrix;

// LeetCode 59. Spiral Matrix II

/*
Given a positive integer n, generate an n x n matrix
filled with elements from 1 to n^2 in spiral order.

Input: n = 3
Output: [[1,2,3],[8,9,4],[7,6,5]]

Input: n = 1
Output: [[1]]
* */
public class SpiralMatrixII {

    public int[][] generateMatrix(int n) {

        int[][] matrix = new int[n][n];

        int count = 1;

        int top = 0;
        int bottom = n-1;
        int left = 0;
        int right = n-1;

        while(top <= bottom && left <= right){

            // 1. left to right
            for(int col=left; col <= right; col++){
                matrix[top][col] = count;
                count++;
            }
            top++;

            // 2. top to bottom
            for(int row=top; row <= bottom; row++){
                matrix[row][right] = count;
                count++;
            }
            right--;

            // 3. right to left
            if(top <= bottom){
                for(int col=right; col >= left; col--){
                    matrix[bottom][col] = count;
                    count++;
                }
                bottom--;
            }

            // 4. bottom to top
            if(left <= right){
                for(int row=bottom; row >= top; row--){
                    matrix[row][left] = count;
                    count++;
                }
                left++;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {

    }
}
