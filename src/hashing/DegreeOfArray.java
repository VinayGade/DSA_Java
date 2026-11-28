package hashing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

// LeetCode 697. Degree of an Array

/*
Given a non-empty array of non-negative integers arr, the degree of this array
 is defined as the maximum frequency of any one of its elements.

Your task is to find the smallest possible length of a (contiguous) subarray of arr,
that has the same degree as arr.

Example 1:

Input: arr = [1,2,2,3,1]
Output: 2
Explanation:
The input array has a degree of 2 because both elements 1 and 2 appear twice.
Of the subarrays that have the same degree:
[1, 2, 2, 3, 1], [1, 2, 2, 3], [2, 2, 3, 1], [1, 2, 2], [2, 2, 3], [2, 2]
The shortest length is 2. So return 2.

Example 2:

Input: arr = [1,2,2,3,1,4,2]
Output: 6
Explanation:
The degree is 3 because the element 2 is repeated 3 times.
So [2,2,3,1,4,2] is the shortest subarray, therefore returning 6.


* */
public class DegreeOfArray {

    public static void main(String[] args) {
        int[] arr = {1,2,2,3,1,4,2};
        int degree = findShortestSubArray(arr);
        System.out.println(degree);
    }

    //Efficient and Easy
    public static int findShortestSubArray(int[] arr) {

        int n = arr.length;

        Map<Integer, Integer> frequencies = new HashMap<>();
        Map<Integer, Integer> startIndex = new HashMap<>();
        Map<Integer, Integer> endIndex = new HashMap<>();

        for(int i=0; i<n; i++){

            int x = arr[i];
            frequencies.put(x, frequencies.getOrDefault(x, 0)+1);

            if(!startIndex.containsKey(x)){
                startIndex.put(x, i);
            }
            endIndex.put(x, i);

        }

        Set<Integer> elements = frequencies.keySet();

        int degree = Collections.max(frequencies.values());
        /*
        int degree = 0;
        for(int c: frequencies.values()){
            degree = Math.max(c, degree);
        }
        * */

        int result = n;
        for(int x: elements){
            int f = frequencies.get(x);
            if(f == degree){
                result = Math.min(result, endIndex.get(x) - startIndex.get(x) + 1);
            }
        }

        return result;
    }

    // Old code : incorrect logic

    public int findShortestSubArr(int[] arr) {

        int n = arr.length;

        Map<Integer, Integer> frequencies = new HashMap<>();
        Map<Integer, Integer> startIndex = new HashMap<>();
        Map<Integer, Integer> endIndex = new HashMap<>();

        for(int i=0; i<n; i++){

            int x = arr[i];
            frequencies.put(x, frequencies.getOrDefault(arr[i], 0)+1);

            if(!startIndex.containsKey(x)){
                startIndex.put(x, i);
            }
            endIndex.put(x, i);

        }

        Set<Integer> elements = frequencies.keySet();

        int degree = 0;
        for(int c: frequencies.values()){
            degree = Math.max(c, degree);
        }

        int result = n;
        for(int x: elements){
            int f = frequencies.get(x);
            if(f == degree){
                result = Math.min(result, endIndex.get(x) - startIndex.get(x) + 1);
            }
        }

        return result;

        /*
        Map<Integer, Integer> frequencies = findFrequency(arr, n);
        Map<Integer, Integer> startIndex = findStartIndex(frequencies, arr, n);
        Map<Integer, Integer> endIndex = findEndIndex(frequencies, arr, n);

        int mostFrequent = -1;
        int largestFrequency = 0;

        int frequent = 0;
        List<Integer> frequents = new ArrayList<>();

        for(Map.Entry<Integer, Integer> entry: frequencies.entrySet()){
            int element = entry.getKey();
            int frequency = entry.getValue();

            if(frequency > largestFrequency){
                mostFrequent = element;
                largestFrequency = frequency;
            }
        }

        for(Map.Entry<Integer, Integer> entry: frequencies.entrySet()){
            int element = entry.getKey();
            int frequency = entry.getValue();

            if(frequency == largestFrequency){
                frequent++;
                frequents.add(element);
            }
        }

        if(frequent == 0){
            int leftIndex = startIndex.get(mostFrequent);
            int rightIndex = endIndex.get(mostFrequent);
            return rightIndex - leftIndex;
        }else{
            int degree = Integer.MAX_VALUE;
            for(int element: frequents){
                int leftIndex = startIndex.get(element);
                int rightIndex = endIndex.get(element);
                int diff = rightIndex - leftIndex;
                degree = Math.min(degree, diff);
            }
            return degree;
        }
        */
    }

/*
    Map<Integer, Integer> findFrequency(int[] arr, int n){
        Map<Integer, Integer> frequencies = new HashMap<>();

        for(int x: arr){
           frequencies.put(x, frequencies.getOrDefault(x, 0)+1);
        }
        return frequencies;
    }*/

    Map<Integer, Integer> findStartIndex(Map<Integer, Integer> frequencies,
                                         int[] arr, int n){

        int size = frequencies.size();

        Map<Integer, Integer> startIndex = new HashMap<>();

        int i = 0;
        while(i < n){
            // Old code : Buggy Logic
            /*
            if(startIndex.containsKey(arr[i])){
                if(startIndex.size() >= size){
                    break;
                }else{
                    i++;
                    continue;
                }
            }else{
                startIndex.put(arr[i], i);
            }
            i++;
            */
            if(!startIndex.containsKey(arr[i])){
                startIndex.put(arr[i], i);
            }
            if(startIndex.size() >= size)
                break;
            i++;   // ✅ required
        }
        return startIndex;
    }

    Map<Integer, Integer> findEndIndex(Map<Integer, Integer> frequencies,
                                       int[] arr, int n){

        int size = frequencies.size();

        Map<Integer, Integer> endIndex = new HashMap<>();

        int i = n-1;
        while(i >= 0){
            // Old code : Buggy Logic
            /*
            if(endIndex.containsKey(arr[i])){
                if(endIndex.size() >= size){
                    break;
                }else{
                    i--;
                    continue;
                }
            }else{
                endIndex.put(arr[i], i);
            }
            i--;
            */
            if(!endIndex.containsKey(arr[i])){
                endIndex.put(arr[i], i);
            }
            if(endIndex.size() >= size)
                break;
            i--;   // ✅ required
        }
        return endIndex;
    }
}
