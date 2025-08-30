package hashing;

/*

Subarray with 0 sum:

Given an array of integers, arr[]. Find if there is a subarray (of size at least one) with 0 sum.
Return true/false depending upon whether there is a subarray present with 0-sum or not.

Input: arr[] = [4, 2, -3, 1, 6]
Output: true
Explanation: 2, -3, 1 is the subarray with a sum of 0.

Input: arr = [4, 2, 0, 1, 6]
Output: true
Explanation: 0 is one of the element in the array so there exist a subarray with sum 0.
* */

import java.util.HashMap;

public class LargestSubArrSum0Found {


    static boolean findSum(int arr[]) {

        int n = arr.length;

        int prefixSum = 0;
        //int maxLen = 0;

        boolean found = false;

        int i = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        //int sum = 0;

        while( i < n ){

            prefixSum += arr[i];
            /*
            if(prefixSum == 0){
                maxLen = i+1;
                found = true;
                break;
            }*/
            if(prefixSum == 0 || arr[i] == 0 || map.containsKey(prefixSum)){
                /*
                int prevIndex = map.get(prefixSum);
                maxLen = Math.max(maxLen, (i - prevIndex));
                 */

                found = true;
                break;
            }
            //else{
                map.put(prefixSum, i);
            //}
            i++;
        }
        return found;
    }

    public static void main(String[] args) {

        int[] arr = {4, 2, 0, 1, 6};
        boolean flag = findSum(arr);
        System.out.println(flag);
    }
}
