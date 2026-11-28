package array.math;

//  Minimize the Heights II : amazon

import java.util.Arrays;

/*
Given an array arr[] denoting heights of n towers and a positive integer k.

For each tower, you must perform exactly one of the following operations exactly once.

Increase the height of the tower by k
Decrease the height of the tower by k

Find out the minimum possible difference between the height of the shortest and tallest towers after you have modified each tower.

Note: It is compulsory to increase or decrease the height by k for each tower.
 After the operation, the resultant array should not contain any negative integers.

Input: k = 2, arr[] = [1, 5, 8, 10]
Output: 5
Explanation: The array can be modified as [1+k, 5-k, 8-k, 10-k] = [3, 3, 6, 8].
 The difference between the largest and the smallest is 8-3 = 5.

 Input: k = 3, arr[] = [3, 9, 12, 16, 20]
Output: 11
Explanation: The array can be modified as [3+k, 9+k, 12-k, 16-k, 20-k] = [6, 12, 9, 13, 17].
The difference between the largest and the smallest is 17-6 = 11.
* */
public class MinimizeHeightsII {

    public static int getMinDiff(int[] arr, int k) {

        int n = arr.length;

        if(n==1)
            return 0;

        // sort heights array to find smallest and largest heights
        Arrays.sort(arr);

        int smallest = arr[0];
        int largest = arr[n-1];

        int result = largest - smallest;

        // smallest possible height and largest possible height after
        // adjusting with k

        smallest = smallest + k;
        largest = largest - k;

        // traverse array to find different possiblities

        int minHeight = 0;
        int maxHeight = 0;

        for(int i=0; i<(n-1); i++){
            minHeight = Math.min(smallest, arr[i+1]-k);
            maxHeight = Math.max(largest, arr[i]+k);

            // if min height < 0 : invalid height , hence continue
            if(minHeight < 0)
                continue;

            // update the result with minimum possible difference
            result = Math.min(result, (maxHeight - minHeight));
        }

        return result;
    }

    public static void main(String[] args) {

        int k = 3;
        int []arr = {3, 9, 12, 16, 20};

        int difference = getMinDiff(arr, k);

        System.out.print(difference);
    }
}
