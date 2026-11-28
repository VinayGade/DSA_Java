package hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
Array Subset

Given two arrays a[] and b[], your task is to determine whether b[] is a subset of a[].

Input: a[] = [11, 7, 1, 13, 21, 3, 7, 3], b[] = [11, 3, 7, 1, 7]
Output: true
Explanation: b[] is a subset of a[]

Input: a[] = [1, 2, 3, 4, 4, 5, 6], b[] = [1, 2, 4]
Output: true
Explanation: b[] is a subset of a[]

Input: a[] = [10, 5, 2, 23, 19], b[] = [19, 5, 3]
Output: false
Explanation: b[] is not a subset of a[]
* */

public class ArraySubset {

    // Approach 1: HashMap

    public static boolean isSubset(int[] a, int[] b) {

        if(b.length > a.length)
            return false;

        Map<Integer, Integer> frequenciesA = findFrequency(a);
        Map<Integer, Integer> frequenciesB = findFrequency(b);

        for(Map.Entry<Integer, Integer> entry: frequenciesB.entrySet()){

            int number = entry.getKey();
            int frequency = entry.getValue();

            if(frequenciesA.containsKey(number)){
                int frequencyInA = frequenciesA.get(number);
                if(frequency > frequencyInA)
                    return false;
            }else
                return false;
        }
        return true;

    }

    private static Map<Integer, Integer> findFrequency(int[] arr){

        Map<Integer, Integer> frequencies = new HashMap<>();

        for(int x: arr){
            frequencies.put(x, frequencies.getOrDefault(x, 0) + 1);
        }
        return frequencies;
    }

    public static void main(String[] args) {

        int[] a = {11, 7, 1, 13, 21, 3, 7, 3};
        int[] b = {11, 3, 7, 1, 7};

        String result = isSubset(a, b) ? "YES" : "NO";

        System.out.println(result);

        int[] A = {1, 2, 3, 4, 4, 5, 6};
        int[] B = {1, 2, 4};

        result = isSubSet(A, B) ? "YES" : "NO";
        System.out.println(result);

    }

    // Approach 2: Sorting + 2 pointers

    public static boolean isSubSet(int[] a, int[] b) {

        // Sort both arrays
        Arrays.sort(a);
        Arrays.sort(b);

        int i = 0, j = 0; // 2 pointers

        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } else if (a[i] == b[j]) {
                i++;
                j++;
            } else {
                return false;
            }
        }

        return j == b.length;
    }
}
