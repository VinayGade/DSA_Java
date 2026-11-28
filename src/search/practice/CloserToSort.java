package search.practice;

// Closer To Sort

/*
You are given an array arr[] of distinct positive integers that is closely sorted,
and a target element x, your task is to find the index of x in the array.
If x is not present, return -1.
Closer Sorted: The first array is sorted, but after sorting some elements are moved
to either of the adjacent positions, i.e, maybe to the arr[i+1] or arr[i-1].

Input: arr[] = [3 2 10 4 40], x = 2
Output: 1
Explanation: 2 is present at index 1 (0-based indexing) in the given array.

Input: arr[] = [2 1 4 3], x = 5
Output: -1
Explanation: 5 is not in the array so the output will be -1.
* */

public class CloserToSort {

    static int closer(int[] arr, int x) {

        int n = arr.length;

        if(n==2){
            if(arr[0] == x)
                return 0;
            else if(arr[1] == x)
                return 1;
            else
                return -1;
        }

        int index = binarySearch(arr, x, 0, (n-1));
        return index;
    }

    static int binarySearch(int[] a, int x, int low, int high){

        int index = -1;

        while(low <= high){

            int mid = (low + high)/2;

            if((mid-1) >= 0 && (mid+1) <= (a.length-1) &&
                    (a[mid] == x || a[mid-1] == x || a[mid+1] == x)){
                if(a[mid] == x)
                    index = mid;
                else if(a[mid-1] == x)
                    index = mid-1;
                else
                    index = mid+1;
                break;
            }else if(a[mid] < x){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return index;
    }

    public static void main(String[] args) {

        int[] arr = {3, 2, 10, 4, 40};
        int x = 2;

        int index = closer(arr, x);
        System.out.println(index);
    }
}
