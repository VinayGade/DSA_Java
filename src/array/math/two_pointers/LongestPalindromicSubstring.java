package array.math.two_pointers;

/*
Leetcode 5. Longest Palindromic Substring

Given a string s, return the longest palindromic substring in s.

Example 1:

Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

Example 2:

Input: s = "cbbd"
Output: "bb"

Constraints:

1 <= s.length <= 1000
s consist of only digits and English letters.
* */

/*
Codechef : Dispute Resolving

You and Arup were arguing for who is a better problem solver, to resolve the matter
you two came to Aman and decided that his decision will be considered final.

Aman gave you both a string S of length N and
asked you both to find the length of the longest substring X
of the array such that reverse(X) = X

input:
3
3
aba
4
abcd
6
abbacc

output:
3
1
4
 */

public class LongestPalindromicSubstring {

    // Expand around center : 2 - Pointers approach

    public static String findLongestPalindrome(String s) {

        int n = s.length();

        String longestPalindrome = "";

        for (int i = 0; i < n; i++) {

            // find even length palindrome
            String evenPalindrome = findPalindrome(s, n, i, (i + 1));

            if (longestPalindrome.length() < evenPalindrome.length()) {
                longestPalindrome = evenPalindrome;
            }

            // find odd length palindrome
            String oddPalindrome = findPalindrome(s, n, i, i);

            if (longestPalindrome.length() < oddPalindrome.length()) {
                longestPalindrome = oddPalindrome;
            }
        }
        return longestPalindrome;
    }

    static String findPalindrome(String s, int n, int left, int right){

        while(left >= 0 && right < n && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return s.substring(left+1, right);
    }

    byte[] chars;
    int length;

    public String longestPalindrome(String s) {

        chars = s.getBytes();
        length = chars.length;
        if (length < 2)
            return s;

        int resultIdx = 0, resultSize = 0;

        int lowBucket = 1, highBucket = (length + 1) / 2;
        while (lowBucket <= highBucket) {
            int bucket = lowBucket + (highBucket - lowBucket) / 3;

            // try even size
            int size = bucket * 2;
            int idx = search(size);

            // try odd size
            if (idx < 0) {
                size--;
                idx = search(size);
            }

            if (idx >= 0) {
                resultSize = size;
                resultIdx = idx;
                lowBucket = bucket + 1;
            } else
                highBucket = bucket - 1;
        }
        return s.substring(resultIdx, resultIdx + resultSize);
    }

    private int search(int size) {
        for (int i = 0; i + size - 1 < length; i++) {
            if (valid(i, i + size - 1)) {
                return i;
            }
        }
        return -1;
    }

    private boolean valid(int left, int right) {
        while (left < right) {
            if (chars[left] != chars[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        LongestPalindromicSubstring lps = new LongestPalindromicSubstring();
        String s = "babad";
        String longest = lps.longestPalindrome(s);
        System.out.println(longest);

        s = "forgeeksskeegfor";
        //Output: "geeksskeeg"

        int length = longestPalindromeSubstring(s);
        System.out.println(length);

        s = "racecar12321";
        String result = findLongestPalindrome(s);
        System.out.println(result);
    }

    //best approach: Expand around center

    // return length of longest Palindrome Substring
    static int longestPalindromeSubstring(String s) {

        int n = s.length();

        if (n < 1)
            return 0;

        int start = 0, end = 0;

        for (int i = 0; i < n; i++) {
            // Odd length palindrome (center is i)
            int len1 = expandFromCenter(s, i, i, n);

            // Even length palindrome (center is between i and i+1)
            int len2 = expandFromCenter(s, i, (i + 1), n);

            int len = Math.max(len1, len2);

            // Update longest substring indices
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end   = i + len / 2;
            }
        }

        //return s.substring(start, end + 1);

        return end + 1 - start;
    }

    static int expandFromCenter(String s, int left, int right, int n) {
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // length of palindrome = right - left - 1
        return right - left - 1;
    }

    // return longest Palindrome Substring
    static String longestPalindromicSubstring(String s, int n) {

        if (n < 1)
            return "";

        int start = 0, end = 0;

        for (int i = 0; i < n; i++) {

            // Odd length palindrome (center is i)
            int len1 = expandFromCenter(s, i, i, n);

            // Even length palindrome (center is between i and i+1)
            int len2 = expandFromCenter(s, i, (i + 1), n);

            int len = Math.max(len1, len2);

            // Update longest substring indices
            if (len > (end - start + 1)) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        return s.substring(start, end + 1);
    }
}
