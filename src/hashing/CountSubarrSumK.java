package hashing;
//Subarrays with sum K

/*
Given an unsorted array arr[] of integers,
find the number of subarrays whose sum exactly equal to a given number k.

Input: arr[] = [10, 2, -2, -20, 10], k = -10
Output: 3
Explaination: Subarrays: arr[0...3], arr[1...4], arr[3...4] have sum exactly equal to -10.

Input: arr[] = [9, 4, 20, 3, 10, 5], k = 33
Output: 2
Explaination: Subarrays: arr[0...2], arr[2...4] have sum exactly equal to 33.
* */

import java.util.HashMap;

public class CountSubarrSumK {

    static int cntSubarrays(int[] arr, int k) {

        int count = 0;
        int sum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num: arr){
            sum += num;
            if(sum == k){
                count++;
            }
            if(map.containsKey(sum - k)){
                count += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {9, 4, 20, 3, 10, 5};
        int k = 33;
        int subarr_count = cntSubarrays(arr, k);
        System.out.println(subarr_count);
    }
}
