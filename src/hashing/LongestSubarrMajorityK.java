package hashing;

//Longest Subarray with Majority Greater than K
/*
Given an array arr[] and an integer k,
the task is to find the length of longest subarray
in which the count of elements greater than k
is more than the count of elements less than or equal to k.

Input: arr[] = [1, 2, 3, 4, 1], k = 2
Output: 3

[2, 3, 4],  [3, 4, 1]

Input: arr[] = [6, 5, 3, 4], k = 2
Output: 4

[6, 5, 3, 4]
* */

import java.util.HashMap;

public class LongestSubarrMajorityK {

    public static int longestSubArray(int[] a, int k) {

        // | a[i] > k | > | a[i] > k |

        int n = a.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        int count = 0;
        int ans = 0;

        for(int i=0; i<n; i++){
            count += (a[i] > k) ? 1 : (-1);

            if(count > 0){
                ans = i+1;
            } else {
                if(map.containsKey(count - 1)){
                    ans = Math.max(ans, i-map.get(count - 1));
                }
            }
            map.putIfAbsent(count, i);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 1};

        int k = 2;

        int length = longestSubArray(arr, k);

        System.out.println("Longest Subarray with Majority Greater than K :"+length);
    }
}
