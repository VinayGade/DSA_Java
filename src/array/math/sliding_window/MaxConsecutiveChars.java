package array.math.sliding_window;

import java.util.HashMap;
import java.util.Map;

/*
LeetCode 1446. Consecutive Characters

The power of the string is the maximum length of a non-empty substring
that contains only one unique character.

Given a string s, return the power of s.

Example 1:

Input: s = "leetcode"
Output: 2
Explanation: The substring "ee" is of length 2 with the character 'e' only.

Example 2:

Input: s = "abbcccddddeeeeedcba"
Output: 5
Explanation: The substring "eeeee" is of length 5 with the character 'e' only.

* */

public class MaxConsecutiveChars {

    // Approach 1: using HashMap ... inefficient

    public static int maxPower(String s) {
        if (s.length() == 0) return 0;

        char[] arr = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();

        int currentStreak = 1;
        // Put the first character in case the loop doesn't handle single-char strings
        map.put(arr[0], 1);

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                currentStreak++;
            } else {
                currentStreak = 1; // Reset for the new character
            }

            // Update the map only if the new streak is higher than the stored one
            int peakSoFar = map.getOrDefault(arr[i], 0);
            if (currentStreak > peakSoFar) {
                map.put(arr[i], currentStreak);
            }
        }

        int maxFrequency = 0;
        for (int freq : map.values()) {
            maxFrequency = Math.max(maxFrequency, freq);
        }
        return maxFrequency;
    }

    // Approach 2 : Clean and Efficient

    public static int maximumPower(String s) {
        // 'count' tracks the current consecutive streak
        // 'maxCount' tracks the best we've seen so far
        int count = 1;
        int maxCount = 1;

        for (int i = 1; i < s.length(); i++) {
            // Compare current character with the previous one
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                // If they differ, reset count to 1 (starting new streak)
                count = 1;
            }
            // Update the global maximum after every step
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

    // Approach 3 : 2 - Pointers + Sliding Window

    public static int maxPower2(String s) {
        int n = s.length();
        int maxPower = 0;
        int i = 0;

        while (i < n) {
            int j = i;

            // Expand the right pointer (j) as long as characters match
            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }

            // The length of the current window of identical characters is (j - i)
            maxPower = Math.max(maxPower, j - i);

            // Slide the window: move 'i' to the start of the next sequence
            i = j;
        }
        return maxPower;
    }

    public static void main(String[] args) {
        String s = "abbcccddddeeeeedcba";
        int power = maximumPower(s);
        System.out.println(power);
    }
}
