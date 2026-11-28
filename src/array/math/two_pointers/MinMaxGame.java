package array.math.two_pointers;

// LC 2293. Min Max Game

/*

You are given a 0-indexed integer array nums whose length is a power of 2.
Apply the following algorithm on nums:

1. Let n be the length of nums. If n == 1, end the process.
Otherwise, create a new 0-indexed integer array newNums of length n / 2.

2. For every even index i where 0 <= i < n / 2,
 assign the value of newNums[i] as min(nums[2 * i], nums[2 * i + 1]).

3. For every odd index i where 0 <= i < n / 2,
assign the value of newNums[i] as max(nums[2 * i], nums[2 * i + 1]).

4. Replace the array nums with newNums.

5. Repeat the entire process starting from step 1.

Return the last number that remains in nums after applying the algorithm.

Input: nums = [1,3,5,2,4,8,2,2]
Output: 1
Explanation: The following arrays are the results of applying the algorithm repeatedly.
First: nums = [1,5,4,2]
Second: nums = [1,4]
Third: nums = [1]
1 is the last remaining number, so we return 1.

Example 2:

Input: nums = [3]
Output: 3
Explanation: 3 is already the last remaining number, so we return 3.
* */

public class MinMaxGame {

    public static int minMaxGame(int[] arr) {

        int n = arr.length;

        if(n==1)
            return arr[0];

        if(n==2)
            return Math.min(arr[0], arr[1]);

        // 2 - pointers
        int i = 0;
        int j = 1;

        int[] minMaxArr = new int[n/2];

        int idx = 0;

        while(j < n){
            if(idx %2 == 0){
                minMaxArr[idx] = Math.min(arr[i], arr[j]);
            }else{
                minMaxArr[idx] = Math.max(arr[i], arr[j]);
            }
            idx++;
            i+=2;
            j+=2;
        }

        if(n == 1)
            return arr[0];
        return minMaxGame(minMaxArr);
    }

    public static void main(String[] args) {
        int[] arr = {1,3,5,2,4,8,2,2};

        int result = minMaxGame(arr);

        System.out.print(result);
    }
}
