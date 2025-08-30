package array.math.sliding_window;

// LC 643. Maximum Average Subarray I

/*
You are given an integer array nums consisting of n elements, and an integer k.
Find a contiguous subarray whose length is equal to k that has the maximum average value

Example 1:

Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75

Example 2:

Input: nums = [5], k = 1
Output: 5.00000
* */

public class MaxSubarrAvg {

    static double findMaxAverage(int[] arr, int k) {

        int n = arr.length;

        if(n == 1 && k==1) {
            return (double) arr[0];
        }

        int sum = 0;

        //sum of first k elements
        for(int i = 0; i<k; i++){

            sum += arr[i];
        }

        double avg = (double) sum / k;

        int maxSum = sum;
        double maxAvg = avg;

        int left = 0;
        int right = k - 1;

        while(right < (n-1)){

            sum = sum - arr[left];  // remove first element of previous window

            //shift window 1 position right
            left++;
            right++;
            sum = sum + arr[right];
            avg = (double) sum / k;
            if(sum > maxSum && avg > maxAvg){
                maxSum = sum;
                maxAvg = avg;
            }
        }
        return maxAvg;
    }

    public static void main(String[] args) {
        int [] nums = {1,12,-5,-6,50,3};
        int k = 4;
        double maxAvg = findMaxAverage(nums, k);
        System.out.println(maxAvg);
    }
}
