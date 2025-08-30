package array.math.matrix;

/*
2D Difference Array:

You are given a 2D integer matrix mat[][] of size n × m and a list of q operations opr[][].
Each operation is represented as an array [v, r1, c1, r2, c2], where:

v is the value to be added
(r1, c1) is the top-left cell of a submatrix
(r2, c2) is the bottom-right cell of the submatrix (inclusive)

For each of the q operations, add v to every element in the submatrix from (r1, c1) to (r2, c2).
Return the final matrix after applying all operations.

Input: mat[][] = [[1, 2, 3],  opr[][] = [[2, 0, 0, 1, 1], [-1, 1, 0, 2, 2]]
                [1, 1, 0],
                [4,-2, 2]]

Output: [[3, 4, 3],
        [2, 2, -1],
        [3, -3, 1]]
* */

import java.util.ArrayList;

public class DifferenceArr {

    static ArrayList<ArrayList<Integer>> applyDiff2D(int[][] mat, int[][] op) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        int n = op.length;

        for(int i=0;i<n;i++){
            int v = op[i][0];
            int r1=op[i][1];
            int c1=op[i][2];
            int r2=op[i][3];
            int c2=op[i][4];

            helper(mat, v, r1, c1, r2, c2);
        }

        for(int i = 0 ; i<mat.length ; i++){
            ArrayList<Integer> a = new ArrayList<>();
            for(int j = 0; j<mat[0].length; j++){
                a.add(mat[i][j]);
            }
            result.add(new ArrayList<>(a));
        }
        return result;
    }

    public static void helper(int[][] mat , int v , int r1 , int c1 , int r2 , int c2){

        for(int i = r1; i<=r2; i++){
            for(int j = c1; j<=c2; j++){
                mat[i][j] += v;
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {1, 1, 0}, {4,-2, 2}};
        int[][] opr = {{2, 0, 0, 1, 1}, {-1, 1, 0, 2, 2}};

        ArrayList<ArrayList<Integer>> result = applyDiff2D(matrix, opr);

        for(int i=0; i<result.size(); i++){
            ArrayList<Integer> list = result.get(i);
            for(int x: list) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}
