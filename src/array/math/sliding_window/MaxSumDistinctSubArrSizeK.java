package array.math.sliding_window;

import java.util.HashSet;
import java.util.Set;

/*
LeetCode 2461. Maximum Sum of Distinct Subarrays With Length K

You are given an integer array nums and an integer k.
Find the maximum subarray sum of all the subarrays of nums that meet the following conditions:

The length of the subarray is k, and

All the elements of the subarray are distinct.

Return the maximum subarray sum of all the subarrays that meet the conditions.
If no subarray meets the conditions, return 0.

A subarray is a contiguous non-empty sequence of elements within an array.

Example 1:

Input: nums = [1,5,4,2,9,9,9], k = 3
Output: 15
Explanation: The subarrays of nums with length 3 are:
- [1,5,4] which meets the requirements and has a sum of 10.
- [5,4,2] which meets the requirements and has a sum of 11.
- [4,2,9] which meets the requirements and has a sum of 15.
- [2,9,9] which does not meet the requirements because the element 9 is repeated.
- [9,9,9] which does not meet the requirements because the element 9 is repeated.
We return 15 because it is the maximum subarray sum of all the subarrays
that meet the conditions

Example 2:

Input: nums = [4,4,4], k = 3
Output: 0
Explanation: The subarrays of nums with length 3 are:
- [4,4,4] which does not meet the requirements because the element 4 is repeated.
We return 0 because no subarrays meet the conditions.
* */

public class MaxSumDistinctSubArrSizeK {

    // incorrect approach
    /*
    public long maximumSubarraySum(int[] arr, int k) {

        int n = arr.length;
        boolean isDistinct = false;

        int maxSum = -1;

        int left = 0;
        int right = k-1;
        while(right < n){

            int sum = 0;

            Set<Integer> distincts = new HashSet<>();
            for(int i = left; i <= right; i++){
                if(!distincts.isEmpty() && distincts.contains(arr[i])){
                    break;
                }else{
                    distincts.add(arr[i]);
                    sum += arr[i];
                }
            }
            maxSum = Math.max(maxSum, sum);
            right++;
            left++;
        }
        return maxSum;
    }*/

    // Efficient approach

    public static long maximumSubarraySum(int[] nums, int k) {
        long maxSum = 0;
        long currentSum = 0;
        int left = 0;

        // Use a HashSet to track distinct elements in the current window
        Set<Integer> windowSet = new HashSet<>();

        for (int right = 0; right < nums.length; right++) {
            // If the current element is already in the set,
            // shrink the window from the left until the duplicate is removed
            while (windowSet.contains(nums[right])) {
                windowSet.remove(nums[left]);
                currentSum -= nums[left];
                left++;
            }

            // Add the current element
            windowSet.add(nums[right]);
            currentSum += nums[right];

            // If the window size exceeds k, remove the leftmost element
            if (right - left + 1 > k) {
                windowSet.remove(nums[left]);
                currentSum -= nums[left];
                left++;
            }

            // If the window is exactly size k, update maxSum
            // (Distinctness is guaranteed by the 'while' loop logic above)
            if (right - left + 1 == k) {
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {1,5,4,2,9,9,9};
        int k = 3;

        long maxSum = maximumSubarraySum(arr, k);

        System.out.println(maxSum);
    }
}
