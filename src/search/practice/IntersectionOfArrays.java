package search.practice;

import java.util.*;

/*
LeetCode 349. Intersection of Two Arrays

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
public class IntersectionOfArrays {

    // 2 - pointers approach
    public int[] intersect(int[] arr1, int[] arr2) {

        int m = arr1.length;
        int n = arr2.length;

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        List<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i < m && j < n){
            if((arr1[i] == arr2[j])){
                result.add(arr1[i]);
                i++;
                j++;
            }else if(arr1[i] < arr2[j]){
                i++;
            }else{
                j++;
            }
        }

        Set<Integer> intersect = new HashSet<>();

        for(int x: result){
            intersect.add(x);
        }

        int size = intersect.size();

        int[] intersection = new int[size];

        int k = 0;
        for(int y: intersect){
            intersection[k] = y;
            k++;
        }
        return intersection;

        // in case if you allow duplicates:
        /*
        int size = result.size();

        int[] intersection = new int[size];

        for(int k=0; k<size; k++){
            intersection[k] = result.get(k);
        }
        return intersection;
        */

    }

    static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        Arrays.sort(nums2);
        for (Integer num : nums1) {
            if (binarySearch(nums2, num)) {
                set.add(num);
            }
        }
        int i = 0;
        int[] result = new int[set.size()];
        for (Integer num : set) {
            result[i++] = num;
        }
        return result;
    }

    static boolean binarySearch(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return true;
            }
            if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return false;
    }

    public ArrayList<Integer> intersect(final List<Integer> A, final List<Integer> B) {

        ArrayList<Integer> ans = new ArrayList<>();
        int ai = 0, bi = 0;
        while (ai < A.size() && bi < B.size()) {
            if (A.get(ai).equals(B.get(bi))) {
                ans.add(A.get(ai));
                ai++;
                bi++;
            } else if (A.get(ai) < B.get(bi)) {
                ai++;
            } else {
                bi++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = {4,9,5};
        int[] nums2 = {9,4,9,8,4};
        int[] intersect = intersection(nums1, nums2);
        for(int x: intersect)
            System.out.print(x+" ");
    }
}
