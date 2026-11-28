package hashing;

// LeetCode 1636. Sort Array by Increasing Frequency
/*
Given an array of integers nums, sort the array in increasing order
based on the frequency of the values.
If multiple values have the same frequency, sort them in decreasing order.
Return the sorted array.

Example 1:

Input: nums = [1,1,2,2,2,3]
Output: [3,1,1,2,2,2]
Explanation: '3' has a frequency of 1, '1' has a frequency of 2, and
'2' has a frequency of 3.

Example 2:

Input: nums = [2,3,1,3,2]
Output: [1,3,3,2,2]
Explanation: '2' and '3' both have a frequency of 2,
so they are sorted in decreasing order.
Example 3:

Input: nums = [-1,1,-6,4,5,-6,1,4,1]
Output: [5,-1,4,4,-6,-6,1,1,1]

* */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortByFrequency {

    public static int[] frequencySort(int[] arr) {

        Map<Integer, Integer> frequencies = findFrequencies(arr);

        List<Integer> elements = new ArrayList<>();

        for(int x: arr){
            elements.add(x);
        }

        Collections.sort(elements, (a,b) -> {
            int freqA = frequencies.get(a);
            int freqB = frequencies.get(b);

            if(freqA != freqB){
                return Integer.compare(freqA, freqB);
            } else {
                return Integer.compare(b, a);
            }
        });

        for(int i=0; i<arr.length; i++){
            arr[i] = elements.get(i);
        }
        return arr;
    }

    static Map<Integer, Integer> findFrequencies(int[] arr){

        Map<Integer, Integer> frequencies = new HashMap<>();
        for(int x: arr){
            frequencies.put(x, frequencies.getOrDefault(x, 0) + 1);
        }
        return frequencies;
    }

    public static void main(String[] args) {

        int[] arr = {1,1,2,2,2,3};
        int[] frequencySorted = frequencySort(arr);

        System.out.println("Array sorted by frequency of element: ");

        for(int x: frequencySorted){
            System.out.print(x+" ");
        }
    }
}
