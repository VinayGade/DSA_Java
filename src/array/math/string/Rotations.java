package array.math.string;

// LeetCode 796. Rotate String

// Strings Rotations of Each Other

/*
Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.

A shift on s consists of moving the leftmost character of s to the rightmost position.

For example, if s = "abcde", then it will be "bcdea" after one shift.

Example 1:

Input: s = "abcde", goal = "cdeab"
Output: true
Example 2:

Input: s = "abcde", goal = "abced"
Output: false

* */
/*
You are given two strings s1 and s2, of equal lengths.
check if s2 is a rotated version of the string s1.

Note: A string is a rotation of another if it can be formed
by moving characters from the start to the end (or vice versa) without rearranging them.

Input: s1 = "abcd", s2 = "cdab"
Output: true
Explanation: After 2 right rotations, s1 will become equal to s2.

Input: s1 = "aab", s2 = "aba"
Output: true
Explanation: After 1 left rotation, s1 will become equal to s2.

Input: s1 = "abcd", s2 = "acbd"
Output: false
Explanation: Strings are not rotations of each other.
* */

public class Rotations {

    static boolean areRotations(String s1, String s2) {

        int n1 = s1.length();
        int n2 = s2.length();

        if(n1 != n2)
            return false;

        String s3 = s1 + s1;

        return s3.contains(s2); // s3.lastIndexOf(s2) >= 0;
    }

    // Approach 2 : rotate String S to obtain String "goal"

    boolean rotateString(String s, String goal){
        int n = s.length();
        int m = goal.length();

        if(n != m)
            return false;

        for(int i=0; i<n; i++){
            if(rotateString(s, goal, i, n, m)) {
                return true;
            }
        }
        return false;
    }

    boolean rotateString(String s, String goal, int rotation, int n, int m){

        for(int i=0; i<n; i++){
            if(s.charAt(i) != goal.charAt((i + rotation) % m)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String s1 = "abcd";
        String s2 = "cdab";

        boolean result = areRotations(s1, s2);

        System.out.print(result);
    }
}
