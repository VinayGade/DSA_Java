package array.math.matrix;

// Search in fully rotated sorted 2D matrix

/*
You are given a 2D matrix mat[][] of size n x m that was initially filled in the following manner:

Each row is sorted in increasing order from left to right.
The first element of every row is greater than the last element of the previous row.

This implies that if the matrix is flattened row-wise, it forms a strictly sorted 1D array.
Later, this sorted 1D array was rotated at some unknown pivot. The rotated array was then
written back into the matrix row-wise to form the current matrix.

Given such a matrix mat[][] and an integer x, determine whether x exists in the matrix.

Input: x = 3,
mat[][] = [[7, 8, 9, 10],
          [11, 12, 13, 1],
          [2, 3, 4, 5]]
Output: true
Explanation: 3 is located at the 3rd row and 2nd column.

Input: x = 10,
mat[][] = [[6, 7, 8],
          [9, 1, 2],
          [3, 4, 5]]
Output: false
Explanation: The value 10 does not exist in the matrix.
* */

public class SearchRotatedMatrix {

    /*
    public boolean binarySearch(int[] row, int x){
        int low = 0;
        int high = row.length - 1;

        while(low < high){

            int mid = (low + high) / 2;

            if(x == row[mid]){
                return true;
            }else if(x < row[mid]){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return false;
    }

    public boolean searchMatrix(int[][] matrix, int x) {

        int n = matrix.length;

        boolean result = false;

        for(int i=0; i<n; i++){

            int[] row = matrix[i];
            boolean found = binarySearch(row, x);

            if(found){
                result = true;
                break;
            }
        }
        return result;
    }*/

    static boolean searchMatrix(int[][] mat, int x) {

        int n = mat.length;
        int m = mat[0].length;
        int left = 0, right = n * m - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            int row = mid / m;
            int col = mid % m;
            int midVal = mat[row][col];

            if (midVal == x) {
                return true;
            }

            int leftRow = left / m, leftCol = left % m;
            int rightRow = right / m, rightCol = right % m;
            int leftVal = mat[leftRow][leftCol];
            int rightVal = mat[rightRow][rightCol];

            if (leftVal <= midVal) {
                if (x >= leftVal && x < midVal) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (x > midVal && x <= rightVal) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int x = 10;
        int[][] mat = {{7, 8, 9, 10},
                {11, 12, 13, 1},
                {2, 3, 4, 5}};

        boolean found = searchMatrix(mat, x);
        System.out.println(found);
    }
}
