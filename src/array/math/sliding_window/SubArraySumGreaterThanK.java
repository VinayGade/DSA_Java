package array.math.sliding_window;

//  Smallest subarray with sum greater than x
/*
Given a number x and an array of integers arr,
find the smallest subarray with sum strictly greater than the given value.
If such a subarray do not exist return 0 in that case.

Examples:

Input: x = 51, arr[] = [1, 4, 45, 6, 0, 19]
Output: 3
Explanation: Minimum length subarray is [4, 45, 6]

Input: x = 100, arr[] = [1, 10, 5, 2, 7]
Output: 0
Explanation: No subarray exist
* */

public class SubArraySumGreaterThanK {

    public static int smallestSubWithSum(int x, int[] arr) {

        int minLength = Integer.MAX_VALUE;
        int n = arr.length;

        int sum = 0;

        int left = 0;
        int right = 0;

        // Expand the window using the right pointer
        while(right < n){

            sum += arr[right];

            // Shrink the window from the left as long as the sum is strictly greater than x
            while(sum > x){
                minLength = Math.min(minLength, (right - left + 1));

                // Subtract the element leaving the window and move left pointer
                sum -= arr[left];
                left++;
            }
            right++;
        }

        // If minLength was never updated, it means no valid subarray was found
        return (minLength == Integer.MAX_VALUE) ? 0 : minLength;
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 45, 6, 0, 19};

        int x = 51;

        int minLength = smallestSubWithSum(x, arr);

        System.out.println(minLength);
    }
}
