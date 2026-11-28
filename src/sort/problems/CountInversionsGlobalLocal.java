package sort.problems;

// LeetCode 775. Global and Local Inversions
/*
You are given an integer array nums of length n which represents a permutation of
 all the integers in the range [0, n - 1].

 The number of global inversions is the number of the different pairs (i, j) where:

 0 <= i < j < n
nums[i] > nums[j]

The number of local inversions is the number of indices i where:
0 <= i < n - 1
nums[i] > nums[i + 1]

Return true if the number of global inversions is equal to the number of local inversions.

Example 1:

Input: nums = [1,0,2]
Output: true
Explanation: There is 1 global inversion and 1 local inversion.
Example 2:

Input: nums = [1,2,0]
Output: false
Explanation: There are 2 global inversions and 1 local inversion.

* */

public class CountInversionsGlobalLocal {

    public static boolean isIdealPermutation(int[] arr) {

        int n = arr.length;
        long globalInversionsCount = countGlobalInversions(arr, n);
        long localInversionsCount = countLocalInversions(arr, n);
        return globalInversionsCount == localInversionsCount;
    }

    public static long countGlobalInversions(int[] arr, int n){

        return mergeSort(arr, new int[n], 0, n-1);
    }

    static long mergeSort(int[] arr, int[] temp, int left, int right){
        long count = 0;

        if(left < right){
            int mid = left + (right - left) / 2;

            count += mergeSort(arr, temp, left, mid);
            count += mergeSort(arr, temp, mid+1, right);

            count += merge(arr, temp, left, mid, right);
        }
        return count;
    }

    static long merge(int[] arr, int[] C, int left, int mid, int right){

        long count = 0;

        int i = left;
        int j = mid+1;
        int k = left;

        while(i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                C[k++] = arr[i++];
            } else {
                C[k++] = arr[j++];
                count += (mid - i + 1);
            }
        }
        while(i <= mid){
            C[k++] = arr[i++];
        }
        while(j <= right){
            C[k++] = arr[j++];
        }
        i = left;
        while(i <= right){
            arr[i] = C[i];
            i++;
        }
        return count;
    }

    // 2 - pointers
    static long countLocalInversions(int[] arr, int n){
        long count = 0;

        int i = 0;
        int j = 1;

        while(j < n){
            if(arr[i] > arr[j]){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                count++;
            }
            i++;
            j++;
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,0};   // {1,0,2}

        boolean flag = isIdealPermutation(arr);

        System.out.print(flag);
    }
}
