package array.math.sliding_window;

import java.util.ArrayList;
import java.util.Collections;

// Chocolate Distribution Problem

/*

Given an array arr[] of positive integers,
 where each value represents the number of chocolates in a packet.
 Each packet can have a variable number of chocolates.
 There are m students, the task is to distribute chocolate packets among m students such that -
      i. Each student gets exactly one packet.
      ii. The difference between maximum number of chocolates given to a student is minimum

return that minimum possible difference.

Input: arr = [3, 4, 1, 9, 56, 7, 9, 12], m = 5
Output: 6
Explanation: The minimum difference between maximum chocolates and minimum chocolates is 9 - 3 = 6 by choosing following m packets :[3, 4, 9, 7, 9].

Input: arr = [7, 3, 2, 4, 9, 12, 56], m = 3
Output: 2
Explanation: The minimum difference between maximum chocolates and minimum chocolates is 4 - 2 = 2 by choosing following m packets :[3, 2, 4].

Input: arr = [3, 4, 1, 9, 56], m = 5
Output: 55
Explanation: With 5 packets for 5 students, each student will receive one packet, so the difference is 56 - 1 = 55.

* */

public class ChocolateDistribution {

    public static int findMinDiff(ArrayList<Integer> arr, int m) {

        int n = arr.size();

        Collections.sort(arr);
        ArrayList<Integer> result = new ArrayList<>();

        int diff = 0;

        if(n == m){
            diff = arr.get(n-1) - arr.get(0);
        }
        else{
            diff = Integer.MAX_VALUE;

            int i = 0; // start window
            m -= 1;    // end window

            while(m < n){
                diff = Math.min(diff, arr.get(m) - arr.get(i));
                i++;
                m++;
            }
        }
        return diff;
    }

    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(3);
        arr.add(4);
        arr.add(1);
        arr.add(9);
        arr.add(56);
        arr.add(7);
        arr.add(9);
        arr.add(12);

        int m = 5;

        int min_difference = findMinDiff(arr, m);

        System.out.print(min_difference);
    }
}
