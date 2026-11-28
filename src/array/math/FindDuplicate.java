package array.math;

// LeetCode 287. Find the Duplicate Number

/*
Given an array of integers nums containing n + 1 integers
 where each integer is in the range [1, n] inclusive.
There is only one repeated number in nums, return this repeated number.

Example 1:

Input: nums = [1,3,4,2,2]
Output: 2
Example 2:

Input: nums = [3,1,3,4,2]
Output: 3
Example 3:

Input: nums = [3,3,3,3,3]
Output: 3
* */
public class FindDuplicate {

    public static int findDuplicate(int[] arr) {

        int n = arr.length;
        int[] frequency = new int[n];

        for(int i=0; i<n; i++){
            frequency[arr[i]]++;

            if(frequency[arr[i]] > 1)
                return arr[i];
        }
        return arr.length;
    }

    public static void main(String[] args) {
        int[] nums = {1,3,4,2,2};

        int duplicate = findDuplicate(nums);

        System.out.print("Duplicate = "+duplicate);
    }
}
