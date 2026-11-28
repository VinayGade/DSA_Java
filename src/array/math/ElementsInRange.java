package array.math;

// Elements in the Range

/*
Given an array arr[] containing distinct positive integers, and two integers start and end
defining a range.
Determine if the array contains all elements within inclusive range [start, end].

Note: If the array contains all elements in the given range return true otherwise return false.

Input: start = 2, end = 5, arr[] =  [1, 4, 5, 2, 7, 8, 3]
Output: true
Explanation: All integers within the range [2, 5] are 2, 3, 4, and 5, and all of them are present in the array.
Therefore, the answer is true for this test case.

Input: start = 2, end = 6, arr[] = [1, 4, 5, 2, 7, 8, 3]
Output: false
Explanation: The array does not contain 6; hence, it does not contain all the elements in the range [2, 6].
Therefore, the output is false.
* */
public class ElementsInRange {

    public static boolean checkElements(int start, int end, int[] arr) {

        // expected count of numbers in range
        int range = end - start + 1;

        int count = 0; // actual count of numbers in range

        for(int x: arr){
            if(x <= end && x >= start){
                count++;
            }
        }

        return count == range;
    }

    public static void main(String[] args) {

        int[] arr={1, 4, 5, 2, 7, 8, 3};
        int start = 2, end = 5;

        boolean result = checkElements(start, end, arr);

        System.out.println(result);
    }
}
