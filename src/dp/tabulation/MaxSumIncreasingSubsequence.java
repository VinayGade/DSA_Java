package dp.tabulation;

/*
Max Sum Increasing Subsequence

Given an array of positive integers arr[], find the maximum sum of a subsequence such that
the elements of the subsequence form a strictly increasing sequence.

In other words, among all strictly increasing subsequences of the array,
return the one with the largest possible sum.

Input: arr[] = [1, 101, 2, 3, 100]
Output: 106
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 3, 100].
* */

public class MaxSumIncreasingSubsequence {

    public int maxSumIS(int[] arr) {

        int n = arr.length;

        if(n == 0)
            return 0;

        // dp[i] = max sum of an increasing subsequence ending at i
        //(must include arr[i])

        int[] dp = new int[n];

        int maxSum = 0;

        // initialize dp with the element itself (subsequence of length 1)
        for (int i = 0; i < n; i++) {
            dp[i] = arr[i];
        }

        for(int i = 0; i < n; i++){
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    int candidate = dp[j] + arr[i];
                    if (candidate > dp[i]) dp[i] = candidate;
                }
            }
            if (dp[i] > maxSum)
                maxSum = dp[i];
        }

        return maxSum;
    }
}
