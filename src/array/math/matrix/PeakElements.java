package array.math.matrix;

import java.util.ArrayList;

/*

Given a 2D matrix mat[][], identify any peak element within the matrix.

An element is considered a peak if it is greater than or equal to its
four immediate neighbors: top, bottom, left, and right.

 For corner and edge elements, any missing neighbors are treated as having a value of negative infinity.

 Note: A peak element is not necessarily the global maximum,
  it only needs to satisfy the condition relative to its adjacent elements.
  Multiple peak elements may exist, return any one of them.



* */

public class PeakElements {

    public static ArrayList<Integer> findPeakGrid(int[][] mat) {

        ArrayList<Integer> peaks=new ArrayList<>();

        int n = mat.length;
        int m = mat[0].length;

        int i=0;
        int j=m-1;
        while(i < n && j >= 0)
        {
            int top = (i-1>=0) ? mat[i-1][j] : Integer.MIN_VALUE;
            int bottom = (i+1<mat.length) ? mat[i+1][j] : Integer.MIN_VALUE;
            int left = (j-1>=0) ? mat[i][j-1] : Integer.MIN_VALUE;
            int right = (j+1 < mat[0].length) ? mat[i][j+1] : Integer.MIN_VALUE;

            if(mat[i][j]<top)
            {
                i--;
            }
            else if(mat[i][j]<bottom)
            {
                i++;
            }
            else if(mat[i][j]<left)
            {
                j--;
            }
            else if(mat[i][j]<right)
            {
                j++;
            }
            else
            {
                peaks.add(i);
                peaks.add(j);
                return peaks;
            }
        }
        return peaks;
    }

    public static void main(String[] args) {

        int[][] mat = {{10, 20, 15},
                        {21, 30, 14},
                        {7, 16, 32}};

        ArrayList<Integer> peaks = findPeakGrid(mat);

        for(int peak: peaks){
            System.out.print(peak+" ");
        }
    }
}
