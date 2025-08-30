package hashing;

// Largest subarray with 0 sum

import java.util.HashMap;

/*
Given an array arr[] containing both positive and negative integers
find the length of the longest subarray with a sum equals to 0.

Input: arr[] = [15, -2, 2, -8, 1, 7, 10, 23]
Output: 5
[-2, 2, -8, 1, 7]

Input: arr[] = [1, 0, -4, 3, 1, 0]
Output: 5
[0, -4, 3, 1, 0]
* */
public class LargestSubArrSum0 {

    static int maxLength(int arr[]) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int n = arr.length;
        int prefixSum = 0;
        int maxLen = 0;

        for(int i=0; i<n; i++){

            prefixSum += arr[i];

            if(prefixSum == 0){
                maxLen = i+1;
            }

            if(map.containsKey(prefixSum)){
                int prevIndex = map.get(prefixSum);
                maxLen = Math.max(maxLen, i - prevIndex);
            }else{
                map.put(prefixSum, i);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {

        int arr[] = {15, -2, 2, -8, 1, 7, 10, 23};

        int len = maxLength(arr);

        System.out.println(len);
    }
}
