package search.practice;

//  Find how many times the array have been rotated

/*

You are given an array of integers nums . |nums| = n
 which was originally sorted in ascending order with unique elements.
 The array has been rotated to the right by an unknown number of steps
  (ranging from 0 to n - 1).

   find how many times the array has been rotated.

 input:
 3
7
7 9 12 15 2 4 5
6
10 20 30 5 7 8
5
1 2 3 4 5

output:
4
3
0

For the first test case the original sorted array is [2, 4, 5, 7, 9, 12, 15]
It has been rotated 4 times to the right.
* */

public class RotationCount {

    // binary search

    static int countRotations(int[] nums) {

        int left = 0;
        int right = nums.length - 1;
        int n = nums.length;

        while (left <= right) {
            // If the subarray is already sorted
            if (nums[left] <= nums[right]) {
                return left;
            }

            int mid = left + (right - left) / 2;
            int next = (mid + 1) % n;
            int prev = (mid - 1 + n) % n;

            // Check if mid is the smallest element
            if (nums[mid] <= nums[next] && nums[mid] <= nums[prev]) {
                return mid;
            }

            // Decide which half to search next
            if (nums[mid] >= nums[left]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return 0;  // If array is not rotated
    }

    // linear search
    public static int countRotationsII(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return i + 1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {

        int[] arr = {7, 9, 12, 15, 2, 4, 5};
        int count = countRotations(arr);
        System.out.print(count);
    }
}
