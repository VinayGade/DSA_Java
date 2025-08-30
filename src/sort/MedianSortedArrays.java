package sort;

//Median of 2 sorted arrays:

/*
Given two sorted arrays of sizes N and M respectively.
 The task is to find the median of the two arrays when they get merged.
If there are even number of elements in the resulting array,
find the floor of the average of two medians.

Input:
N = 5, M = 6
arr[] = {1,2,3,4,5}
brr[] = {3,4,5,6,7,8}
Output: 4
Explanation: After merging two arrays,
elements will be as 1 2 3 3 4 4 5 5 6 7 8
So, median is 4.

Input:
N = 2, M = 3
arr[] = {1,2}
brr[] = {2,3,4}
Output: 2
Explanation: After merging two arrays,
elements will be as 1 2 2 3 4. So,
median is 2.
* */
public class MedianSortedArrays {

    // Function to find the median of the two arrays when they get merged.
    public static int findMedian(int arr[], int n, int brr[], int m) {
        int[] c = merge(arr, n, brr, m);

        int mid = c.length / 2;
        if (c.length % 2 == 0) { // even length
            return (c[mid] + c[mid - 1]) / 2; // floor division happens automatically
        } else { // odd length
            return c[mid];
        }
    }

    static int[] merge(int[] a, int n, int[] b, int m) {
        int[] c = new int[m + n];
        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (a[i] < b[j]) {
                c[k++] = a[i++];
            } else if (a[i] > b[j]) {
                c[k++] = b[j++];
            } else { // a[i] == b[j]
                c[k++] = a[i++];
                c[k++] = b[j++];  // insert both!
            }
        }

        while (i < n) {
            c[k++] = a[i++];
        }
        while (j < m) {
            c[k++] = b[j++];
        }
        return c;
    }

    // Driver
    public static void main(String[] args) {
        int N = 5, M = 6;
        int arr[] = {1, 2, 3, 4, 5};
        int brr[] = {3, 4, 5, 6, 7, 8};

        System.out.println(findMedian2arr(arr, N, brr, M)); // Output: 4
    }

    // Function to find the median of the two arrays when they get merged.
    public static int findMedian2arr(int arr[], int n, int brr[], int m) {

        int median = 0;
        int[] c = merge2arr(arr, n, brr, m);

        int mid = c.length / 2;

        if(c.length % 2 == 0){ // even length
            median = (c[mid] + c[mid-1]) / 2;
        }else{ // odd length
            median = c[mid];
        }
        return median;
    }

    static int[] merge2arr(int[] a, int n, int[] b, int m){

        int[] c = new int[m+n];
        int i = 0, j = 0, k = 0;
        while(i < n && j < m){
            if(a[i] < b[j]){
                c[k] = a[i];
                i++;
                k++;
            }else if(a[i] > b[j]){
                c[k] = b[j];
                j++;
                k++;
            }else{ // a[i] == b[j]
                c[k] = a[i];
                k++;
                c[k] = b[j];
                k++;
                i++;
                j++;
            }
        }
        while(i < n){
            c[k] = a[i];
            i++;
            k++;
        }
        while(j < m){
            c[k] = b[j];
            j++;
            k++;
        }
        return c;
    }

    // approach 2: without using extra space:

    static int findMedian2Sorted(int arr[], int n, int brr[], int m) {
        int total = n + m;
        int medianPos1 = (total - 1) / 2; // for odd or first median in even case
        int medianPos2 = total / 2;       // for even case

        int i = 0, j = 0, count = 0;
        int median1 = -1, median2 = -1;

        while (i < n || j < m) {
            int val;
            if (i < n && (j >= m || arr[i] <= brr[j])) {
                val = arr[i++];
            } else {
                val = brr[j++];
            }

            if (count == medianPos1) median1 = val;
            if (count == medianPos2) {
                median2 = val;
                break; // no need to continue further
            }
            count++;
        }

        if (total % 2 == 0) {
            return (median1 + median2) / 2; // floor of average
        } else {
            return median2;
        }
    }

}
