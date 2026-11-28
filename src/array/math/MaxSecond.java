package array.math;

// Max and Second Max

/*

Given an array arr[] of positive integers which may have duplicates.
 The task is to find the maximum and second maximum from the array,
 both of them should be different from each other
  If no second maximum exists, then the second maximum will be -1.

Input: arr[] = [2, 1, 2]
Output: [2, 1]
Explanation: In the given array elements, 2 is the maximum and 1 is the second maximum.

Input: arr[] = [3, 3, 3]
Output: [3, -1]
Explanation: In the given array, 3 is the maximum, and since no distinct smaller element exists, the second maximum is -1.
* */

import java.util.ArrayList;

public class MaxSecond {

    public static ArrayList<Integer> largestAndSecondLargest(int arr[]) {

        ArrayList<Integer> top2 = new ArrayList<>();

        if(arr.length < 2){
            top2.add(arr[0]);
            top2.add(-1);
            return top2;
        }

        int max = 0;
        int second = 0;

        for(int x: arr){
            if(x > max){
                max = x;
            }
        }

        top2.add(max);

        for(int x: arr){
            if(x > second && x != max){
                second = x;
            }
        }

        top2.add(second);

        return top2;
    }

    public static int[] findLargestAndSecondLargest(int a[]) {
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            if (a[i] > firstMax) {
                secondMax = firstMax;
                firstMax = a[i];
            } else if (a[i] > secondMax && a[i] != firstMax) {
                secondMax = a[i];
            }
        }
        int[] top2 = {firstMax, secondMax};
        return top2;
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 2};

        ArrayList<Integer> top2 = largestAndSecondLargest(arr);

        for(int x: top2) {
            System.out.print(x+" ");
        }
    }
}
