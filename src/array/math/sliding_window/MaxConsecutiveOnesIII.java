package array.math.sliding_window;

/*

LeetCode 1004. Max Consecutive Ones III

Given a binary array nums and an integer k,
return the maximum number of consecutive 1's in the array if you can flip at most k 0's.

Example 1:

Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.

Example 2:

Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]

Constraints:
1 <= nums.length <= 100000
nums[i] is either 0 or 1.
0 <= k <= nums.length

* */

public class MaxConsecutiveOnesIII {

    static int longestOnes(int[] nums, int k){
        int left = 0, maxLength = 0, zeroCount = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeroCount++;
            }
            while (zeroCount > k) {
                if (nums[left] == 0) {
                    zeroCount--;
                }
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    static int findMaxConsecutiveOnesIII(int[] arr, int k) {
        int n = arr.length;
        int left = 0, window = 0, maxLen = 0;
        for(int right = 0; right < n; right++){
            window = window + arr[right];
            while((window+k) < (right-left+1)){
                window = window - arr[left];
                left++;
            }
            maxLen = Math.max(maxLen, right-left+1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        MaxConsecutiveOnesIII obj = new MaxConsecutiveOnesIII();
        int[] arr = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        int k = 3;
        int maxLength = obj.longestOnes(arr, k);
        System.out.print(maxLength);
    }
}
