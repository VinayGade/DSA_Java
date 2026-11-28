package dp.tabulation;

// Perfect Sum Problem

// pattern:  0/1 Knapsack / Subset Sum problem ... 1D - DP

/*
Given an array arr of non-negative integers and an integer target,
the task is to count all subsets of the array whose sum is equal to the given target.

Input: arr[] = [5, 2, 3, 10, 6, 8], target = 10
Output: 3
Explanation: The subsets {5, 2, 3}, {2, 8}, and {10} sum up to the target 10.

Input: arr[] = [2, 5, 1, 4, 3], target = 10
Output: 3
Explanation: The subsets {2, 1, 4, 3}, {5, 1, 4}, and {2, 5, 3} sum up to the target 10.

Input: arr[] = [5, 7, 8], target = 3
Output: 0
Explanation: There are no subsets of the array that sum up to the target 3.

Input: arr[] = [35, 2, 8, 22], target = 0
Output: 1
Explanation: The empty subset is the only subset with a sum of 0.
* */
public class PerfectSum {

    // Function to calculate the number of subsets with a given sum
    public static int perfectSum(int[] arr, int target) {

        // dp[j] will store the number of subsets that add up to sum j
        int[] dp = new int[target + 1];

        // Base case: There is exactly 1 way to form a sum of 0 (using the empty subset)
        dp[0] = 1;

        // Process each number in the input array one by one
        for (int num : arr) {
            // Traverse backwards from target down to num
            // This prevents using the current element multiple times for the same subset
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] + dp[j - num];
            }
        }

        // Return total subsets that sum up to our target
        return dp[target];

    }

    public static void main(String[] args) {

        int [] arr = {2, 5, 1, 4, 3};
        int target = 10;

        int count = perfectSum(arr, target);

        System.out.println(count);
    }
}
