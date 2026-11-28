package search.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
LeetCode 35. Search Insert Position

Given a sorted array of distinct integers and a target value,
return the index if the target is found.
If not, return the index where it would be if it were inserted in order.

You may assume no duplicates in the array.

Example 1:

Input: nums = [1,3,5,6], target = 5
Output: 2
Example 2:

Input: nums = [1,3,5,6], target = 2
Output: 1
Example 3:

Input: nums = [1,3,5,6], target = 7
Output: 4
* */

public class InsertPosition {

    public int searchInsertK(int[] arr, int k) {

        int n = arr.length;

        int left = 0;
        int right = n-1;

        while(left <= right){

            int mid = (left + right) / 2;

            if(k < arr[mid]){
                right = mid - 1;
            }else if(k > arr[mid]){
                left = mid+1;
            }else{
                return mid;
            }
        }

        return left;
    }

    public static int searchInsert(List<Integer> a, int b) {
        int start=0;
        int end=a.size()-1;
        while(start<=end){
            int mid= start + (end-start)/2;
            if(a.get(mid)==b)
                return mid;
            else if(a.get(mid)<b)
                start=mid+1;
            else
                end=mid-1;
        }
        return start;
    }

    public static void main(String[] args) {
        List<Integer> a = Arrays.asList(1, 3, 5, 6);
        int b = 5;
        int position = searchInsert(a, b);
        System.out.println("position of "+b+"="+position);

        b = 2;
        position = searchInsert(a, b);
        System.out.println("position of "+b+"="+position);

        b = 7;
        position = searchInsert(a, b);
        System.out.println("position of "+b+"="+position);
    }
}
