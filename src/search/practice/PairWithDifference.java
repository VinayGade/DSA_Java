package search.practice;

// Pair With Difference

/*
Given an array, arr[] and an integer x, return true
if there exists a pair of elements in the array whose absolute difference is x,
otherwise, return false.

Input: arr[] = [5, 20, 3, 2, 5, 80], x = 78
Output: true
Explanation: Pair (2, 80) have an absolute difference of 78.

Input: arr[] = [90, 70, 20, 80, 50], x = 45
Output: false
Explanation: There is no pair with absolute difference of 45.

Input: arr[] = [1], x = 1
Output: false
* */

import java.util.Arrays;
import java.util.HashSet;

public class PairWithDifference {

    static boolean findPair(int[] arr, int difference) {
        int n = arr.length;

        if (n < 2)
            return false;

        Arrays.sort(arr);

        for (int i = 0; i < n; i++) {
            int key = difference + arr[i];

            // Use Java's built-in binary search to get the exact index
            int index = Arrays.binarySearch(arr, key);

            // If the key is found, ensure it's not the exact same element we are currently on
            if (index >= 0 && index != i) {
                return true;
            }
        }
        return false;
    }

    // Approach: HashSet

    static boolean findPair2(int[] arr, int difference) {
        HashSet<Integer> seen = new HashSet<>();

        for (int num : arr) {
            // Check if either possible pairing partner exists in the set
            // |num - partner| = difference => partner = num - difference OR num + difference
            if (seen.contains(num - difference) || seen.contains(num + difference)) {
                return true;
            }
            seen.add(num);
        }

        return false;
    }

    // Approach: Clean Code O(n log n)

    public static boolean findPair3(int[] arr, int difference) {
        if (arr == null || arr.length < 2) {
            return false;
        }

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            int target = arr[i] + difference;

            int targetIndex = binarySearch(arr, target);

            if (targetIndex != -1 && targetIndex != i) {
                return true;
            }
        }

        return false;
    }

    private static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

    // Approach: 2 Pointers : optimal approach :  O(n log n)

    public static boolean findPair4(int[] arr, int difference) {
        if (arr == null || arr.length < 2)
            return false;

        Arrays.sort(arr);

        int left = 0;
        int right = 1;

        while (right < arr.length) {

            if (left == right) {
                right++;
                continue;
            }

            int currentDifference = arr[right] - arr[left];

            if (currentDifference == difference)
                return true;

            if (currentDifference < difference)
                right++;
            else
                left++;
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {5, 20, 3, 2, 5, 80};

        int difference = 78;

        boolean found = findPair(arr, difference);

        System.out.println("Pair with " + difference + " was found ? "+ found);
    }
}
