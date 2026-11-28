package array.math.string;

// LeetCode 1392. Longest Happy Prefix

/*
A string is called a happy prefix if is a non-empty prefix which is also a suffix (excluding itself).

Given a string s, return the longest happy prefix of s. Return an empty string "" if no such prefix exists.

Input: s = "level"
Output: "l"
Explanation: s contains 4 prefix excluding itself ("l", "le", "lev", "leve"), and
suffix ("l", "el", "vel", "evel"). The largest prefix which is also suffix is given by "l".

Input: s = "ababab"
Output: "abab"
Explanation: "abab" is the largest prefix which is also suffix.
 They can overlap in the original string.

input:
 4
levelup
abcabc
racecar
xyz

output:
l
abc

Explanation:
"levelup"

Prefixes: "l", "le", "lev", "leve", "level", "levelu"
Suffixes: "p", "up", "lup", "elup", "velup", "evelup"
Longest happy prefix: "l"
"abcabc"

Prefixes: "a", "ab", "abc", "abca", "abcab"
Suffixes: "c", "bc", "abc", "babc", "cbabc"
Longest happy prefix: "abc"
"racecar"

No non-empty prefix is equal to a suffix -> output is empty
"xyz"

No happy prefix ? output is empty
* */

public class LongestHappyPrefix {

    public static String longestPrefix(String s) {

        int n = s.length();

        if (n == 0)
            return "";

        int[] lps = new int[n];
        int len = 0;
        // pointer that tracks the current longest prefix-suffix length.

        lps[0] = 0;

        for (int i = 1; i < n; i++) {
            while (len > 0 && s.charAt(i) != s.charAt(len)) {
                len = lps[len - 1];
            }
            // If s[i] == s[len], increment len and assign lps[i] = len.
            if (s.charAt(i) == s.charAt(len)) {
                len++;
            }
            lps[i] = len;
        }
        int longest = lps[n - 1];
        return s.substring(0, longest);
    }

    public static void main(String[] args) {

        String s = "abcabc";
        String happyPrefix = longestPrefix(s);

        System.out.print(happyPrefix);
    }
}
