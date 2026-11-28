package hashing;

// LeetCode 260. Single Number III

/*
Given an integer array nums, in which exactly two elements appear only once and
all the other elements appear exactly twice.

 Find the two elements that appear only once. You can return the answer in any order.

 You must write an algorithm that runs in linear runtime complexity and uses only constant extra space.

 Example 1:

Input: nums = [1,2,1,3,2,5]
Output: [3,5]
Explanation:  [5, 3] is also a valid answer.
Example 2:

Input: nums = [-1,0]
Output: [-1,0]
Example 3:

Input: nums = [0,1]
Output: [1,0]
* */

import java.util.HashMap;
import java.util.Map;

public class SingleNumberIII {

    public static int[] singleNumber(int[] arr) {

        int n = arr.length;

        if(n == 2){
            return arr;
        }

        Map<Integer, Integer> map = new HashMap<>();

        int count = 0;

        for(int x: arr){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        int i = 0;
        int[] singles = new int[2];
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(count >= 2){
                break;
            }
            int e = entry.getKey();
            int f = entry.getValue();

            if(f == 1){
                count++;
                singles[i] = e;
                i++;
            }
        }
        return singles;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,1,3,2,5};
        int[] singles = singleNumber(arr);

        for(int x: singles){
            System.out.print(x+" ");
        }
    }
}
