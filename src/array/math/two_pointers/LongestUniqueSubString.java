package array.math.two_pointers;

/*
LeetCode 3. Longest Substring Without Repeating Characters

Given a string s, find the length of the longest
substring without repeating characters. (non-repeating characters.)

Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
* */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestUniqueSubString {

    // partially correct
    public int longestUniqueSubstring1(String s) {

        int n = s.length();
        int longest = 0;
        int distinct = 0;

        Map<Character, Boolean> visited = new HashMap<>();

        for(int i=0; i<n; i++){

            char c = s.charAt(i);
            if(visited.containsKey(c)){
                longest = Math.max(longest, distinct);
                distinct=0;
            }else{
                visited.put(c, true);
                distinct++;
            }
        }

        return longest;
    }

    public int longestUniqueSubstring2(String s) {

        int n = s.length();
        int longest = 0;
        int distinct = 0;

        Set<Character> visited = new HashSet<>();

        for(int i=0; i<n; i++){
            char c = s.charAt(i);
            if(visited.contains(c)){
                longest = Math.max(longest, distinct);
                visited.clear();
                distinct=0;
            }else{
                visited.add(c);
                distinct++;
            }
        }
        return longest;
    }

    // Sliding Window + Set

    public int longestUniqueSubstring(String s) {
        int left = 0;
        int right = 0;
        int longest = 0;
        Set<Character> seen = new HashSet<>();
        while (right < s.length()) {
            char c = s.charAt(right);
            if (seen.contains(c)) {
                seen.remove(s.charAt(left));
                left++;
            } else {
                seen.add(c);
                longest = Math.max(longest, right - left + 1);
                right++;
            }
        }
        return longest;
    }
}
