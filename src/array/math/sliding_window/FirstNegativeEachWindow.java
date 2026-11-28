package array.math.sliding_window;

// First negative in every window of size k

/*
Given an array arr[]  and a positive integer k,
find the first negative integer for each and every window(contiguous subarray) of size k.

Note: If a window does not contain a negative integer, then return 0 for that window.

Examples:

Input: arr[] = [-8, 2, 3, -6, 10] , k = 2
Output: [-8, 0, -6, -6]
Explanation:
Window [-8, 2] First negative integer is -8.
Window [2, 3] No negative integers, output is 0.
Window [3, -6] First negative integer is -6.
Window [-6, 10] First negative integer is -6.

Input: arr[] = [12, -1, -7, 8, -15, 30, 16, 28] , k = 3
Output: [-1, -1, -7, -15, -15, 0]
Explanation:
Window [12, -1, -7] First negative integer is -1.
Window [-1, -7, 8] First negative integer is -1.
Window [-7, 8, -15] First negative integer is -7.
Window [8, -15, 30] First negative integer is -15.
Window [-15, 30, 16] First negative integer is -15.
Window [30, 16, 28] No negative integers, output is 0.

Input: arr[] = [12, 1, 3, 5] , k = 3
Output: [0, 0]
Explanation:
Window [12, 1, 3] No negative integers, output is 0.
Window [1, 3, 5] No negative integers, output is 0.
*/

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FirstNegativeEachWindow {

    // Approach 1: Queue keeps track of negative indexes.

    static List<Integer> firstNegInt(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        Queue<Integer> negativeIndices = new LinkedList<>();
        int n = arr.length;

        int left = 0;

        // 'right' represents the end of the current sliding window
        for (int right = 0; right < n; right++) {
            // 1. If the current element is negative, track its index
            if (arr[right] < 0) {
                negativeIndices.add(right);
            }

            // 2. Once we hit the minimum window size 'k'
            if (right - left + 1 == k) {

                // Remove indices that are out of the current window's bounds
                while (!negativeIndices.isEmpty() && negativeIndices.peek() < left) {
                    negativeIndices.poll();
                }

                // If queue is not empty, the front element is the first negative in this window
                if (!negativeIndices.isEmpty()) {
                    result.add(arr[negativeIndices.peek()]);
                } else {
                    result.add(0); // No negative element in this window
                }

                // Slide the window forward from the left
                left++;
            }
        }

        return result;
    }

    // Efficient Approach
    static List<Integer> firstNegIntOptimized(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        int n = arr.length;
        int firstNegativeIdx = 0;

        for (int i = 0; i <= n - k; i++) {
            // Ensure our pointer doesn't lag behind the start of the current window
            if (firstNegativeIdx < i) {
                firstNegativeIdx = i;
            }

            // Find the first negative element within or beyond the current window
            while (firstNegativeIdx < n && arr[firstNegativeIdx] >= 0) {
                firstNegativeIdx++;
            }

            // Check if the found negative element falls inside the current window
            if (firstNegativeIdx < i + k) {
                result.add(arr[firstNegativeIdx]);
            } else {
                result.add(0);
            }
        }
        return result;
    }

    public static void main(String[] args) {

        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        List<Integer> result = firstNegInt(arr, k);

        System.out.println("\nFirst negative in every window of size k :\n");

        for(int x: result){
            System.out.print(x+" ");
        }

        int[] arr2 = {-8, 2, 3, -6, 10};
        k = 2;

        List<Integer> result2 = firstNegIntOptimized(arr2, k);

        System.out.println("\nFirst negative in every window of size k :\n");

        for(int y: result2){
            System.out.print(y+" ");
        }
    }
}
