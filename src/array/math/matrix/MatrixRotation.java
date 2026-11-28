package array.math.matrix;

import java.util.Scanner;

/*

Rotate the matrix by 180 degrees, either clockwise or anti-clockwise.

input:

4
1
1
2
1 2
3 4
3
1 2 3
4 5 6
7 8 9
4
1 2 3 4
5 6 7 8
9 10 11 12
13 14 15 16

output:

1
4 3
2 1
9 8 7
6 5 4
3 2 1
16 15 14 13
12 11 10 9
8 7 6 5
4 3 2 1

* */

public class MatrixRotation {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (--t >= 0) {

            int n = scanner.nextInt();
            int[][] a = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = scanner.nextInt();
                }
            }

            // after rotation
            int[][] result = rotateMatrix(a, n);

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(result[i][j]+" ");
                }
                System.out.println();
            }
        }
    }

    static int[][] rotateMatrix(int[][] a, int n){

        if(n==1)
            return a;

        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = a[n - i - 1][n - j - 1];
            }
        }
        return matrix;
    }
}
