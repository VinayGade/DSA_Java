package search.practice;

/*
LeetCode 34. Find First and Last Position of Element in Sorted Array

Given an array of integers nums sorted in non-decreasing order,
find the starting and ending position of a given target value.

If target is not found in the array, return [-1, -1].

You must write an algorithm with O(log n) runtime complexity.

Example 1:

Input: nums = [5,7,7,8,8,10], target = 8
Output: [3,4]

Example 2:

Input: nums = [5,7,7,8,8,10], target = 6
Output: [-1,-1]

Example 3:

Input: nums = [], target = 0
Output: [-1,-1]
* */

public class FirstLastPosition {

    // easy and efficient

    public int[] findFirstLast(int[] arr, int target) {

        int[] result = new int[2];

        result[0] = findFirst(arr, target);
        result[1] = findLast(arr, target);

        return result;
    }

    private int findFirst(int[] arr, int target) {

        int n = arr.length;
        int index = -1;
        int left = 0;
        int right = n-1;
        while(left <= right){
            int mid = (right + left) / 2;
            if(arr[mid] >= target){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
            if(arr[mid] == target)
                index = mid;
        }
        return index;
    }

    private int findLast(int[] arr, int target) {
        int n = arr.length;
        int index = -1;
        int left = 0;
        int right = n-1;
        while(left <= right){
            int mid = (right + left) / 2;
            if(arr[mid] <= target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
            if(arr[mid] == target)
                index = mid;
        }
        return index;
    }

    // optimised
    public static int[] searchRange(int[] nums, int target) {
        int[] result = {-1, -1};
        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);
        result[0] = left;
        result[1] = right;
        return result;
    }

    private static int binarySearch(int[] nums, int target, boolean isSearchingLeft) {
        int left = 0;
        int right = nums.length - 1;
        int idx = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                idx = mid;
                if (isSearchingLeft) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        int [] arr = {5,7,7,8,8,10};
        int target = 8;
        int [] positions = searchRange(arr, target);
        for (int x: positions)
            System.out.print(x+" ");
    }
}
