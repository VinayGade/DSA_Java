package dp.tabulation;

/*
LeetCode 44. Wildcard Matching

Given two strings pat and txt which may be of different sizes,
You have to return true if the wildcard pattern
i.e. pat, matches with txt else return false.

The wildcard pattern pat can include the characters '?' and '*'.

'?' – matches any single character.
'*' – matches any sequence of characters (including the empty sequence).
Note: The matching should cover the entire txt (not partial txt).

Examples:

Input: txt = "abcde", pat = "a?c*"
Output: true
Explanation: '?' matches with 'b' and '*' matches with "de".
Input: txt = "baaabab", pat = "a*ab"
Output: false
Explanation: The pattern starts with a, but the text starts with b, so the pattern does not match the text.
Input: txt = "abc", pat = "*"
Output: true
Explanation: '*' matches with whole text "abc".

Constraints:
1 ≤ txt.size(), pat.size() ≤ 100
* */

public class PatternMatching {

    // 2 - D Dynamic Programming

    public static boolean isWildCard(String txt, String pat) {

        int n = txt.length();
        int m = pat.length();

        boolean[][] dp = new boolean[m + 1][n + 1];

        // Base case: empty pattern matches empty text
        dp[0][0] = true;

        // If pattern starts with '*', it can match empty text
        for (int i = 1; i <= m; i++) {
            if (pat.charAt(i - 1) == '*') {
                dp[i][0] = dp[i - 1][0];
            } else {
                break;
            }
        }

        // Fill DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char p = pat.charAt(i - 1);
                char t = txt.charAt(j - 1);

                if (p == '?' || p == t) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (p == '*') {
                    dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
                } else {
                    dp[i][j] = false;
                }
            }
        }
        return dp[m][n];
    }

    // incorrect logic
    public static boolean wildCard(String txt, String pat) {
        /*
        ? : single char
        * : many characters
        */

        if(pat.equals("*"))
            return true;

        int n = txt.length();
        int m = pat.length();

        char start = pat.charAt(0);
        char end = pat.charAt(m-1);

        if(!pat.startsWith("?") && !pat.endsWith("?")
            && !pat.endsWith("*") && !pat.startsWith("*")){
            if(!pat.startsWith(String.valueOf(start)) ||
                !pat.endsWith(String.valueOf(end))){
                return false;
            }
        }

        for(int i=0; i<n; i++){
            char ch = txt.charAt(i);
            if(ch != pat.charAt(i)){
                char c = pat.charAt(i);
                if(c == '?'){
                    pat = pat.replace('?', ch);
                }else if(c == '*'){
                    if(i==(n-1)){
                        String subTxt = txt.substring(i);
                        pat = pat.replace("*", subTxt);
                        break;
                    }else{
                        String subTxt = "";
                        int j = i-1;
                        char key = pat.charAt(i+1);
                        char x = pat.charAt(j);
                        while(x != key){
                            if(j==(n-1)){
                                return false;
                            }else{
                                subTxt += x;
                                j++;
                            }
                        }
                        pat = pat.replace("*", subTxt);
                    }
                }else{
                    continue;
                }
            }
        }
        m = pat.length();

        if(n != m){
            return false;
        }else{
            return pat.equals(txt);
        }
    }

    public static void main(String[] args) {
        String txt = "abcde", pat = "a?c*";

        boolean flag = isWildCard(txt, pat);

        System.out.println("text "+txt+" matches with pattern "+pat+ " ? ");
        System.out.print(flag ? "YES" : "NO");
    }
}
