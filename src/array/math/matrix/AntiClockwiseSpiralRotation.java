package array.math.matrix;

import java.util.Scanner;

/*
Spiral rotation
matrix, print the elements of the matrix in an anticlockwise spiral order starting from the top-left element.
For example, given the following matrix:

| 1   2   3   4 |
| 5   6   7   8 |
| 9  10  11  12 |
| 13 14  15  16 |

The output should be: [1,5,9,13,14,15,16,12,8,4,3,2,6,10,11,7]
* */

public class AntiClockwiseSpiralRotation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        int[] result = spiralOrderAnticlockwise(matrix);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    static int[] spiralOrderAnticlockwise(int[][] matrix){

        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0, right = cols - 1, top = 0, bottom = rows - 1;
        int[] result = new int[rows * cols];
        int index = 0;

        while (left <= right && top <= bottom) {
            // Traverse from top to bottom along the left column
            for (int i = top; i <= bottom; ++i) {
                result[index++] = matrix[i][left];
            }
            left++;

            // Traverse from left to right along the bottom row
            for (int i = left; i <= right; ++i) {
                result[index++] = matrix[bottom][i];
            }
            bottom--;

            if (left <= right) {
                // Traverse from bottom to top along the right column
                for (int i = bottom; i >= top; --i) {
                    result[index++] = matrix[i][right];
                }
                right--;
            }

            if (top <= bottom) {
                // Traverse from right to left along the top row
                for (int i = right; i >= left; --i) {
                    result[index++] = matrix[top][i];
                }
                top++;
            }
        }

        return result;
    }
}
