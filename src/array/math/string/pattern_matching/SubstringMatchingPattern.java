package array.math.string.pattern_matching;

/*
LC 3407. Substring Matching Pattern

You are given a string s and a pattern string p, where p contains exactly one '*' character.

The '*' in p can be replaced with any sequence of zero or more characters.

Return true if p can be made a substring of s, and false otherwise.

Input: s = "leetcode", p = "ee*e"

Output: true

Explanation:

By replacing the '*' with "tcod", the substring "eetcode" matches the pattern.

Input: s = "car", p = "c*v"

Output: false

Explanation:

There is no substring matching the pattern.

Input: s = "luck", p = "u*"

Output: true
* */
public class SubstringMatchingPattern {

    public static boolean hasMatch(String s, String p) {
        if(p.equals("*"))
            return true;

        int n = s.length();
        int m = p.length();

        int start = p.indexOf("*");

        String s1 = p.substring(0, start);
        String s2 = p.substring(start+1, m);

        int check = s.indexOf(s1);

        String s3 = s.substring(check + s1.length(), n);

        int check2 = s3.indexOf(s2);

        if(check == -1 || check2 == -1){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "leetcode", p = "ee*e";

        boolean result = hasMatch(s, p);

        System.out.print("String contains substring p ? " + result);
    }
}
