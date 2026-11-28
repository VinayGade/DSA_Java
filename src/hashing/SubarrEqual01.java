package hashing;

import java.util.Map;
import java.util.HashMap;

// Count subarrays with equal number of 1's and 0's
/*
Given an array arr[] of size n containing 0 and 1 only.
The problem is to count the subarrays having an equal number of 0's and 1's.

Input: arr[] = {1, 0, 0, 1, 0, 1, 1}
Output: 8
Explanation:
The index range for the 8 sub-arrays are: (0, 1), (2, 3), (0, 3), (3, 4), (4, 5)(2, 5), (0, 5), (1, 6)
* */
public class SubarrEqual01 {

    // with equal numbers of 1's and 0's
    static int countSubarrWithEqualZeroAndOne(int[] arr, int n) {
        Map<Integer, Integer> myMap = new HashMap<>();
        int sum = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {
            // Replacing 0's in array with -1
            if (arr[i] == 0)
                arr[i] = -1;

            sum += arr[i];

            // If sum = 0, it implies number of 0's and 1's
            // are equal from arr[0]..arr[i]
            if (sum == 0)
                count++;

            if (myMap.containsKey(sum))
                count += myMap.get(sum);

            if (!myMap.containsKey(sum))
                myMap.put(sum, 1);
            else
                myMap.put(sum, myMap.get(sum) + 1);
        }
        return count;
    }

    public static void main(String[] args) {

        int[] arr = {1, 0, 0, 1, 0, 1, 1};

        int count = countSubarrWithEqualZeroAndOne(arr, arr.length);

        System.out.println(count);
    }
}
