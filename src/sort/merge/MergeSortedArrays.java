package sort.merge;

import java.util.Scanner;

/*
CodeChef: visa-interview-questions:

Merge Sorted Arrays

given : 2 sorted arrays A, B.
... |A| = M+N     ... first M elements contain values, and remaining all '0'.
    |B| = N

Merge array B into A such that the resulting array is sorted in non-decreasing order.

Note: The merging should be done in-place in array A.
The zeros at the end of array A are placeholder positions for elements from array B.

output : (M+N) space-separated integers - the merged sorted array

input:
3 3
1 2 3 0 0 0
2 5 6

output:
1 2 2 3 5 6

input:
4 5
1 2 3 4 0 0 0 0 0
6 7 8 9 10

output:
1 2 3 4 6 7 8 9 10
* */

public class MergeSortedArrays {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int M = scanner.nextInt();
        int N = scanner.nextInt();

        int[] a = new int[N+M];
        int[] b = new int[N];

        for (int i = 0; i < (N+M); i++){
            a[i] = scanner.nextInt();
        }

        for (int i = 0; i < N; i++){
            b[i] = scanner.nextInt();
        }

        merge(a, b, M, N);

        for (int i = 0; i < (N+M); i++){
            System.out.print(a[i]+" ");
        }
    }

    private static void merge(int[] a, int[] b, int m, int n) {

        int i=0;
        int j=0;

        while(i<m && j<n){
            if(a[i] < b[j]){
                //a[i] = a[i];
                i++;
            }else if(a[i] > b[j]){
                a[i] = b[j];
                j++;
            }else{ // if(a[i] == b[j])
                b[j] = a[i+1];
                a[i+1] = a[i];
                i++;
            }
        }

        while(j<n){
            a[i] = b[j];
            j++;
            i++;
        }
    }

    // Approach: merge from end to start
    private static void mergeReverse(int[] a, int[] b, int m, int n) {
        int i = m - 1;
        // Index for the last element in the valid part of array A

        int j = n - 1;       // Index for the last element in array B

        int k = m + n - 1;
        // Index for the last position in the merged array A

        // Start merging from the end of both arrays
        while (i >= 0 && j >= 0) {
            if (a[i] > b[j]) {
                a[k--] = a[i--];  // Copy from A if A's element is larger
            } else {
                a[k--] = b[j--];  // Otherwise, copy from B
            }
        }

        // If there are any remaining elements in B, copy them to A
        while (j >= 0) {
            a[k--] = b[j--];
        }
    }
}
