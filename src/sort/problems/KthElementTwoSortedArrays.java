package sort.problems;

/*
Kth Element of Two Sorted Arrays

You are given two sorted arrays A and B of sizes M and N.
Find the Kth element of the array you get when you merge A and B into a single sorted array.

Note: You do not need to construct the merged array explicitly; just output the Kth element.

input:
3 5
5 10 15
2 6 12 20 25
4

output:
10
* */

public class KthElementTwoSortedArrays {

    // Approach 1: Merging 2 arrays and then find kth element

    private static int findKthElement(int[] a, int[] b, int k) {
        int[] c = merge(a, b);
        return c[k-1];
    }

    private static int[] merge(int[] a, int[] b){

        int m = a.length;
        int n = b.length;

        int [] c = new int[m+n];

        int i = 0;
        int j = 0;
        int k = 0;

        while(i < m && j < n){
            if(a[i] <= b[j]){
                c[k] = a[i];
                i++;
                k++;
            } else {
                c[k] = b[j];
                j++;
                k++;
            }
        }

        while(i < m){
            c[k] = a[i];
            i++;
            k++;
        }

        while(j < n){
            c[k] = b[j];
            j++;
            k++;
        }

        return c;
    }

    // Approach 2: Iterating through both arrays until we obtain kth element

    private static int findKthElementFrom2SortedArrays(int[] A, int[] B, int k) {

        int target = 0;
        int count = 0;

        int m = A.length;
        int n = B.length;

        int i = 0;
        int j = 0;

        while (i < m && j < n) {
            if (A[i] <= B[j]) {
                target = A[i];
                i++;
            }
            else {
                target = B[j];
                j++;
            }
            count++;
            if(count == k)
                return target;
        }
        while (i < m) {
            target = A[i];
            i++;
            count++;
            if (count == k) {
                return target;
            }
        }
        while (j < n) {
            target = B[j];
            j++;
            count++;
            if (count == k) {
                return target;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] A = {5, 10, 15};
        int[] B = {2, 6, 12, 20, 25};

        int k = 4;

        int kthElement = findKthElementFrom2SortedArrays(A, B, k);

        System.out.println(kthElement);
    }
}
