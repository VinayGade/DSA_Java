package heap.problems;

import java.util.PriorityQueue;

/*
Given a matrix mat[][] of size n*n, where each row and column is sorted in non-decreasing order.
 Find the kth smallest element in the matrix.

 Input: mat[][] = [[16, 28, 60, 64], k = 3
                [22, 41, 63, 91],
                [27, 50, 87, 93],
                [36, 78, 87, 94]]
Output: 27

Input: mat[][] = [[10, 20, 30, 40], k = 7
                [15, 25, 35, 45],
                [24, 29, 37, 48],
                [32, 33, 39, 50]]
Output: 30
* */

public class KthSmallestMatrix {

    public static int kthSmallest(int[][] mat, int k) {

        int n = mat.length;
        int m = mat[0].length;

        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                heap.add(mat[i][j]);
            }
        }

        int l = 1;
        while(l < k){
            heap.poll();
            l++;
        }

        return heap.poll();
    }

    public static void main(String[] args) {

        int mat[][] = {{10, 20, 30, 40},
                {15, 25, 35, 45},
                {24, 29, 37, 48},
                {32, 33, 39, 50}};

        int k = 7;

        int smallest = kthSmallest(mat, k);

        System.out.print(smallest);
    }
}
