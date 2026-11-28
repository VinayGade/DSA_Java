package hashing;

import java.util.HashMap;
import java.util.Map;

/*
LeetCode 525. Contiguous Array

Given a binary array nums, return the maximum length of a contiguous subarray with an equal number of 0 and 1.

Example 1:

Input: nums = [0,1]
Output: 2
Explanation: [0, 1] is the longest contiguous subarray with an equal number of 0 and 1.

Example 2:

Input: nums = [0,1,0]
Output: 2
Explanation: [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.

Example 3:

Input: nums = [0,1,1,1,1,1,0,0,0]
Output: 6
Explanation: [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.
* */
public class ContiguousArray {

    public static int findMaxLength(int[] nums) {

        int n = nums.length;

        for(int i=0; i<n; i++){
            if(nums[i] == 0)
                nums[i] = -1;
        }

        int sum = 0;
        int maxLength = 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        for(int i=0; i<n; i++){
            sum += nums[i];
            if(map.containsKey(sum)){
                int last = map.get(sum);
                maxLength = Math.max(maxLength, i - last);
            }else{
                map.put(sum, i);
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {

        int[] nums = { 0,1,1,1,1,1,0,0,0 };
        int max = findMaxLength(nums);

        System.out.println(max);
    }
}
