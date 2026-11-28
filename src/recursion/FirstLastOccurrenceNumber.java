package recursion;

import java.util.ArrayList;

// First and Last in Sorted

/*

Given a sorted array arr[] with possibly some duplicates,
find the first and last occurrences of an element x in the given array.

Note: If the number x is not found in the array then return both the indices as -1.

Input: arr[] = [1, 3, 5, 5, 5, 5, 67, 123, 125], x = 5
Output: [2, 5]
Explanation: First occurrence of 5 is at index 2 and last occurrence of 5 is at index 5

Input: arr[] = [1, 3, 5, 5, 5, 5, 7, 123, 125], x = 7
Output: [6, 6]
Explanation: First and last occurrence of 7 is at index 6

Input: arr[] = [1, 2, 3], x = 4
Output: [-1, -1]
Explanation: No occurrence of 4 in the array, so, output is [-1, -1]

* */

public class FirstLastOccurrenceNumber {

    static ArrayList<Integer> find(int[] arr, int x) {

        int first = -1;
        int last = -1;

        for(int i=0; i<arr.length; i++){
            if(arr[i] == x){
                first = i;
                last = i;
                break;
            }
        }

        for(int j=arr.length-1; j>=0; j--){
            if(arr[j] == x){
                last = j;
                break;
            }
        }

        ArrayList<Integer> occurrences = new ArrayList<>();
        occurrences.add(first);
        occurrences.add(last);

        return occurrences;
    }

    // Optimised Linear Search

    static ArrayList<Integer> findFirstLastOccurrence(int[] arr, int x) {
        int first = -1;
        int last = -1;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > x)
                break;
            if (arr[i] == x) {
                if (first == -1) {
                    first = i; // Record the first occurrence
                }
                last = i; // Keep updating the last occurrence
            }
        }

        ArrayList<Integer> occurrences = new ArrayList<>();
        occurrences.add(first);
        occurrences.add(last);
        return occurrences;
    }

    // Approach 3: Binary Search

    static ArrayList<Integer> findOccurrences(int[] arr, int x) {
        ArrayList<Integer> occurrences = new ArrayList<>();

        occurrences.add(findFirst(arr, x));
        occurrences.add(findLast(arr, x));

        return occurrences;
    }

    // Binary search to find the first occurrence
    private static int findFirst(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int first = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == x) {
                first = mid;      // Potential answer found
                high = mid - 1;   // Keep searching on the left side
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return first;
    }

    // Binary search to find the last occurrence
    private static int findLast(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int last = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == x) {
                last = mid;       // Potential answer found
                low = mid + 1;    // Keep searching on the right side
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return last;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 5, 5, 5, 6, 7, 123, 125};

        int x = 5;

        //int x = 7;

        ArrayList<Integer> occurrences = find(arr, x);

        for(int index: occurrences){
            System.out.print(index + " ");
        }
    }
}
