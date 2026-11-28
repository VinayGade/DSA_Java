package array.math.sliding_window;

// Maximum sum of subarray of size k
/*
arr = {-2, -5, 6, 4, 3, 8, -1, 0, -9}
k = 4

maxSum = 21
*/

public class MaxSubarrSum {

    static int findMaximumSumSubArr(int[] arr, int k){

        int n = arr.length;

        int sum = 0;

        //sum of first k elements
        for(int i = 0; i<k; i++){

            sum += arr[i];
        }

        int maxSum = sum;

        int left = 0;
        int right = k - 1;

        while(right < (n-1)){

            sum = sum - arr[left];  // remove first element of previous window

            //shift window 1 position right
            left++;
            right++;
            sum = sum + arr[right];

            if(sum > maxSum){
                maxSum = sum;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {-2, -5, 6, 4, 3, 8, -1, 0, -9};
        int k = 4;

        int maxSum = findMaximumSumSubArr(arr, k);

        System.out.println(maxSum);
    }

    public int maxSubarraySum(int[] arr, int k) {

        int n = arr.length;

        if(k == 1){
            return findMax(arr);
        }

        int sum = 0;

        // sliding windoow
        int j=0;
        int i=0;
        while(i<k){
            sum += arr[i];    // calculate sum of first k elements
            i++;
        }

        int maxSum = sum;

        i=k-1;
        while(i< (n-1)){

            sum -= arr[j];

            // shift window to right side
            i++;
            j++;

            sum += arr[i];

            if(sum > maxSum){
                maxSum = sum;
            }
        }

        return maxSum;
    }

    int findMax(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int x: arr){
            max = Math.max(x, max);
        }
        return max;
    }
}
