package array.math.matrix;

/*
LeetCode 1901. Find a Peak Element II (Peak Element in Matrix)

A peak element in a 2D grid is an element that is strictly greater than
all of its adjacent neighbors to the left, right, top, and bottom.

Given a 0-indexed m x n matrix mat where no two adjacent cells are equal,
 find any peak element mat[i][j] and return the length 2 array [i,j].

 You may assume that the entire matrix is surrounded by an outer perimeter with the value -1 in each cell.

Note: You must write an algorithm that runs in O(m log(n)) or O(n log(m)) time.
*
* */

public class PeakElementII {

    public static int[] findPeakInGrid(int[][] mat) {

        int[] peak = new int[2];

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
                peak[0] = i;
                peak[1] = j;
                break;
            }
        }
        return peak;
    }

    public static int[] findPeakGrid(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int left = 0, right = n - 1;

        while (left <= right) {
            int midCol = left + (right - left) / 2;
            int maxRow = 0;
            for (int i = 0; i < m; i++)
                if (mat[i][midCol] > mat[maxRow][midCol])
                    maxRow = i;

            int up = (maxRow-1 >= 0) ? mat[maxRow-1][midCol] : -1;
            int down = (maxRow+1 < m) ? mat[maxRow+1][midCol] : -1;
            int leftN = (midCol-1 >= 0) ? mat[maxRow][midCol-1] : -1;
            int rightN = (midCol+1 < n) ? mat[maxRow][midCol+1] : -1;

            if (mat[maxRow][midCol] > up && mat[maxRow][midCol] > down &&
                    mat[maxRow][midCol] > leftN && mat[maxRow][midCol] > rightN)
                return new int[]{maxRow, midCol};

            if (leftN > mat[maxRow][midCol])
                right = midCol - 1;
            else
                left = midCol + 1;
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[][] mat = new int[][]{{10,20,15},{21,30,14},{7,16,32}};

        int[] peakIndex = findPeakInGrid(mat);

        System.out.print(peakIndex[0] + " " + peakIndex[1]);

    }
}

/*
Intuition
We use Binary Search on columns to narrow down where a peak can exist.

Pick the middle column.

Find the maximum element in that column (maxRow).

Compare it with its left and right neighbors.

If it’s greater than both → it’s a peak.

If left neighbor is greater → move left.

If right neighbor is greater → move right.

This ensures we eliminate half the columns each time.


Algorithm:

Initialize left = 0, right = n - 1.

    While left <= right:

        Find midCol = (left + right) / 2.

        Find maxRow = index of max element in midCol.

        Get neighbors:

        leftNeighbor = mat[maxRow][midCol - 1] or -1

        rightNeighbor = mat[maxRow][midCol + 1] or -1

        If
            mat[maxRow][midCol] > both neighbors → return [maxRow, midCol].

        Else
            move towards the larger neighbor (left/right).
* */
