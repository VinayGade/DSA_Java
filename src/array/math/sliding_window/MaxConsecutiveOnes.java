package array.math.sliding_window;

// LC 485. Max Consecutive Ones

/*
Given a binary array nums, return the maximum number of consecutive 1's in the array.

Input: nums = [1,1,0,1,1,1]
Output: 3

Input: nums = [1,0,1,1,0,1]
Output: 2
* */

public class MaxConsecutiveOnes {

    // Sliding Window

    public static int findMaxConsecutiveOnes(int[] arr) {

        int n = arr.length;

        int left = 0;
        int right = 0;
        int window = 0;
        int streak = -1;

        while(right < n){

            // increase size of window from right
            window += arr[right];

            // while condition doesn't met decrease window size
            while((right - left + 1) != window){
                window -= arr[left];

                // elements in the window can be removed from left
                left++;
            }

            // compute max streak
            streak = Math.max(streak, (right - left + 1));

            right++;
        }
        return streak;
    }

    //efficient approach

    public static int findMaximumConsecutiveOnes(int[] arr) {

        int n = arr.length;

        int maxStreak = 0;
        int streak = 0;

        for (int i = 0; i < n; i++) {

            if(arr[i] == 1){
                streak++;
                maxStreak = Math.max(maxStreak, streak);
            }
            else{
                streak = 0;
            }
        }
        return maxStreak;
    }

    // 2 - pointers + Sliding Window

    public int findMaxConsecutive1s(int[] nums) {
        int left = 0, right = 0;
        int ans = 0;

        while (right < nums.length) {
            if (nums[right] == 0) {
                // Sequence of 1s broken, calculate length
                ans = Math.max(ans, right - left);

                // Skip all consecutive 0s
                while (right < nums.length && nums[right] == 0) {
                    right++;
                }
                // Start next streak from current right
                left = right;
            } else {
                right++;
            }
        }
        // Catch the last sequence if the array ends with 1s
        return Math.max(ans, right - left);
    }

    public static void main(String[] args) {

        //int[] arr= {1,0,1,1,0,1};

        int[] arr= {1,1,0,1,1,1};

        int streak = findMaxConsecutiveOnes(arr);

        System.out.print(streak);

        /*
        7
        1 1 1 0 0 1 1
        * */

        int[] arr2 = {1, 1, 1, 0, 0, 1, 1};

        int maxStreak = findMaximumConsecutiveOnes(arr2);

        System.out.println("\n"+maxStreak);
    }
}
