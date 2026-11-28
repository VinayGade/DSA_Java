package hashing;

import java.util.HashMap;
import java.util.Map;

/*
LeetCode 137. Single Number II

Given an integer array nums where every element appears three times except for one,
 which appears exactly once. Find the single element and return it.

You must implement a solution with a linear runtime complexity and
use only constant extra space.

Example 1:

Input: nums = [2,2,3,2]
Output: 3

Example 2:

Input: nums = [0,1,0,1,0,1,99]
Output: 99
* */


public class SingleNumberII {

    public static int singleNumber(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for(int x: arr){
            frequency.put(x, frequency.getOrDefault(x, 0) + 1);
        }
        int single = -1;
        for(Map.Entry<Integer, Integer> entry: frequency.entrySet()){
            if(entry.getValue() == 1){
                single = entry.getKey();
                break;
            }
        }
        return single;
    }

    public static void main(String[] args) {

        int[] arr = {0,1,0,1,0,1,99};
        int single = singleNumber(arr);

        System.out.println(single);

    }

}
