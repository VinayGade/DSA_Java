package array.math.matrix;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Spiral Matrix Traversal: 2D matrix  M * N

input :
3 3
1 2 3
4 5 6
7 8 9

output:
spiral traversal :
 1 2 3 6 9 8 7 4 5

input:

3 4
2 4 6 8
10 12 14 16
18 20 22 24

output:
2 4 6 8 16 24 22 20 18 10 12 14

* */

public class SpiralTraversal {

    public static List<Integer> spiralOrder(int[][] matrix, int m, int n) {

        /*
        edge cases:

        single element     (1 * 1)
        single row         (1 * n)
        single column      (n * 1)
        Rectangular matrix (m != n)
        matrix[i][j] == 0 OR matrix[i][j] < 0

        */

        List<Integer> result = new ArrayList<>();

        int top = 0;
        int left = 0;
        int bottom = m-1;
        int right = n-1;

        while(top <= bottom && left <= right){

            // i : row-index
            // j : column-index

            // traverse left to right
            for(int j = left; j<=right; j++){
                result.add(matrix[top][j]);
            }
            top++;

            // traverse top to bottom
            for(int i = top; i<=bottom; i++){
                result.add(matrix[i][right]);
            }
            right--;

            // travers right to left
            if(top <= bottom){
                for(int j = right; j>=left; j--){
                    result.add(matrix[bottom][j]);
                }
                bottom--;
            }

            //traverse bottom to top
            if(left <= right){
                for(int i=bottom; i>=top; i--){
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while(--t >= 0) {
            int m = scanner.nextInt();
            int n = scanner.nextInt();

            int[][] matrix = new int[m][n];

            for(int i = 0; i<m; i++){
                for(int j=0; j<n; j++){
                    matrix[i][j] = scanner.nextInt();
                }
            }

            List<Integer> spiralTraversalPath = spiralOrder(matrix, m, n);

            System.out.println("\n spiral traversal path = ");

            for(int element: spiralTraversalPath){
                System.out.print(element+" ");
            }
        }
    }
}
