package dp.tabulation;

/*
Longest Common Increasing Subsequence

Given two arrays, a[] and b[],
find the length of the longest common increasing subsequence(LCIS).

Note:  LCIS refers to a subsequence that is present in both arrays and strictly increases.

Input: a[] = [3, 4, 9, 1], b[] = [5, 3, 8, 9, 10, 2, 1]
Output: 2
Explanation: The longest increasing subsequence that is common is [3, 9]
and its length is 2.

Input: a[] = [1, 1, 4, 3], b[] = [1, 1, 3, 4]
Output: 2
Explanation: There are two common subsequences [1, 4] and [1, 3] both of length 2.
* */

public class LCIS {

    public static int LCIS(int[] a, int[] b) {

        int n = a.length, m = b.length;
        int[] dp = new int[m];
        for (int i = 0; i < n; i++) {
            int currentMax = 0;
            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) {
                    dp[j] = currentMax + 1;
                }
                else if (b[j] < a[i]) {
                    currentMax = Math.max(currentMax, dp[j]);
                }
            }
        }
        int ans = 0;
        for (int v : dp)
            ans = Math.max(ans, v);
        return ans;

    }

    public static void main(String[] args) {

        int[] a = {3, 4, 9, 1};
        int[] b = {5, 3, 8, 9, 10, 2, 1};

        int length = LCIS(a,b);
        System.out.print(length);
    }
}
