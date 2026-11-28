package array.math.sliding_window;

// LeetCode 209. Minimum Size Subarray Sum

/*
Given an array of positive integers nums and a positive integer target,
 return the minimal length of a subarray whose sum is greater than or equal to target.
  If there is no such subarray, return 0 instead.

  Example 1:

Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.

Example 2:

Input: target = 4, nums = [1,4,4]
Output: 1

Example 3:

Input: target = 11, nums = [1,1,1,1,1,1,1,1]
Output: 0
* */

public class MinimumSizeSubarraySum {

    //variable size sliding window O(N)
    public static int minSubArrayLen(int target, int[] arr) {

        int n=arr.length;
        int sum=0;
        int length=Integer.MAX_VALUE;
        int left=0;
        int right=0;
        while(right < n){
            sum+=arr[right];
            if(sum>=target){
                while(sum>=target){
                    length = Math.min(length, right - left + 1);
                    sum-=arr[left];
                    left++;
                }
            }
            right++;
        }
        if(length == Integer.MAX_VALUE)
            return 0;
        else return length;
    }

    public static void main(String[] args) {

        int[] arr = {2,3,1,2,4,3};
        int target = 7;
        int length = minSubArrayLen(target, arr);

        System.out.print(length);
    }
}
