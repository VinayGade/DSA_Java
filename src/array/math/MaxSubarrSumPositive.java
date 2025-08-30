package array.math;

/*
Codechef: practice: flipkart-interview-questions

Array - Addition : maximum possible sum

|A| = N

You need to output the maximum possible sum of any contiguous subarray of A
containing positive numbers only.

Note: A contiguous subarray is obtained by deletion of several (possibly zero) elements from
the beginning of the array and several (possibly zero) elements from the end of the array.
If there is no sub-array containing only non-negative numbers, then print 0.

input:
4
5
1 2 3 4 5
5
10 -1 -2 -3 10
5
10 0 8 -6 10
2
-5 -10

output:
15
10
18
0

subarray:       sum
 [1 2 3 4 5]     15
 [10]            10
 [10 0 8]        18
 []               0
* */

import java.util.Scanner;

public class MaxSubarrSumPositive {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int T = scanner.nextInt();

        while(--T >= 0){
            int n = scanner.nextInt();
            long[] a = new long[n];

            for (int i = 0; i < n; i++){
                a[i] = scanner.nextInt();
            }

            long maxSum = findMaxSum(a, n);

            System.out.println(maxSum);
        }
    }

    public static long findMaxSum(long[] a, int n){
        long sum = 0;
        long maxSum = 0;

        boolean positive = false;

        for(int i=0; i<n; i++){
            /*
            sum += a[i];
            if(a[i]<0){
                sum = 0;
            }*/
            if(a[i] >= 0){
                positive = true;
                sum += a[i];
                if(sum < 0){
                    sum = 0;
                }
                maxSum = Math.max(maxSum, sum);
            }
            //maxSum = Math.max(maxSum, sum);
            else{
                sum = 0;
            }
        }
        if(!positive){
            return 0;
        }
        return maxSum;
    }
}
