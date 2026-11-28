package hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
LeetCode 128: Longest Consecutive Sequence

Given an unsorted array of integers nums,
return the length of the longest consecutive elements sequence.

Example 1:

Input: nums = [100,4,200,1,3,2]
Output: 4
Explanation: The longest consecutive elements sequence is [1, 2, 3, 4].
Therefore its length is 4.
Example 2:

Input: nums = [0,3,7,2,5,8,4,6,0,1]
Output: 9

* */

public class LongestConsecutiveSequence {

    static int longestConsecutive(int[ ] a){

        int longestLength = 0;
        Map<Integer, Boolean> visitor = new HashMap<>();

        for(int k: a){
            visitor.put(k, false);
        }

        for(int x: a){
            int maxLength = 1;
            // check in forward direction
            int next = x+1;
            while(visitor.containsKey(next) && !visitor.get(next)){
                maxLength++;
                visitor.put(next, true);
                // move to next number
                next++;
            }
            //check in reverse direction
            int prev = x-1;
            while(visitor.containsKey(prev) && !visitor.get(prev)){
                maxLength++;
                visitor.put(prev, true);
                // move to prev number
                prev--;
            }
            longestLength = Math.max(longestLength, maxLength);
        }
        return longestLength;
    }

    // Returns length of the longest consecutive subsequence (order doesn't matter).
    public int longestConsecutiveSubSequence(int[] arr) {
        if (arr == null || arr.length == 0) return 0;

        Set<Integer> set = new HashSet<>();
        for (int x : arr) set.add(x);  // remove duplicates

        int best = 0;
        for (int x : set) {
            // start only if x has no predecessor -> x is the head of a run
            if (!set.contains(x - 1)) {
                int cur = x;
                int len = 1;
                while (set.contains(cur + 1)) {
                    cur++;
                    len++;
                }
                best = Math.max(best, len);
            }
        }
        return best;
    }

    public int longestConsecutiveSequence(int[] arr) {

        if(arr.length == 0 || arr == null)
            return 0;

        Set<Integer> set = new HashSet<>();

        for(int x: arr){
            set.add(x);
        }

        int best = 0;

        for(int x: set){
            if(!set.contains(x-1)){
                int current = x;
                int length = 1;

                while(set.contains(current + 1)){
                    current++;
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[] nums = {0,3,7,2,5,8,4,6,0,1};
        int longestConsecutiveLength = longestConsecutive(nums);
        System.out.println("Length of longestConsecutive sequence = "+longestConsecutiveLength);
    }
}
