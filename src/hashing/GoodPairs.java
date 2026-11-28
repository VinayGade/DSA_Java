package hashing;

/*
LeetCode 1512. Number of Good Pairs

Given an array of integers nums, return the number of good pairs.
A pair (i, j) is called good if nums[i] == nums[j] and i < j.

Constraints:

1 <= nums.length <= 100
1 <= nums[i] <= 100

Example 1:

Input: nums = [1,2,3,1,1,3]
Output: 4
Explanation: There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
Example 2:

Input: nums = [1,1,1,1]
Output: 6
Explanation: Each pair in the array are good.
Example 3:

Input: nums = [1,2,3]
Output: 0
* */

import java.util.HashMap;
import java.util.Map;

public class GoodPairs {

    public static int numIdenticalPairs(int[] arr) {
        Map<Integer, Integer> map = findFrequency(arr);
        int count = 0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int frequency = entry.getValue();
            if(frequency > 1){
                count += frequency * (frequency - 1) / 2;
            }
        }
        return count;
    }

    public static Map<Integer, Integer> findFrequency(int[] arr){
        Map<Integer, Integer> map = new HashMap<>();
        for(int x: arr){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        return map;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,1,1,3};

        int count = numIdenticalPairs(arr);

        System.out.print(count);
    }

    public static int countGoodPairs(int[] arr){

        /*
Constraints:

1 <= nums.length <= 100
1 <= nums[i] <= 100
        * */

        int result = 0;
        int[] countArr = new int[101];

        for(int x: arr){
            countArr[x]++;
        }

        for(int count: countArr){
            count = count * (count - 1) / 2;
            result += count;
        }

        return result;
    }
}
