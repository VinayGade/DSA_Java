package array.math;

/*
LeetCode 41. First Missing Positive

Smallest Positive Missing

You are given an integer array arr[].
find the smallest positive number missing from the array.

Note: Positive number starts from 1. The array can have negative integers too.

Input: arr[] = [2, -3, 4, 1, 1, 7]
Output: 3
Explanation: Smallest positive missing number is 3.

Input: arr[] = [5, 3, 2, 5, 1]
Output: 4
Explanation: Smallest positive missing number is 4.

Input: arr[] = [-8, 0, -1, -4, -3]
Output: 1
Explanation: Smallest positive missing number is 1.

Example 1:

Input: nums = [1,2,0]
Output: 3
Explanation: The numbers in the range [1,2] are all in the array.

Example 2:

Input: nums = [3,4,-1,1]
Output: 2
Explanation: 1 is in the array but 2 is missing.

Example 3:

Input: nums = [7,8,9,11,12]
Output: 1
Explanation: The smallest positive integer 1 is missing.
* */

import java.util.Arrays;

public class MissingSmallestPositive {

    public static int missingNumber(int[] arr) {

        Arrays.sort(arr);

        // result will hold the current smallest missing number
        int result = 1;

        for(int i = 0; i<arr.length; i++){

            /*
            if we found result in array;
            result is not the missing number
            */
            if(arr[i] == result){
                result++;
            }

            /*
            if current element > result
                then result is missing
            */
            else if(arr[i] > result){
                break;
            }
        }
        return result;
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 2, 5, 1};

        int missing = missingNumber(arr);

        System.out.println(missing);
    }
}
