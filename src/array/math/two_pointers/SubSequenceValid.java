package array.math.two_pointers;

// Check if a String is Subsequence of Other

/*
Given two strings s1 and s2. You have to check that s1 is a subsequence of s2 or not.
Note: A subsequence is a sequence that can be derived from another sequence by deleting some
elements without changing the order of the remaining elements.

Input: s1 = "AXY", s2 = "YADXCP"
Output: false
Explanation: s1 is not a subsequence of s2 as 'Y' appears before 'A'.

Input: s1 = "gksrek", s2 = "geeksforgeeks"
Output: true
Explanation: If we combine the bold character of "geeksforgeeks",
it equals to s1. So s1 is a subsequence of s2.
* */

public class SubSequenceValid {

    public static boolean isSubSeq(String s1, String s2) {

        int i = 0;
        int j = 0;
        int m = s1.length();
        int n = s2.length();

        while(i<m && j<n){

            if(s1.charAt(i) == s2.charAt(j)){
                i++;
                j++;
            }else{
                j++;
            }
            if(i==m)
                break;
        }
        return (i == m);
    }

    public static void main(String[] args) {

        String s1 = "gksrek";
        String s2 = "geeksforgeeks";

        boolean isSubsequence = isSubSeq(s1, s2);

        System.out.println(isSubsequence ? "YES" : "NO");
    }
}
