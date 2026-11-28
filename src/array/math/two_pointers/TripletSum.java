package array.math.two_pointers;

import java.util.Arrays;

/*
Triplet Sum in Array

Given an array arr[] and an integer target, determine if there exists a triplet in the array
whose sum equals the given target.

Return true if such a triplet exists, otherwise, return false.

Input: arr[] = [1, 4, 45, 6, 10, 8], target = 13
Output: true
Explanation: The triplet {1, 4, 8} sums up to 13.

Input: arr[] = [1, 2, 4, 3, 6, 7], target = 10
Output: true
Explanation: The triplets {1, 3, 6} and {1, 2, 7} both sum to 10.

Input: arr[] = [40, 20, 10, 3, 6, 7], target = 24
Output: false
Explanation: No triplet in the array sums to 24.
* */

public class TripletSum {

    public static boolean hasTripletSum(int arr[], int target) {

        Arrays.sort(arr);

        int n = arr.length;

        for(int i=0; i<(n-2); i++){

            int left = i+1;
            int right = n-1;

            int requiredSum = target - arr[i];

            while(left < right){

                if((arr[left] + arr[right]) == requiredSum)
                    return true;

                if((arr[left] + arr[right]) < requiredSum)
                    left++;

                else if((arr[left] + arr[right]) > requiredSum)
                    right--;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 45, 6, 10, 8};
        int target = 13;
        boolean hasTriplet = hasTripletSum(arr, target);
        System.out.print(hasTriplet ? "YES" : "NO");
    }
}
