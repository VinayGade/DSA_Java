package search.practice;

// LeetCode 540. Single Element in a Sorted Array

/*
You are given a sorted array consisting of only integers where every element appears exactly twice,
except for one element which appears exactly once.

Return the single element that appears only once.

Your solution must run in O(log n) time and O(1) space.

Example 1:

Input: nums = [1,1,2,3,3,4,4,8,8]
Output: 2
Example 2:

Input: nums = [3,3,7,7,10,11,11]
Output: 10

Constraints:

1 <= nums.length <= 10^5
0 <= nums[i] <= 10^5

* */
public class SingleElementSortedArr {

    public static int singleNonDuplicate(int[] arr) {

        int n = arr.length;

        if(n==1){
            return arr[0];
        }
        // edge cases
        else if(arr[0] < arr[1]){
            return arr[0];
        }else if(arr[n-1] > arr[n-2]){
            return arr[n-1];
        }
        else{
            // jump search

            // since every element appears twice,
            // step = 2

            int single = -1;
            int step = 2;
            int i = 2;
            while(i < n){
                int key = arr[i];
                if(key != arr[i-1] && key != arr[i+1] ){
                    single = key;
                    break;
                }
                i+=step;
            }
            return single;
        }
    }

    // Approach 2: Binary Search
    public static int singleNotDuplicate(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (mid % 2 == 1) {
                mid--;
            }
            if (nums[mid] != nums[mid + 1]) {
                right = mid;
            } else {
                left = mid + 2;
            }
        }
        return nums[left];
    }

    public static void main(String[] args) {

        int[] arr = {1,1,2,3,3,4,4,8,8};
        int single = singleNotDuplicate(arr);
        System.out.println(single);
    }
}
