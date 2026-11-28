package search.practice;

//Count elements less than or equal to k in a sorted rotated array

/*
Given a sorted array arr[] containing distinct positive integers that has been rotated at some
unknown pivot, and a value x.
count the number of elements in the array that are less than or equal to x.

Input: arr[] = [4, 5, 8, 1, 3], x = 6
Output: 4
Explanation: 1, 3, 4 and 5 are less than 6, so the count of all elements less than 6 is 4.

Input: arr[] = [6, 10, 12, 15, 2, 4, 5], x = 14
Output: 6
Explanation: All elements except 15 are less than 14, so the count of all elements less than 14 is 6.

* */


public class CountLessThanKRotatedArr {

    // Linear Search : less efficient

    public static int countLessEqual(int[] arr, int x) {

        int count = 0;

        // linear search

        for(int i = 0; i<arr.length; i++){
            if(arr[i] <= x){
                count++;
            }
        }
        return count;
    }

    /* Binary Search

       i. find Pivot index
       ii.  leftSide = arr[0 .. pivot-1]  ... elements < pivot
       iii. rightSide = arr[pivot .. n-1]  ... elements >= pivot
       iv.  count = leftSide + rightSide
    * */

    public static int countLesserOrEqual(int[] arr, int x) {

        int pivot = getPivot(arr);

        int leftSide = getLessEqual(arr, x, 0, pivot - 1);
        int rightSide = getLessEqual(arr, x, pivot, arr.length - 1);

        return leftSide + rightSide;

    }

    private static int getPivot(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while(left < right){

            int mid = left + (right - left) / 2;

            if(arr[mid] > arr[right]){
                left = mid + 1;
            }else{
                right = mid;
            }
        }
        return left;
    }

    private static int getLessEqual(int[] arr, int x, int left, int right) {

        int position = left;

        while(left <= right){

            int mid = left + (right - left) / 2;

            if(x >= arr[mid]){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }

        return left - position;
    }

    public static void main(String[] args) {

        int[] arr = {6, 10, 12, 15, 2, 4, 5};
        int x = 14;

        int count = countLesserOrEqual(arr, x);

        System.out.println(count);
    }
}
