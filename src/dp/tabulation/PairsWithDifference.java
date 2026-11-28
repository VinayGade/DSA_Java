package dp.tabulation;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// Pairs with certain difference

/*

Given an array of integers and a number k,
the task is the find maximum pair sum with the following conditions on the pairs.

Pair difference should be less than k.
Pairs should be disjoint.

For example if (x, y) is a result pair,
then neither x nor y should appear in any other result pair.
Sum of p pairs means sum of 2p elements in the result.
If no valid pairs can be formed, return 0.

Input: arr[] = [3, 5, 10, 15, 17, 12, 9], K = 4
Output: 62
Explanation :
The valid disjoint pairs with difference less than K are:
(3, 5), (10, 12), (15, 17)
The maximum sum obtained from these pairs is:
3 + 5 + 10 + 12 + 15 + 17 = 62
An alternative pairing could be:
(3, 5), (9, 12), (15, 17)
However, this combination results in a smaller total sum, so it is not optimal.

Input: arr[] = [5, 15, 10, 300], k = 12
Output: 25
Explanation:
The valid disjoint pairs with difference less than k are:
(5, 10)
The maximum sum obtained from these pairs is:
5 + 10 = 15
An alternative pairing could be:
(10, 15)
However, this combination results in a larger total sum:
10 + 15 = 25. So this pairing is optimal.
* */

public class PairsWithDifference {

    // Incorrect approach

    public int sumDiffPairs(int[] arr, int k) {

        Arrays.sort(arr);

        int sum = 0;

        int n = arr.length;

        Map<Integer, Integer> disjointPairs = new HashMap<>();

        boolean[] visited = new boolean[n];

        int i = 0;
        int j = 1;

        while(j < n){
            int diff = arr[j] - arr[i];

            if(!visited[i] && !visited[j]){
                if(diff < k){
                    disjointPairs.put(arr[i], arr[j]);
                }
            }
            visited[i] = true;
            visited[j] = true;
        }

        for(Map.Entry<Integer, Integer> pair: disjointPairs.entrySet()){
            sum = sum + pair.getKey() + pair.getValue();
        }

        return sum;
    }

    // Correct Approach : Dynamic Programming : Efficient
    public static int sumWithDifferentPairs(int[] arr, int k) {

        int n = arr.length;

        if (n < 2)
            return 0;

        Arrays.sort(arr);

        int[] dp = new int[n];
        dp[0] = 0;
        for (int i = 1; i < n; i++) {
            dp[i] = dp[i - 1];
            if (arr[i] - arr[i - 1] < k) {
                int pairSum = arr[i] + arr[i - 1];
                if (i >= 2)
                    pairSum += dp[i - 2];

                dp[i] = Math.max(dp[i], pairSum);
            }
        }
        return dp[n - 1];
    }

    // The Precise Approach : Space Optimization : Most Efficient

    public int sumOfDifferentPairs(int[] arr, int k) {

        Arrays.sort(arr);

        int n = arr.length;

        if (n < 2) {
            return 0;
        }

        int prev2 = 0; // dp[i-2]
        int prev1 = 0; // dp[i-1]

        for (int i = 1; i < n; i++) {

            int curr = prev1;

            if (arr[i] - arr[i - 1] < k) {
                curr = Math.max(curr,
                        prev2 + arr[i] + arr[i - 1]);
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

        /*
Complexity
Sorting: O(n log n)
DP: O(n)
Space:
DP array version: O(n)
Optimized version: O(1)
    * */

    public static void main(String[] args) {

        int[] arr = {3, 5, 10, 15, 17, 12, 9};

        int k = 4;

        int sum = sumWithDifferentPairs(arr, k);

        System.out.println(sum);
    }
}
