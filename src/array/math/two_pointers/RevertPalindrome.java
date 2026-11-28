package array.math.two_pointers;

import java.util.HashSet;

/*
LeetCode 1328. Break a Palindrome

Given a palindromic string of lowercase English letters palindrome,
replace exactly one character with any lowercase English letter so that
the resulting string is not a palindrome and that it is
the lexicographically smallest one possible.

Return the resulting string. If there is no way to replace a character
to make it not a palindrome, return an empty string.

A string a is lexicographically smaller than a string b (of the same length)
if in the first position where a and b differ, a has a character
strictly smaller than the corresponding character in b.
For example, "abcc" is lexicographically smaller than "abcd"
because the first position they differ is at the fourth character,
and 'c' is smaller than 'd'.

Example 1:

Input: palindrome = "abccba"
Output: "aaccba"
Explanation: There are many ways to make "abccba" not a palindrome,
such as "zbccba", "aaccba", and "abacba".
Of all the ways, "aaccba" is the lexicographically smallest.
Example 2:

Input: palindrome = "a"
Output: ""
Explanation: There is no way to replace a single character to make
"a" not a palindrome, so return an empty string.

Constraints:

1 <= palindrome.length <= 1000
palindrome consists of only lowercase English letters.
* */
public class RevertPalindrome {

    // incorrect approach
    /*
    static HashSet<Character> findDistinctCharacters(String str){
        HashSet<Character> distinctChars = new HashSet<>();
        for(char c: str.toCharArray()){
            distinctChars.add(c);
        }
        return distinctChars;
    }

    public static String revertPalindrome(String palindrome){
        int n = palindrome.length();
        StringBuilder result = new StringBuilder();

        HashSet<Character> distinctChars = findDistinctCharacters(palindrome);
        int distinctCharsCount = distinctChars.size();

        if(distinctCharsCount == 1){
            if(palindrome.startsWith("a")){
                for(int i = 0; i < n-1; i++){
                    result.append(palindrome.charAt(i));
                }
                result.append("b");
            } else {
                result.append("a");
                for (int i = 1; i < n; i++) {
                    result.append(palindrome.charAt(i));
                }
            }
        }
        else {
            int half = (int) n / 2 - 1;
            for (int i = 0; i <= half; i++) {
                char ch = palindrome.charAt(i);
                if (ch != 'a') {
                    result.append("a");
                } else {
                    result.append(ch);
                }
            }
            result.append(result);
        }
        return result.toString();

    }*/

    // easy and efficient approach : Traverse only half string

    public static String breakPalindrome(String palindrome) {
        int n = palindrome.length();

        // A single character cannot be broken into a non-palindrome
        if (n <= 1) {
            return "";
        }

        char[] chars = palindrome.toCharArray();

        // Traverse only the first half of the string
        for (int i = 0; i < n / 2; i++) {
            if (chars[i] != 'a') {
                chars[i] = 'a';
                return new String(chars);
            }
        }

        // If all characters in the first half are 'a', change the last character to 'b'
        chars[n - 1] = 'b';
        return new String(chars);
    }

    public static void main(String[] args) {
        String s = "racecar";
        String result = breakPalindrome(s);
        System.out.print("palindrome: "+s+" ");
        System.out.print("Non-palindrome: "+result);
    }
}
