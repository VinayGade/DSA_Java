package array.math.two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
"""
LeetCode 15. 3Sum

Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]]
such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.

Notice that the solution set must not contain duplicate triplets.

Example 1:

Input: nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]
Explanation:
nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
The distinct triplets are [-1,0,1] and [-1,-1,2].
Notice that the order of the output and the order of the triplets does not matter.
Example 2:

Input: nums = [0,1,1]
Output: []
Explanation: The only possible triplet does not sum up to 0.
Example 3:

Input: nums = [0,0,0]
Output: [[0,0,0]]
Explanation: The only possible triplet sums up to 0.
"""

"""
CodeChef problem : Zero Sum Triplets:
Chef is arranging dishes on a table.

You are given an array of dishes with N dishes. Each dish has a number (positive, negative, or zero).


Chef wants to know:

Can we pick any 3 different dishes indices such that their total is exactly 0?

Your task is to find all such unique triplets.

A valid triplet contains 3 different numbers (on different indices) from the array.

The same triplet should not repeat.

Print each triplet in non-decreasing order.

If no triplet exists return empty array that will be treated as print -1.

input: [2, -2, 0 ,1, -1]. output: [[-2, 0, 2],[-1, 0, 1]].
input: [1, 2, 3, 4]. Output: -1.
"""
* */
public class ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        // Edge case: if array has fewer than 3 elements, no triplets can be formed
        if (nums == null || nums.length < 3) {
            return result;
        }

        // Step 1: Sort the array in ascending order
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // Early termination: If the current number is positive,
            // the sum of three numbers can never be 0 (since it's sorted).
            if (nums[i] > 0) {
                break;
            }

            // Skip duplicate elements for the first position to avoid duplicate triplets
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right];

                if (currentSum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicates for the left pointer
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // Skip duplicates for the right pointer
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    left++;
                    right--;
                } else if (currentSum < 0) {
                    left++; // Sum is too small, move left pointer to the right
                } else {
                    right--; // Sum is too large, move right pointer to the left
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, -2, 0 ,1, -1};
        List<List<Integer>> triplets = threeSum(arr);
        for(List<Integer> triplet: triplets){
            System.out.println(triplet);
        }
    }
}
