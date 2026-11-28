package array.math;

// Check if the array is sorted
// LC 1752. Check if Array Is Sorted and Rotated
/*
Given an array nums, return true if the array was initially sorted in non-decreasing order and
then rotated any number of times (including zero). Otherwise, return false.

Rotation means that some prefix of the array is moved to the end
while maintaining the relative order of all elements.

Duplicates are allowed in the array.

Note:
A is the original sorted array and it is rotated by k positions,
the resulting array B satisfies:

B[i] = A[(i+k) % A.length]

 for every valid index i.

input:
 7
6 7 1 2 3 4 5

output:
true

input:
5
2 3 4 5 1

output:
true

Input: nums = [3,4,5,1,2]
Output: true

Input: nums = [2,1,3,4]
Output: false

Input: nums = [1,2,3]
Output: true

* */
public class SortedArr {

    // TODO: partially correct code... need to be improved
    public static boolean isSorted(int[] arr) {

        boolean flag = true;
        int n = arr.length;
        int count = 0;
        int i = 0;
        while(i < (n-1)){
            if(arr[i] > arr[i+1]){
                flag = false;
                if(count >= 1){
                    break;
                }
                count++;
            }else{
                if(!flag){
                    flag = true;
                }
            }
            i++;
        }
        return flag;
    }

    // Optimized approach : B[i] = A[(i+k) % A.length]
    public boolean check(int[] arr) {
        int n = arr.length;
        int count = 0;

        for(int i = 0; i < n; i++){
            if(arr[i] > arr[(i+1) % n]){
                count++;
            }
        }
        return count <= 1;
    }

    public boolean checkIfSorted(int[] nums) {
        int count = 0;
        int n = nums.length;
        for(int i = 0; i < n -1; i++){
            if(nums[i] > nums[i+1])
                count++;
        }

        if(count == 0)
            return true;
        else if(count > 1)
            return false;
        else{
            if(nums[0] >= nums[n-1])
                return true;
            else
                return false;
        }
    }

    public static void main(String[] args) {

        int[] arr = {6, 7, 1, 2, 3, 4, 5};

        boolean sorted = isSorted(arr);

        System.out.println(sorted ? "Sorted" : "Not Sorted");
    }
}
