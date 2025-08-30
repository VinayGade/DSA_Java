package hashing;

import java.util.ArrayList;
import java.util.HashMap;

// 0 sum subarrays

/*
You are given an array arr[] of integers. Find the total count of subarrays
with their sum equal to 0.

Input: arr[] = [6, -1, -3, 4, -2, 2, 4, 6, -12, -7]
Output: 4
Explanation: The 4 subarrays are [-1, -3, 4], [-2, 2], [2, 4, 6, -12],
and [-1, -3, 4, -2, 2]

Input: arr[] = [0, 0, 5, 5, 0, 0]
Output: 6
Explanation: The 6 subarrays are [0], [0], [0], [0], [0,0], and [0,0].
* */
public class CountSubarrSum0 {

    static int countZeroSumSubarrays(int[] arr) {
        // Map to store prefix sum frequencies
        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        // Initialize map with sum 0 occurring once
        map.put(0, 1);

        for (int num : arr) {
            sum += num;

            // If sum already exists, there are subarrays ending here with sum 0
            if (map.containsKey(sum)) {
                count += map.get(sum);
            }

            // Update frequency of prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    // Function to print all subarrays in the array which
    // has sum 0
    static ArrayList<Pair> findSubArrays(int[] arr, int n)
    {
        // create an empty map
        HashMap<Integer, ArrayList<Integer> > map
                = new HashMap<>();

        // create an empty vector of pairs to store
        // subarray starting and ending index
        ArrayList<Pair> out = new ArrayList<>();

        // Maintains sum of elements so far
        int sum = 0;

        for (int i = 0; i < n; i++) {
            // add current element to sum
            sum += arr[i];

            // if sum is 0, we found a subarray starting
            // from index 0 and ending at index i
            if (sum == 0)
                out.add(new Pair(0, i));
            ArrayList<Integer> al = new ArrayList<>();

            // If sum already exists in the map there exists
            // at-least one subarray ending at index i with
            // 0 sum
            if (map.containsKey(sum)) {
                // map[sum] stores starting index of all
                // subarrays
                al = map.get(sum);
                for (int it = 0; it < al.size(); it++) {
                    out.add(new Pair(al.get(it) + 1, i));
                }
            }
            al.add(i);
            map.put(sum, al);
        }
        return out;
    }

    public static void main(String[] args) {
        int[] arr = { 6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7 };
        int n = arr.length;

        int count = countZeroSumSubarrays(arr);
        System.out.println(count);

        ArrayList<Pair> out = findSubArrays(arr, n);

        // if we did not find any subarray with 0 sum,
        // then subarray does not exists
        if (out.size() == 0)
            System.out.println("No subarray exists");
        else {
            System.out.println(out.size());
            out.forEach(pair -> System.out.println(pair.first+" "+pair.second));
        }
    }
}


class Pair {
    int first, second;
    Pair(int a, int b)
    {
        first = a;
        second = b;
    }
}
