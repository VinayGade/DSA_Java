package hashing;

import java.util.*;

// Missing Element in Range

/*
Given an array arr[] of integers and a range [low, high],
 find all the numbers within the range that are not present in the array.
  return the missing numbers in sorted order.

  Input: arr[] = [10, 12, 11, 15], low = 10, high = 15
Output: [13, 14]
Explaination: Numbers 13 and 14 lie in the range [10, 15] but are not present in the array.

Input: arr[] = [1, 4, 11, 51, 15], low = 50, high = 55
Output: [50, 52, 53, 54, 55]
Explaination: Numbers 50, 52, 53, 54 and 55 lie in the range [50, 55] but are not present in the array.
* */

//LeetCode 3731. Find Missing Elements  ... very similar problem

/*
You are given an integer array nums consisting of unique integers.

Originally, nums contained every integer within a certain range.
However, some integers might have gone missing from the array.

The smallest and largest integers of the original range are still present in nums.

Return a sorted list of all the missing integers in this range.
If no integers are missing, return an empty list.

Example 1:
Input: nums = [1,4,2,5]
Output: [3]

Explanation:
The smallest integer is 1 and the largest is 5, so the full range should be [1,2,3,4,5].
Among these, only 3 is missing.

Example 2:
Input: nums = [7,8,6,9]
Output: []

Explanation:
The smallest integer is 6 and the largest is 9, so the full range is [6,7,8,9].
 All integers are already present, so no integer is missing.

Example 3:
Input: nums = [5,1]
Output: [2,3,4]
Explanation:
The smallest integer is 1 and the largest is 5, so the full range should be [1,2,3,4,5].
The missing integers are 2, 3, and 4.
* */
public class MissingInRange {

    public static ArrayList<Integer> missingRange(int[] arr, int low, int high) {

        int n = arr.length;
        Arrays.sort(arr);
        // int count = high - low + 1;

        ArrayList<Integer> missing = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        for(int x: arr){
            set.add(x);
        }
        for(int i=low; i<=high; i++){
            if(!set.contains(i)){
                missing.add(i);
            }
        }
        return missing;
    }

    // Solution for LeetCode 3731. Find Missing Elements
    public static List<Integer> findMissingElements(int[] arr) {

        int n = arr.length;
        Arrays.sort(arr);

        int low = arr[0];
        int high = arr[n-1];

        // int count = high - low + 1;

        ArrayList<Integer> missing = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        for(int x: arr){
            set.add(x);
        }
        for(int i=low; i<=high; i++){
            if(!set.contains(i)){
                missing.add(i);
            }
        }
        return missing;
    }

    public static void main(String[] args) {

        int[] arr1 = {10, 12, 11, 15};
        int  low = 10, high = 15;

        ArrayList<Integer> missing = missingRange(arr1, low, high);

        System.out.println("Missing Numbers from " + low + " to " + high);
        for(int x: missing){
            System.out.print(x+" ");
        }

        int[] arr2 = {1, 4, 11, 51, 15};
        low = 50;
        high = 55;

        missing = missingRange(arr2, low, high);

        System.out.println("\nMissing Numbers from " + low + " to " + high);
        for(int x: missing){
            System.out.print(x+" ");
        }

        // LeetCode 3731. Find Missing Elements

        int[] arr = {5,1};

        System.out.println("\nOriginal Array:");

        for(int ele: arr){
            System.out.print(ele+" ");
        }

        System.out.println("\nMissing Elements : ");

        List<Integer> missingElements = findMissingElements(arr);

        for(int y: missingElements){
            System.out.print(y+" ");
        }

        int[] array = {1,4,2,5};

        System.out.println("\nOriginal Array:");

        for(int ele: array){
            System.out.print(ele+" ");
        }

        System.out.println("\nMissing Elements : ");

        missingElements = findMissingElements(array);

        for(int y: missingElements){
            System.out.print(y+" ");
        }

    }
}
