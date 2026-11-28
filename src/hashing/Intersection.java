package hashing;

/*
LC 349. Intersection of Two Arrays

Given two integer arrays nums1 and nums2, return an array of their intersection.
Each element in the result must be unique and you may return the result in any order.

Example 1:

Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

Example 2:

Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.
* */

import java.util.HashSet;
import java.util.Set;

public class Intersection {

    static int[] intersection(int[] a, int[] b) {

        Set<Integer> result = new HashSet<>();

        int n = a.length;
        int m = b.length;

        Set<Integer> setA = new HashSet<>();

        for(int i=0; i<n; i++){
            setA.add(a[i]);
        }

        //Set<Integer> setB = new HashSet<>();

        for(int j=0; j<m; j++){
            if(setA.contains(b[j])){
                result.add(b[j]);
            }
        }

        int p = result.size();
        int[] intersection = new int[p];

        int k=0;
        for(int x: result){
            intersection[k] = x;
            k++;
        }
        return intersection;
    }

    public static void main(String[] args) {

        int[] nums1 = {4,9,5};
        int[] nums2 = {9,4,9,8,4};

        int[] result = intersection(nums1, nums2);

        for(int x: result){
            System.out.print(x + " ");
        }
    }
}
