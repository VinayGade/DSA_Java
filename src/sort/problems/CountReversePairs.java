package sort.problems;

import java.util.Scanner;

/*
CodeChef:
practice/arrays:

Count Reverse Pairs

You are given an integer array nums.
Your task is to count the number of reverse pairs in the array.
A reverse pair is defined as a pair of indices (i, j) such that

0 <= i < j < nums.length
nums[i] > 2 * nums[j]

input:
2
5
5 1 2 1 4
5
6 1 7 3 1

output:
3
5

Explanation:

test case 1:

nums[0] = 5, nums[1] = 1 and 5 > 2 * 1
nums[0] = 5, nums[2] = 2 and 5 > 2 * 2
nums[0] = 5, nums[3] = 1 and 5 > 2 * 1

* */

public class CountReversePairs {

    public static int merge(int[] nums, int low, int mid, int high) {
        int count = 0;
        int j = mid + 1;

        // Count reverse pairs
        for (int i = low; i <= mid; i++) {
            while (j <= high && (long) nums[i] > 2L * nums[j]) {
                j++;
            }
            count += (j - (mid + 1));
        }

        // Merge step
        int n1 = mid - low + 1;
        int n2 = high - mid;

        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++)
            left[i] = nums[low + i];

        for (int i = 0; i < n2; i++)
            right[i] = nums[mid + 1 + i];

        int i = 0, k = low, l = 0;

        while (i < n1 && l < n2) {
            if (left[i] <= right[l]) {
                nums[k++] = left[i++];
            } else {
                nums[k++] = right[l++];
            }
        }

        while (i < n1)
            nums[k++] = left[i++];

        while (l < n2)
            nums[k++] = right[l++];

        return count;
    }

    public static int mergeSort(int[] nums, int low, int high) {
        if (low >= high)
            return 0;

        int mid = low + (high - low) / 2;
        int count = 0;

        count += mergeSort(nums, low, mid);
        count += mergeSort(nums, mid + 1, high);
        count += merge(nums, low, mid, high);

        return count;
    }

    public static int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0){

            int n = scanner.nextInt();
            int[] nums = new int[n];

            for(int i=0; i<n; i++){
                nums[i] = scanner.nextInt();
            }

            int pairs = reversePairs(nums);

            System.out.println(pairs);
        }
    }
}
