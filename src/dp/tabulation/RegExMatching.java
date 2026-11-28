package dp.tabulation;

/*
LeetCode 10. Regular Expression Matching

Given an input string s and a pattern p,
 implement regular expression matching with support for '.' and '*' where:

'.' Matches any single character.
'*' Matches zero or more of the preceding element.

Return a boolean indicating whether the matching covers the entire input string (not partial).

Example 1:

Input: s = "aa", p = "a"
Output: false
Explanation: "a" does not match the entire string "aa".
Example 2:

Input: s = "aa", p = "a*"
Output: true
Explanation: '*' means zero or more of the preceding element, 'a'. Therefore, by repeating 'a' once, it becomes "aa".
Example 3:

Input: s = "ab", p = ".*"
Output: true
Explanation: ".*" means "zero or more (*) of any character (.)".

Input:
s = "a", p = "ab*c*d*"
Output: true

Input:
s = "aab", p = "c*a*b"
Output: true

Constraints:

1 <= s.length <= 20
1 <= p.length <= 20
s contains only lowercase English letters.
p contains only lowercase English letters, '.', and '*'.
It is guaranteed for each appearance of the character '*', there will be a previous valid character to match.
* */
public class RegExMatching {

    public static boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        // dp[i][j] will be true if s[0..i-1] matches p[0..j-1]
        boolean[][] dp = new boolean[m + 1][n + 1];

        // Base case: empty string matches empty pattern
        dp[0][0] = true;

        // Deals with patterns like a*, a*b*, a*b*c* matching an empty string
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }

        // Build the DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char sc = s.charAt(i - 1);
                char pc = p.charAt(j - 1);

                if (pc == sc || pc == '.') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (pc == '*') {
                    // Case 1: Count elements before '*' as 0 repetitions
                    dp[i][j] = dp[i][j - 2];

                    // Case 2: Count elements before '*' as 1 or more repetitions
                    char prePc = p.charAt(j - 2);
                    if (prePc == sc || prePc == '.') {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                }
            }
        }

        return dp[m][n];
    }

    // Old Code: incorrect logic and approach
    // Partially correct :  248 out of 354 test cases passed; and 106 test cases failed.
    public static boolean isMatchFound(String s, String p) {

        char[] sarr = s.toCharArray();
        char[] parr = p.toCharArray();

        int slen = sarr.length;
        int plen = parr.length;

        if(slen == plen){
            if(s.equals(p))
                return true;

            if(slen == 2){
                if(parr[0] == '*' || parr[0] == '.'){
                    if(parr[1] == '*' || parr[1] == '.')
                        return true;
                    else
                        return sarr[1] == parr[1];
                }
                else{
                    if(sarr[0] == parr[0])
                        return sarr[1] == parr[1] || parr[1] == '*' || parr[1] == '.';
                    else
                        return false;
                }
            } else {
                for(int i = 0; i < slen; i++){
                    if(parr[i] == '.' || parr[i] == '*')
                        parr[i] = sarr[i];
                    else if(parr[i] != sarr[i])
                        return false;
                    else
                        continue;
                }
                return true;
            }
        } else {
            if(slen < plen)
                return false;
            else{
                StringBuilder psb = new StringBuilder();

                int i = 0; // iterates over sarr
                int j = 0; // iterates over parr
                while(j < plen){
                    if(sarr[i] != parr[j]){
                        if(parr[j] == '.' || parr[j] == '*'){
                            psb.append(sarr[i]);
                            while(i < slen && parr[j] == '*'){
                                psb.append(sarr[i]);
                                i++;
                            }
                            return true;
                        }else
                            return false;
                    }else
                        psb.append(sarr[i]);
                    j++;
                    i++;
                }
                return psb.toString().equals(s);
            }
        }
    }

    // Why the above Approach Fails (The Conceptual Bugs)

    /*
    LeetCode tracks test cases sequentially. When it says "248 / 354 test cases passed,"
     it doesn't mean you failed only 6 test cases.
     It means your code crashed or failed on the 249th testcase, and LeetCode completely
     stopped running the remaining 106 cases.

The reason for this is that your current approach treats regular expression matching
like a single-pass, linear pointer problem (using if-else blocks and basic loops).

However, regular expression matching is inherently a backtracking or dynamic programming problem.

Let's break down exactly why a linear approach cannot work for this problem,
where your specific bugs are, and how to pivot to a successful solution.

Why the Current Approach Fails (The Conceptual Bugs)
The core issue is that your code tries to make a permanent decision the moment
it sees a character or a *. In regex, * can match zero or more characters,
meaning the code often needs to "look ahead" or try multiple paths.

1. The slen < plen Fallacy
Your code assumes that if the pattern is longer than the string (slen < plen),
it must return false:

Java
if(slen < plen) return false;
Why it fails: A pattern can be much longer than the string
if it contains multiple * constructs acting as "zero" matches.

Example: s = "a", p = "ab*c*d*". Here, slen = 1 and plen = 7.
The pattern actually matches because b*, c*, and d* can all shrink to zero characters.
Your code will wrongly return false.

2. The * Lookahead Blindspot
Your code processes characters sequentially (j++, i++).
But in regex, a * completely changes the meaning of the preceding character.
You cannot evaluate parr[j] without knowing if parr[j+1] is a *.

Example: s = "a", p = "ab*". When your code looks at s[0] ('a') and p[0] ('a'),
it matches them and moves on. Then it encounters b and fails.
In reality, b* should disappear, and the string should match.

3. Missing Branching (The Backtracking Problem)
When you see .* or a*, you don't know how many characters it should swallow.

Example: s = "aab", p = "c*a*b".

Does c* match 0, 1, or 2 characters? (It must match 0).

Does a* match 1 or 2 a's? (It must match 2).
A linear while loop cannot try one option,
 realize it failed later down the line, and "undo" its choice to try another option.
    * */

    public static void main(String[] args) {

        String s = "a";
        String p = "ab*c*d*";
        boolean result = isMatch(s, p);

        System.out.println(result);
    }
}
