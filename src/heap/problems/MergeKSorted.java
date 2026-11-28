package heap.problems;

import java.util.ArrayList;
import java.util.PriorityQueue;

/*
Merge k Sorted Arrays

You are given a 2D matrix mat[][] of size n x m. Each row in the matrix is sorted in non-decreasing order.
 Your task is to merge all the rows and return a single sorted array that contains all the elements of the matrix.

 Examples :

Input: mat[][] = [[1, 3, 5, 7],

[2, 4, 6, 8],

[0, 9, 10, 11]]

Output: [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11]

Explanation: Merging all elements from the 3 sorted arrays and sorting them results in:
[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11].

Input: mat[][] = [[1, 2, 3, 4],

[2, 2, 3, 4],

[5, 5, 6, 6],

[7, 8, 9, 9]]

Output: [1, 2, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 8, 9, 9]
* */

public class MergeKSorted {

    // Approach 1: PriorityQueue (Min-Heap)

        // Helper class to store the element value, its row index, and its column index
        private static class QueueNode implements Comparable<QueueNode> {
            int value;
            int rowIndex;
            int colIndex;

            QueueNode(int value, int rowIndex, int colIndex) {
                this.value = value;
                this.rowIndex = rowIndex;
                this.colIndex = colIndex;
            }

            @Override
            public int compareTo(QueueNode other) {
                return Integer.compare(this.value, other.value);
            }
        }

        public static ArrayList<Integer> mergeArrays(int[][] mat) {
            ArrayList<Integer> result = new ArrayList<>();

            // Edge case: empty matrix
            if (mat == null || mat.length == 0) {
                return result;
            }

            // Min-Heap to keep track of the smallest element among the current pointers of all rows
            PriorityQueue<QueueNode> minHeap = new PriorityQueue<>();

            // Step 1: Push the first element of every non-empty row into the heap
            for (int i = 0; i < mat.length; i++) {
                if (mat[i].length > 0) {
                    minHeap.add(new QueueNode(mat[i][0], i, 0));
                }
            }

            // Step 2: Extract the minimum element and push the next element from the same row
            while (!minHeap.isEmpty()) {
                QueueNode curr = minHeap.poll();
                result.add(curr.value);

                // If there is a next element in the same row, add it to the heap
                if (curr.colIndex + 1 < mat[curr.rowIndex].length) {
                    minHeap.add(new QueueNode(
                            mat[curr.rowIndex][curr.colIndex + 1],
                            curr.rowIndex,
                            curr.colIndex + 1
                    ));
                }
            }

            return result;
        }

    public static void main(String[] args) {
            int[][] matrix = {{1, 3, 5, 7},{2, 4, 6, 8},{0, 9, 10, 11}};
        ArrayList<Integer> merged = mergeArrays(matrix);
        for(int x: merged){
            System.out.print(x+ " ");
        }
    }

    // Approach 2: Divide and Conquer

    public static ArrayList<Integer> mergeArraysInMatrix(int[][] mat) {
        ArrayList<Integer> result = new ArrayList<>();
        if (mat == null || mat.length == 0) {
            return result;
        }

        return divideAndConquer(mat, 0, mat.length - 1);
    }

    // Recursively divide the matrix rows in half
    private static ArrayList<Integer> divideAndConquer(int[][] mat, int start, int end) {
        // Base Case 1: Only one row left, convert it to ArrayList and return
        if (start == end) {
            ArrayList<Integer> singleRow = new ArrayList<>();
            for (int num : mat[start]) {
                singleRow.add(num);
            }
            return singleRow;
        }

        // Base Case 2: Two rows left, merge them directly
        if (start + 1 == end) {
            return mergeTwoArrays(mat[start], mat[end]);
        }

        // Divide step
        int mid = start + (end - start) / 2;

        // Conquer step
        ArrayList<Integer> leftHalf = divideAndConquer(mat, start, mid);
        ArrayList<Integer> rightHalf = divideAndConquer(mat, mid + 1, end);

        // Combine step
        return mergeTwoLists(leftHalf, rightHalf);
    }

    // Helper method to merge two primitive arrays into one ArrayList
    private static ArrayList<Integer> mergeTwoArrays(int[] a, int[] b) {
        ArrayList<Integer> res = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                res.add(a[i++]);
            } else {
                res.add(b[j++]);
            }
        }

        while (i < a.length) res.add(a[i++]);
        while (j < b.length) res.add(b[j++]);

        return res;
    }

    // Helper method to merge two already-merged ArrayLists
    private static ArrayList<Integer> mergeTwoLists(ArrayList<Integer> a, ArrayList<Integer> b) {
        ArrayList<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        int n = a.size(), m = b.size();

        while (i < n && j < m) {
            if (a.get(i) <= b.get(j)) {
                res.add(a.get(i++));
            } else {
                res.add(b.get(j++));
            }
        }

        while (i < n) res.add(a.get(i++));
        while (j < m) res.add(b.get(j++));

        return res;
    }
}
