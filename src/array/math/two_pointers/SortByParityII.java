package array.math.two_pointers;

// LeetCode 922. Sort Array By Parity II

/*
Given an array of integers nums, half of the integers in nums are odd, and the other half are even.

Sort the array so that whenever nums[i] is odd, i is odd, and whenever nums[i] is even, i is even.

Return any answer array that satisfies this condition.

Example 1:

Input: nums = [4,2,5,7]
Output: [4,5,2,7]
Explanation: [4,7,2,5], [2,5,4,7], [2,7,4,5] would also have been accepted.
Example 2:

Input: nums = [2,3]
Output: [2,3]
* */
public class SortByParityII {

    // Easy : 2 - pointers

    public static int[] sortArrayByParityII(int[] arr) {

        int n = arr.length;
        int i = 0;
        int j = 1;

        while(i < n && j < n){

            if(arr[i] % 2 == 0){ // even value at even position
                i+=2;
            }
            else if(arr[j] % 2 == 1){ // odd value at odd position
                j+=2;
            }
            else{
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i+=2;
                j+=2;
            }
        }
        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {4,2,5,7};

        arr = sortArrayByParityII(arr);

        System.out.println("After parity sort:\n");

        for(int x: arr){
            System.out.print(x+" ");
        }
    }
}
