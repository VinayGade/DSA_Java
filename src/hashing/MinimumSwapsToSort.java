package hashing;

// Minimum Swaps to Sort

/*
Given an array arr[] of distinct elements.
Find the minimum number of swaps required to sort the array in strictly increasing order.

Input: arr[] = [2, 8, 5, 4]
Output: 1
Explanation: Swap 8 with 4 to get the sorted array.

Input: arr[] = [10, 19, 6, 3, 5]
Output: 2
Explanation: Swap 10 with 3 and 19 with 5 to get the sorted array.

Input: arr[] = [1, 3, 4, 5, 6]
Output: 0
Explanation: Input array is already sorted.
* */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MinimumSwapsToSort {

    // Function to find the minimum number of swaps required to sort the array.
    public static int minSwaps(int[] arr) {

        int count = 0;

        Map<Integer, Integer> numberIndex = new HashMap<>();

        for(int i = 0; i<arr.length; i++){
            numberIndex.put(arr[i], i);
        }

        Arrays.sort(arr);

        int j = 0;
        while(j<arr.length){
            int index = numberIndex.get(arr[j]);

            if(index != j){
                count++;
                swap(arr, j, index);
            }

            else{
                j++;
            }
        }
        return count;
    }

    static void swap(int arr[], int left, int right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10, 19, 6, 3, 5};

        int count = minSwaps(arr);

        System.out.println(count);
    }
}
