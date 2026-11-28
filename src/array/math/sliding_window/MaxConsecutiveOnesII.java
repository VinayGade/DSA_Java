package array.math.sliding_window;

// LeetCode 487. Max Consecutive Ones II

/*
You are given a binary array nums that contains only 0s and 1s.
You need to find the maximum number of consecutive 1s
that you can get if you are allowed to flip at most one 0 to 1.

For example, if you have the array [1, 0, 1, 1, 0],
you can flip the first 0 to get [1, 1, 1, 1, 0],
 which gives you 4 consecutive 1s.
 Or you could flip the last 0 to get [1, 0, 1, 1, 1],
  which gives you 3 consecutive 1s. The maximum would be 4.

  The key constraint is that you can flip at most one 0,
  meaning you can either flip exactly one 0 or flip no 0s at all.
  Your goal is to find the longest possible sequence of
  consecutive 1s after performing this operation optimally.

  input:
  [1, 0, 1, 1, 0]

  output:
  4

  explanation: flip 0 at the 1st position.
  Array = [1, 1, 1, 1, 0]
  hence maximum 4 consecutive 1s.

  flat #6, #11
* */
public class MaxConsecutiveOnesII {

    static int findMaxConsecutiveOnes(int[] arr) {
        int n = arr.length;
        int count0 = 0;
        int left = 0;
        int right = 0;
        int windowSize = 0;
        while(right < n){
            if(arr[right] == 0){
                count0++;
            }
            while(count0 > 1) {
                if(arr[left] == 0)
                    count0--;
                left++;
            }
            windowSize = Math.max(windowSize, right-left+1);
            right++;
        }
        return windowSize;
    }

    static int findMaxConsecutiveOnesII(int[] arr) {
        int n = arr.length;
        int left = 0;
        int right = 0;
        int windowSize = 0;
        int maxWindow = 0;
        while(right < n){
            windowSize += arr[right];
            while(!(windowSize == right - left + 1 || windowSize == right - left)){
                windowSize -= arr[left];
                left++;
            }
            maxWindow = Math.max(maxWindow, right - left + 1);
        }
        return maxWindow;
    }

    // Optimised approach O(N)
    static int findMaxConsecutiveOnesFlipped(int[] arr) {
        int left = 0;
        int count0 = 0;

        for (int right = 0; right < arr.length; right++) {
            if (arr[right] == 0) {
                count0++;
            }

            // Instead of a while loop shrinking the window,
            // just slide 'left' by 1 whenever we exceed our zero limit.
            if (count0 > 1) {
                if (arr[left] == 0) {
                    count0--;
                }
                left++;
            }
        }

        // The max window size ever achieved is simply the distance between right and left
        return arr.length - left;
    }

    // What if the input data stream is too large to fit in memory, or elements arrive continuously?

    static int findMaxConsecutiveOnesStream(int[] arr) {
        int maxLen = 0;
        int left = 0;
        int lastZeroIndex = -1;

        for (int right = 0; right < arr.length; right++) {
            if (arr[right] == 0) {
                left = lastZeroIndex + 1; // move left past the previous zero
                lastZeroIndex = right;    // update last zero seen
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {

        int[] arr = {1, 0, 1, 1, 0};
        int window = findMaxConsecutiveOnesFlipped(arr);
        System.out.print(window);
    }
}
