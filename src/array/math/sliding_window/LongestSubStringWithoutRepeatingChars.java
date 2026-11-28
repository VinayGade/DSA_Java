package array.math.sliding_window;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
LeetCode 3. Longest Substring Without Repeating Characters

Given a string s, find the length of the longest
substring
 without repeating characters.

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
public class LongestSubStringWithoutRepeatingChars {

    //Best approach: Sliding Window + Set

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

    // partially correct 2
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

    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int i = 0, j = 0, max = 0;
        Set<Character> set = new HashSet<>();

        while (j < n) {
            if (!set.contains(s.charAt(j))) {
                set.add(s.charAt(j++));
                max = Math.max(max, set.size());
            } else
                set.remove(s.charAt(i++));
        }

        return max;
    }

    // HashSet with 2 - pointers

    public static int lengthOfLongestSubstring(int n, String s) {
        Set<Character> charSet = new HashSet<>();

        int maxLength = 0;
        int left = 0;
        int right = 0;

        while (right < s.length()) {
            while (charSet.contains(s.charAt(right))) {
                charSet.remove(s.charAt(left));
                left++;
            }
            charSet.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }

        return maxLength;
    }

    public static int lengthOfLongestSubstring(String s, int n) {
        int maxLength = 0;
        int left = 0;
        Map<Character, Integer> lastSeen = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1;
            }
            maxLength = Math.max(maxLength, right - left + 1);
            lastSeen.put(c, right);
        }

        return maxLength;
    }

    public static int lengthLongestSubstringWithoutRepeatingCharacters(String s){

        int n = s.length();

        if(n == 0){
            return 0;
        }

        char[] arr = s.toCharArray();
        int pre = 0;

        HashMap<Character, Integer> map = new HashMap<>();  // character -> first index map

        for(int i=0; i<n; i++){

            if(!map.containsKey(arr[i])){
                map.put(arr[i], i);
            }else{
                pre = Math.max(pre, map.size());
                i = map.get(arr[i]);
                map.clear();
            }
        }
        return Math.max(pre, map.size());
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // Output: 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // Output: 1
        System.out.println(lengthLongestSubstringWithoutRepeatingCharacters("pwwkew"));   // Output: 3
    }
}
