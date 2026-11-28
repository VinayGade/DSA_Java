package search.practice;

// LeetCode 81 Search in Rotated Sorted Array II

/*

There is an integer array nums sorted in non-decreasing order (not necessarily with distinct values).

Before being passed to your function, nums is rotated at an unknown pivot index k
(0 <= k < nums.length) such that the resulting array is
[nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]] (0-indexed).

 For example, [0,1,2,4,4,4,5,6,6,7] might be rotated at pivot index 5 and become [4,5,6,6,7,0,1,2,4,4].

 Given the array nums after the rotation and an integer target,
 return true if target is in nums, or false if it is not in nums.

 You must decrease the overall operation steps as much as possible.

 Example 1:

Input: nums = [2,5,6,0,0,1,2], target = 0
Output: true

Example 2:

Input: nums = [2,5,6,0,0,1,2], target = 3
Output: false

Constraints:

1 <= nums.length <= 5000
-104 <= nums[i] <= 104
nums is guaranteed to be rotated at some pivot.
-104 <= target <= 104


* */
public class RotatedArraySearchII {


    // Partially correct code : few test cases failed ... handling duplicates
    static boolean search(int[] arr, int target) {

        int left = 0;
        int right = arr.length-1;

        while(left <= right){
            int mid = (left + right) / 2;

            if(arr[mid] == target){
                return true;
            }

            if(arr[left] <= arr[mid]){
                if(arr[left] <= target && target < arr[mid]){
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }

            }else if(arr[left] > arr[mid]){
                if(arr[mid] < target && target <= arr[right]){
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }
            }else{
                left++;
            }
        }
        return false;
    }

    // corrected code ...fixed duplicates handling

    static boolean binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return true;
            }

            // Handle duplicates: shrink both sides
            if (arr[left] == arr[mid] && arr[mid] == arr[right]) {
                left++;
                right--;
                continue;
            }

            // Left half sorted
            if (arr[left] <= arr[mid]) {
                if (arr[left] <= target && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }

            } else {
                // Right half sorted
                if (arr[mid] < target && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int[] arr = {2,5,6,0,0,1,2};

        int target = 1;

        boolean found = binarySearch(arr, target);

        System.out.print(found);

    }
}
