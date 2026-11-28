package dp.memoization;

// Chef and the Magical Subarray

//LeetCode 152. Maximum Product Subarray

/*
Chef found a magical array of integers in his kitchen.
He believes that somewhere inside this array,
there exists a contiguous sequence of dishes(subarray)
whose product of tastiness values is the highest possible.

Now Chef is curious:
Can you help him find the maximum product among all possible subarrays?

input:
5
-1 -2 -3 4 -2

output:
48

input:
6
0 -1 -2 -3 0 4

output:
6

Input: arr = [2,3,-2,4]
Output: 6

Input: arr = [-2,0,-1]
Output: 0
* */

public class MaximumProductSubArray {

    //intuitive efficient approach: Prefix suffix product

    static int maxProduct(int[] arr) {

        int maximumProduct = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;

        int n = arr.length;

        for(int i=0; i<n; i++){

            if(prefix == 0){
                prefix = 1;
            }

            if(suffix == 0){
                suffix = 1;
            }

            prefix *= arr[i];
            suffix *= arr[n-i-1];

            maximumProduct = Math.max(maximumProduct, Math.max(prefix, suffix));
        }
        return maximumProduct;
    }

    public static int maxProductSubarray(int[] arr) {
        int n = arr.length;
        if (n == 0) return 0;

        int maxProd = arr[0];
        int currMax = arr[0];
        int currMin = arr[0];

        for (int i = 1; i < n; i++) {
            int num = arr[i];

            // Swap if negative
            if (num < 0) {
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }

            currMax = Math.max(num, currMax * num);
            currMin = Math.min(num, currMin * num);

            maxProd = Math.max(maxProd, currMax);
        }

        return maxProd;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] arr = {-1, -2, -3, 4, -2};

        int maxProduct = maxProductSubarray(arr);

        System.out.println(maxProduct);
    }

    static long maxProductSubArr(int[] a, int n){

        long maxSoFar = a[0];
        long minSoFar = a[0];

        long maxProduct = a[0];

        for(int i=1; i<n; i++){

            long current = a[i];

            long tempMax = Math.max(current,
                    Math.max(maxSoFar * current, minSoFar * current));

            minSoFar = Math.min(current,
                    Math.min(maxSoFar * current, minSoFar * current));

            maxSoFar = tempMax;
            maxProduct = Math.max(maxProduct, maxSoFar);
        }
        return maxProduct;
    }
}
