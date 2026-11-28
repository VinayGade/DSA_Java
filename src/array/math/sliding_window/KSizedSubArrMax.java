package array.math.sliding_window;

import java.util.*;

// LeetCode 239. Sliding Window Maximum

/*
You are given an array of integers nums, there is a sliding window of size k
which is moving from the very left of the array to the very right.
You can only see the k numbers in the window.
Each time the sliding window moves right by one position.

Return the max sliding window.

Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]

Input: nums = [1], k = 1
Output: [1]

* */

public class KSizedSubArrMax {

    public static ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {

        int n = arr.length;

        ArrayList<Integer> result = new ArrayList<>();

        int max = arr[0];

        // sliding window
        for(int i=1; i<k; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        result.add(max);

        int left = 0;
        int right = k-1;

        while(right < (n-1)){
            left++;
            right++;
            // If outgoing element was max, recompute max
            if (arr[left - 1] == max) {
                max = arr[left];
                for (int i = left + 1; i <= right; i++) {
                    max = Math.max(max, arr[i]);
                }
            } else {
                max = Math.max(max, arr[right]);
            }
            result.add(max);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr ={1, 2, 3, 1, 4, 5, 2, 3, 6};
        int k = 3;

        ArrayList<Integer> result = maxOfSubarrays(arr, k);

        for(int x: result){
            System.out.print(x+" ");
        }
    }

    // Best approach
    public ArrayList<Integer> maximumOfSubarrays(int[] arr, int k) {

        ArrayList<Integer> result = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {

            // Remove indices outside window
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from back
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // Add max once window is formed
            if (i >= k - 1) {
                result.add(arr[dq.peekFirst()]);
            }
        }

        return result;
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        int len = nums.length;
        int[] result = new int[len - k + 1];
        if(nums.length == 0) return new int[0];
        Queue<Integer> queue = new PriorityQueue<Integer>(new Comparator<Integer>(){
            @Override
            public int compare(Integer i1, Integer i2){
                return Integer.compare(i2, i1);
            }
        });

        for(int i = 0; i < k; i ++){
            queue.add(nums[i]);
        }
        result[0] = queue.peek();
        for(int i = k; i < len; i ++){
            queue.remove(nums[i - k]);
            queue.add(nums[i]);
            result[i - k + 1] = queue.peek();
        }

        return result;
    }
}
