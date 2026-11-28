package dp.tabulation;

/*
Interleaved Strings

Given strings s1, s2, and s3, find whether s3 is formed by an interleaving of s1 and s2.
Interleaving of two strings s1 and s2 is a way to mix their characters to form a new string s3,
while maintaining the relative order of characters from s1 and s2.

Conditions for interleaving:

Characters from s1 must appear in the same order in s3 as they are in s1.
Characters from s2 must appear in the same order in s3 as they are in s2.
The length of s3 must be equal to the combined length of s1 and s2.

Input: s1 = "AAB", s2 = "AAC", s3 = "AAAABC"
Output: true
Explanation: The string "AAAABC" has all characters of the other two strings and in the same order.

Input: s1 = "AB", s2 = "C", s3 = "ACB"
Output: true

Input: s1 = "YX", s2 = "X", s3 = "XXY"
Output: false
* */

public class InterleavedStrings {

    // 3 - Pointers approach: partially correct

    public boolean isInterleavedStrings(String s1, String s2, String s3) {

        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();

        if((n1 + n2) != n3)
            return false;

        int i = 0;
        int j = 0;
        int k = 0;

        while(k < n3){
            if(i < n1 && j < n2 &&
                s3.charAt(k) == s1.charAt(i) &&
                s3.charAt(k) == s2.charAt(j))
            {
                i++;
                j++;
            }

            if(i < n1 && s3.charAt(k) == s1.charAt(i)){
                i++;
            }else if(j < n2 && s3.charAt(k) == s2.charAt(j)){
                j++;
            }
            k++;
        }
        if(i == n1 && j == n2)
            return true;
        return false;
    }

    // 2 - Pointers approach: partially correct

    public boolean isInterleaved(String s1, String s2, String s3) {

        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();

        int j=0;
        for(int i=0; i<n3 && j<n1; i++){
            if(s1.charAt(j) == s3.charAt(i)){
                j++;
            }
        }

        if(j != n1){
            return false;
        }

        j=0;
        for(int i=0; i<n3 && i<n2; i++){
            if(s2.charAt(j) == s3.charAt(i)){
                j++;
            }
        }
        return j == n2;
    }

    // 2- pointers : approach ... partially correct

    public boolean isInterLeaved(String s1, String s2, String s3) {

        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();

        int i = n1-1;
        int j = n3-1;

        while(i>=0 && j>=0){
            if(s1.charAt(i) == s3.charAt(j)){
                i--;
            }
            j--;
        }

        if(i != -1)
            return false;

        i = n2-1;
        j = n3-1;

        while(i>=0 && j>=0){
            if(s2.charAt(i) == s3.charAt(j)){
                i--;
            }
            j--;
        }

        return i == -1;
    }

    // 2-D Dynamic Programming
    public static boolean isInterleave(String a, String b, String c) {
        int x=a.length();
        int y=b.length();
        if(x+y!=c.length()){
            return false;
        }
        boolean dp[][]=new boolean[x+1][y+1];
        dp[0][0]= true;
        for(int i=0;i<x+1;i++){
            for(int j=0;j<y+1;j++){
                if(i>0 && a.charAt(i-1)==c.charAt(i+j-1)){
                    dp[i][j]=dp[i][j] || dp[i-1][j];
                }
                if(j>0 && b.charAt(j-1)==c.charAt(i+j-1)){
                    dp[i][j]=dp[i][j] || dp[i][j-1];
                }
            }
        }
        return dp[x][y];
    }

    public static void main(String[] args) {

        String s1 = "AAB", s2 = "AAC", s3 = "AAAABC";

        boolean result = isInterleave(s1, s2, s3);

        System.out.print(result);
    }
}
