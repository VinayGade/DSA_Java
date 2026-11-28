package array.math;

import java.util.*;

/*
LeetCode 1213. Intersection of Three Sorted Arrays

You are given three integer arrays arr1, arr2, and arr3.
Each array is sorted in strictly increasing order
 (meaning each element is larger than the previous one
 with no duplicates within a single array).

 Your task is to find all integers that appear in
 all three arrays and return them as a sorted array.

you need to find the intersection of all three arrays -
 only include numbers that exist in arr1 AND arr2 AND arr3.

If arr1 = [1, 2, 3, 4, 5], arr2 = [1, 2, 5, 7, 9], and arr3 = [1, 3, 4, 5, 8]
result = [1, 5]

* */
public class ArraysIntersection {

    static List<Integer> arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {

        List<Integer> intersection = new ArrayList<>();

        // Create frequency counter array (size 2001 to handle values 0-2000)
        int[] frequencyCounter = new int[2001];

        for(int x: arr1){
            frequencyCounter[x]++;
        }

        for(int y: arr2){
            frequencyCounter[y]++;
        }

        for(int element: arr3){
            frequencyCounter[element]++;

            if(frequencyCounter[element] >= 3){
                intersection.add(element);
            }
        }
        return intersection;
    }

    // approach 2: HashMap
    static List<Integer> arraysIntersection3(int[] arr1, int[] arr2, int[] arr3) {
        Map<Integer, Integer> frequencies = new HashMap<>();

        for(int x: arr1){
            frequencies.put(x, frequencies.getOrDefault(x, 0) + 1);
        }

        for(int y: arr2){
            frequencies.put(y, frequencies.getOrDefault(y, 0) + 1);
        }

        for(int z: arr3){
            frequencies.put(z, frequencies.getOrDefault(z, 0) + 1);
        }

        List<Integer> intersection = new ArrayList<>();

        for(Map.Entry<Integer, Integer> numberFrequency: frequencies.entrySet()){
            int frequency = numberFrequency.getValue();

            if(frequency == 3){
                int number = numberFrequency.getKey();
                intersection.add(number);
            }
        }
        return intersection;
    }

    public static List<Integer> arraysIntersectionBinarySearch(int[] arr1, int[] arr2, int[] arr3){

        List<Integer> intersection = new ArrayList<>();

        for(int key: arr1){
            int i = binarySearch(arr2, key);
            int j = binarySearch(arr3, key);

            if(i >= 0 && j >= 0){
                intersection.add(key);
            }
        }
        return intersection;
    }

    static int binarySearch(int[] arr, int key){
        int left = 0;
        int right = arr.length-1;

        while(left < right){
            int mid = (left + right) / 2;

            if(key == arr[mid] )
                return mid;

            else if(key < arr[mid])
                right = mid - 1;

            else
                left = mid + 1;
        }
        return -1;
    }

    public List<Integer> arraysIntersection_BinarySearch(int[] arr1, int[] arr2, int[] arr3) {
        List<Integer> ans = new ArrayList<>();
        for (int x : arr1) {
            int i = Arrays.binarySearch(arr2, x);
            int j = Arrays.binarySearch(arr3, x);
            if (i >= 0 && j >= 0) {
                ans.add(x);
            }
        }
        return ans;
    }

    //  approach 3: 3 Pointers

    public List<Integer> commonElements(List<Integer> arr1, List<Integer> arr2,
                                        List<Integer> arr3) {

        int i = 0, j = 0, k = 0;
        int n1 = arr1.size();
        int n2 = arr2.size();
        int n3 = arr3.size();

        List<Integer> list = new ArrayList<>();

        while (i < n1 && j < n2 && k < n3) {

            int a = arr1.get(i);
            int b = arr2.get(j);
            int c = arr3.get(k);

            if (a == b && b == c) {

                // add only if not duplicate in result
                if (list.isEmpty() || list.get(list.size() - 1) != a) {
                    list.add(a);
                }

                i++;
                j++;
                k++;
            }
            else if (a < b) {
                i++;
            }
            else if (b < c) {
                j++;
            }
            else {
                k++;
            }
        }

        if (list.isEmpty()) {
            list.add(-1);
        }

        return list;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 5, 7, 9};
        int[] arr3 = {1, 3, 4, 5, 8};

        List<Integer> intersection = arraysIntersection(arr1, arr2, arr3);

        List<Integer> intersection3 = arraysIntersection3(arr1, arr2, arr3);

        List<Integer> intersection2 = arraysIntersectionBinarySearch(arr1, arr2, arr3);

        for(int key: intersection2){
            System.out.print(key+" ");
        }
    }
}
