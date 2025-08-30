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
}
