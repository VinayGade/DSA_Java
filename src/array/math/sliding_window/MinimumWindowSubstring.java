package array.math.sliding_window;

// LeetCode 76. Minimum Window Substring

import java.util.LinkedHashMap;
import java.util.Map;

/*
Given two strings s and t of lengths m and n respectively, return the minimum window
substring
 of s such that every character in t (including duplicates) is included in the window.
 If there is no such substring, return the empty string "".
* */
public class MinimumWindowSubstring {

    /*
    Example 1:

Input: s = "ADOBECODEBANC", t = "ABC"
Output: "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.
Example 2:

Input: s = "a", t = "a"
Output: "a"
Explanation: The entire string s is the minimum window.
Example 3:

Input: s = "a", t = "aa"
Output: ""
Explanation: Both 'a's from t must be included in the window.
Since the largest window of s only has one 'a', return empty string.

Constraints:

m == s.length
n == t.length
1 <= m, n <= 105
s and t consist of uppercase and lowercase English letters.
    * */
    public static void main(String[] args) {

        String s = "ADOBECODEBANC", t = "ABC";
        String subString = minWindow(s, t, s.length(), t.length());
        String subStr = minWindow(s, t);
        System.out.println(subString);
        System.out.println(subStr);
    }

    // Optimized code
    static String minWindow(String str, String t, int n, int m) {
        int[] freq = new int[123];
        for (int i = 0; i < m; i++) {
            freq[t.charAt(i)]++;
        }
        int minLen = Integer.MAX_VALUE, start = 0, copy, len;
        for (int s = 0, e = 0, count = m; e < n; e++) {
            if (freq[str.charAt(e)]-- > 0) {
                count--;
            }
            copy = count;
            while (count == 0 && s <= e) {
                if (freq[str.charAt(s++)]++ >= 0) {
                    count++;
                }
            }
            if (copy == 0 && minLen > (len = e - s + 2)) {
                minLen = len;
                start = s - 1;
            }
        }
        return minLen != Integer.MAX_VALUE ? str.substring(start, start + minLen) : "";
    }

    // solution from CodeChef
    private static String minWindowSubstring(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;

        int required = t.length();
        int left = 0, minLen = Integer.MAX_VALUE, startIdx = -1;
        int[] window = new int[128];

        for (int right = 0; right < s.length(); right++) {
            char rChar = s.charAt(right);
            if (need[rChar] > 0) {
                window[rChar]++;
                if (window[rChar] <= need[rChar]) required--;
            }

            while (required == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    startIdx = left;
                }
                char lChar = s.charAt(left);
                if (need[lChar] > 0) {
                    window[lChar]--;
                    if (window[lChar] < need[lChar]) required++;
                }
                left++;
            }
        }
        return startIdx == -1 ? "-1" : s.substring(startIdx, startIdx + minLen);
    }

    static String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();

        Map<Character, Integer> map = frequncy(t);

        int result = Integer.MAX_VALUE;
        int start = 0;
        int count = map.size();

        int i=0, j=0;
        while(j < m){
            char c = s.charAt(j);
            map.put(c, map.getOrDefault(c, 0) - 1);

            if(map.get(c) == 0)
                count--;

            if(count == 0){
                while(count == 0){
                    if(result > (j-i+1)){
                        result = j-i+1;
                        start = i;
                    }
                    char ch = s.charAt(i);
                    map.put(ch, map.getOrDefault(ch, 0) + 1);
                    if(map.get(ch) > 0)
                        count++;
                    i++;
                }
            }
            j++;
        }
        return (result != Integer.MAX_VALUE) ?
                s.substring(start, start + result) : "";
    }

    static Map<Character, Integer> frequncy(String s){
        Map<Character, Integer> charFreqMap = new LinkedHashMap<>();
        for(char x: s.toCharArray())
            charFreqMap.put(x, charFreqMap.getOrDefault(x, 0)+1);
        return charFreqMap;
    }

    // Best and Efficient : Sliding Window technique

    public String minWindowSubString(String s, String t) {

        /*
        input:
         s = "ADOBECODEBANC", t = "ABC"

         output: "BANC"
        * */

        String minWindow = "";

        char[] sarr = s.toCharArray();
        char[] tarr = t.toCharArray();

        int sourceLength = sarr.length;
        int targetLength = tarr.length;

        int[] targetFrequency = new int[128];
        int[] windowFrequency = new int[128];

        for(char c: tarr){
            targetFrequency[c]++;
        }

        int minWindowStart = -1;
        int minWindowLength = sourceLength + 1;

        int validCharCount = 0;

        // Sliding Window approach using 2 - pointers

        int left = 0;
        for(int right = 0; right < sourceLength; right++){

            //Expand Window by including character at right pointer
            char rightChar = sarr[right];
            windowFrequency[rightChar]++;

            // if this character contributes to a valid match,
            //   then increment valid char count
            if(windowFrequency[rightChar] <= targetFrequency[rightChar]){
                validCharCount++;
            }

            // Contract window from left while it remains valid
            while(validCharCount == targetLength){

                // Update minimum window if current window in smaller
                if((right - left + 1) < minWindowLength){
                    minWindowLength = (right - left + 1);
                    minWindowStart = left;
                }

                // Remove leftmost character from window
                char leftChar = sarr[left];

                // if removing this character breaks validity
                //   then decrement count
                if(windowFrequency[leftChar] <= targetFrequency[leftChar]){
                    validCharCount--;
                }

                windowFrequency[leftChar]--;
                left++;
            }
        }

        if(minWindowStart >= 0)
            minWindow = s.substring(minWindowStart, (minWindowStart + minWindowLength));

        return minWindow;
    }
}
