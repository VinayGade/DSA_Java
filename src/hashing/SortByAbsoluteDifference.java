package hashing;

import java.util.*;

/*
Sort by Absolute Difference

You are given a number x and array arr[].
Your task is to rearrange the elements of the array according to the absolute difference with x,
i.e., an element having minimum difference comes first, and so on.

Note: If two or more elements are at equal distances arrange them in the same sequence as in the given array.

Input: x = 7, arr[] = [10, 5, 3, 9, 2]
Output: [5, 9, 10, 3, 2]
Explanation: Sorting the numbers according to the absolute difference with 7, we have array elements as 5, 9, 10, 3, 2.

Input: x = 6, arr[] = [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]
Explanation: Sorting the numbers according to the absolute difference with 6, we have array elements as 5, 4, 3, 2, 1.

* */

public class SortByAbsoluteDifference {

    // way - 1
    static void rearrangeArr(int[] arr, int x) {

        Integer[] array = new Integer[arr.length];
        for(int i=0; i< arr.length; i++){
            array[i] = arr[i];
        }
        Arrays.sort(array,(a,b) -> Integer.compare(Math.abs(x-a),Math.abs(x-b)));
        for(int i=0; i<arr.length; i++){
            arr[i] = array[i];
        }
    }

    // way - 2
    public static void rearrange(int[] arr, int x) {
        int n = arr.length;

        // Step 1: Store differences in a HashMap
        Map<Integer, Integer> differenceMap = findDifferences(arr, n, x);

        // Step 2: Create a list of indices
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            indices.add(i);
        }

        // Step 3: Sort indices based on difference
        Collections.sort(indices, new Comparator<Integer>() {
            @Override
            public int compare(Integer i1, Integer i2) {
                int d1 = differenceMap.get(i1);
                int d2 = differenceMap.get(i2);
                return Integer.compare(d1, d2); // stable sort keeps original order if equal
            }
        });

        // Step 4: Build result using sorted indices
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = arr[indices.get(i)];
        }

        // Print result
        System.out.println(Arrays.toString(result));
    }

    //find Difference: way-1
    public static Map<Integer, Integer> findDifferences(int[] arr, int n, int x) {
        Map<Integer, Integer> differenceMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            differenceMap.put(i, Math.abs(arr[i] - x));
        }
        return differenceMap;
    }

    //find Difference: way-2
    public static Map<Integer, Integer> findDifferencesArr(int[] arr, int n, int x){

        Map<Integer, Integer> differnceMap = new HashMap<>();

        for(int i=0; i<n; i++){
            int diff = 0;
            if(arr[i] > x){
                diff = arr[i] - x;
            }else{
                diff = x - arr[i];
            }
            differnceMap.put(i, diff);
        }

        return differnceMap;
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 5, 3, 9, 2};
        int x1 = 7;
        rearrangeArr(arr1, x1); // Output: [5, 9, 10, 3, 2]

        int[] arr2 = {1, 2, 3, 4, 5};
        int x2 = 6;
        rearrange(arr2, x2); // Output: [5, 4, 3, 2, 1]
    }
}
