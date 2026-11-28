package array.math.sliding_window;

// Maximize Number of 1

/*
Given a binary array arr[] containing only 0s and 1s and an integer k,
 you are allowed to flip at most k 0s to 1s.

Find the maximum number of consecutive 1's that can be obtained
in the array after performing the operation at most k times.

Input: arr[] = [1, 0, 0, 1, 0, 1, 0, 1], k = 2
Output: 5
Explanation: By flipping the zeroes at indices 4 and 6,
 we get the longest subarray from index 3 to 7 containing all 1’s.

Input: arr[] = [1, 0, 1], k = 1
Output: 3
Explanation: By flipping the zero at index 1,
 we get the longest subarray from index 0 to 2 containing all 1’s.
* */

public class Maximize1 {

    static int maxOnes(int[] arr, int k) {
        // sliding window
        int n = arr.length;
        int maxLength = 0;
        int left = 0;
        int zeroCount = 0;
        for(int right=0; right < n; right++){
            if(arr[right] == 0){  // count 0
                zeroCount++;
            }
            while(zeroCount > k){ // shift right
                if(arr[left] == 0){
                    zeroCount--;
                }
                left++;
            }
            maxLength = Math.max(maxLength, (right - left + 1));
        }
        return maxLength;
    }

    public static void main(String[] args) {

        int[] arr = {1, 0, 0, 1, 0, 1, 0, 1};
        int k = 2;

        int max = maxOnes(arr, k);

        System.out.print("Maximum window length = "+max);
    }
}
