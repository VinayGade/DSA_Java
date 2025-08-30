package hashing;
//LeetCode 2395 : Find Subarrays With Equal Sum

/*
determine whether there exist two subarrays of length 2 with equal sum
two subarrays must begin at different indices.

Input: nums = [4,2,4]
Output: true
Explanation: The subarrays with elements [4,2] and [2,4] have the same sum of 6.

Example 2:

Input: nums = [1,2,3,4,5]
Output: false
Explanation: No two subarrays of size 2 have the same sum.

Example 3:

Input: nums = [0,0,0]
Output: true
* */

import java.util.HashSet;

public class SubarrEqualSum {

    public static boolean findSubarrays(int[] nums) {

        int n = nums.length;
        int count = 0;
        boolean found = false;
        HashSet<Integer> sums = new HashSet<>();
        for(int i=0; i<(n-1); i++){
            int sum = nums[i] + nums[i+1];
            if(sums.contains(sum)){
                found = true;
                break;
            }
            sums.add(sum);
        }
        return found;
    }

    public static void main(String[] args) {

        int[] nums = {4,2,4};

        boolean result = findSubarrays(nums);

        System.out.println(result);
    }
}
