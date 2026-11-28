package hashing;

// 2475. Number of Unequal Triplets in Array

/*
You are given a 0-indexed array of positive integers nums.
Find the number of triplets (i, j, k) that meet the following conditions:

0 <= i < j < k < nums.length

nums[i], nums[j], and nums[k] are pairwise distinct.
In other words, nums[i] != nums[j], nums[i] != nums[k], and nums[j] != nums[k].

Return the number of triplets that meet the conditions.

Example 1:

Input: nums = [4,4,2,4,3]Output: 3Explanation: The following triplets meet the conditions:

- (0, 2, 4) because 4 != 2 != 3

- (1, 2, 4) because 4 != 2 != 3

- (2, 3, 4) because 2 != 4 != 3

Since there are 3 triplets, we return 3.

Note that (2, 0, 4) is not a valid triplet because 2 > 0.

Example 2:

Input: nums = [1,1,1,1,1]
Output: 0
Explanation: No triplets meet the conditions so we return 0.

Constraints:

3 <= nums.length <= 100
1 <= nums[i] <= 1000.

examples:

array = {3,4,1,2}

triplets = {

{3, 4, 1},

{3, 4, 2},

{3, 1, 2},

{4, 1, 2}

}



array = {1, 2, 3, 4, 5}

triplets = {
{1, 2, 3},
{1, 2, 4},
{1, 2, 5},
{1, 3, 4},
{1, 3, 5},
{1, 4, 5},
{2, 3, 4},
{2, 3, 5},
{2, 4, 5},
{3, 4, 5}
}

10 triplets

array = {1,3,1,2,4}

triplets = {

{1, 3, 2},
{1, 3, 4},
{1, 2, 4},
{3, 2, 4},
{3, 1, 4},
{3, 1, 2},
{1, 2, 4}

}
* */

public class UnequalTripletsCount {

    public int unequalTriplets_BruteForce(int[] nums) {
        int count = 0;
        int n = nums.length;

        // Iterate through all possible triplets (i, j, k) such that 0 <= i < j < k < n
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Optimization: if nums[i] == nums[j], they are not distinct
                if (nums[i] == nums[j]) {
                    continue;
                }
                for (int k = j + 1; k < n; k++) {
                    // Check if nums[k] is distinct from both nums[i] and nums[j]
                    if (nums[j] != nums[k] && nums[i] != nums[k]) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static int unequalTriplets(int[] nums) {
        // Count frequencies of each number
        java.util.Map<Integer, Integer> countMap = new java.util.HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        int triplets = 0;
        int leftCount = 0;
        int totalCount = nums.length;

        // For each distinct group, left * current * right gives valid triplets
        for (int count : countMap.values()) {
            int rightCount = totalCount - leftCount - count;
            triplets += leftCount * count * rightCount;
            leftCount += count;
        }

        return triplets;
    }

    public static void main(String[] args) {
        int[] arr = {4,4,2,4,3};
        int count = unequalTriplets(arr);
        System.out.println(count);
    }
}
