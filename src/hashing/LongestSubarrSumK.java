package hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Longest Subarray With Sum K

// LeetCode 325: Maximum Size Subarray With Sum K

/*
You are given an array 'a' of size 'n' and an integer 'k'.
Find the length of the longest subarray of 'a' whose sum is equal to 'k'.

Example :
Input: ‘n’ = 7 ‘k’ = 3
‘a’ = [1, 2, 3, 1, 1, 1, 1]

Output: 3

Explanation: Subarrays whose sum = ‘3’ are:

[1, 2], [3], [1, 1, 1] and [1, 1, 1]

Here, the length of the longest subarray is 3, which is our final answer.
* */

public class LongestSubarrSumK {

    // Approach 1: HashMap + Prefix Sum

    public static int longestSubarraySum(int[] nums, int k) {
        Map<Long, Integer> prefixIndex = new HashMap<>();
        long prefixSum = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            // Case: subarray from 0 to i
            if (prefixSum == k) {
                maxLen = i + 1;
            }

            // Case: subarray ending at i
            if (prefixIndex.containsKey(prefixSum - k)) {
                maxLen = Math.max(maxLen, i - prefixIndex.get(prefixSum - k));
            }

            // Store only first occurrence
            prefixIndex.putIfAbsent(prefixSum, i);
        }

        return maxLen;
    }

    // Approach 2: Sliding Window

    /*NOTE:
    This Approach works correctly only if input array contains only positive integers.
    * */
    public static int longestSubArrayWithSumK(int []a, long k) {

        int n = a.length;
        int maxLength = 0;

        int currentSum = 0; // tracks the sum of the current window

        int left = 0;
        int right = 0;

        while(right < n){

            //expand the window by adding the current element
            currentSum += a[right];

            // Shrink the window from left if sum exceeds k
            while(left <= right && currentSum > k){
                currentSum -= a[left];
                left++;
            }

            // if sum matches k update the maximum length
            if(currentSum == k){
                maxLength = Math.max(maxLength, (right - left + 1));
            }

            right++; // move right pointer forward
        }
        return maxLength;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while(--t >= 0){
            int n = scanner.nextInt();
            int k = scanner.nextInt();

            int[] arr = new int[n];

            for(int i=0; i<n; i++){
                arr[i] = scanner.nextInt();
            }

            int length = longestSubarraySum(arr, k);
            System.out.println(length);
        }
        scanner.close();
    }
    // buggy code
    public static int longestSubArrSumK(int[] arr, int k){

        int n = arr.length;

        int prefixSum = 0;
        int maxLength = 0;

        Map<Integer, Integer> sumSeenIndexMap = new HashMap<>();

        for(int i=0; i<n; ++i){

            prefixSum += arr[i];

            // store only first occurence index of prefix sum
            if(!sumSeenIndexMap.containsKey(prefixSum)){
                sumSeenIndexMap.put(prefixSum, i);
            }

            /*
            if (prefixSum - k) exists in map
                then there exists such subarray from
                    (index of previous prefix + 1) to i
            * */
            int key = prefixSum - k;
            if(sumSeenIndexMap.containsKey(key)){
                maxLength = Math.max(maxLength, i-sumSeenIndexMap.get(key));
            }
        }
        return maxLength;
    }

    // Approach: Prefix Sums
    // fixed bugs

    public static int longestSubArrayWithSumEqualsK(int []a, long k) {
        int n = a.length;
        int maxLength = 0;

        // Map to store (prefix_sum, earliest_index)
        HashMap<Long, Integer> map = new HashMap<>();

        long currentSum = 0;

        for (int i = 0; i < n; i++) {
            // 1. Update the running cumulative sum
            currentSum += a[i];

            // 2. Case 1: If the sum from index 0 to i equals k
            if (currentSum == k) {
                maxLength = i + 1;
            }

            // 3. Case 2: Check if (currentSum - k) exists in the map
            long remaining = currentSum - k;
            if (map.containsKey(remaining)) {
                int length = i - map.get(remaining);
                maxLength = Math.max(maxLength, length);
            }

            // 4. Crucial Step: Only store the prefix sum if it doesn't already exist.
            // We want the EARLIEST index to maximize the subarray length.
            if (!map.containsKey(currentSum)) {
                map.put(currentSum, i);
            }
        }

        return maxLength;
    }
}
