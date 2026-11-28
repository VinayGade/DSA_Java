package array.math.two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// codechef/practice/course/arrays/

// Zero Sum Triplets

/*

Chef is arranging dishes on a table.
Each dish has a number (positive, negative, or zero).

Chef wants to know:
Can we pick any 3 different dishes such that their total is exactly 0?

Your task is to find all such unique triplets.

A valid triplet contains 3 different numbers from the array.
The same triplet should not repeat.
Print each triplet in non-decreasing order.
If no triplet exists, print -1.

input
5
2 -2 0 1 -1

output:
-2 0 2
-1 0 1

Input:
4
5 -3 -2 1

output:
-3 -2 5

Input:
4
1 2 3 4

output:
-1
* */

public class ZeroSumTriplet {

    public static List<List<Integer>> findZeroSumTriplets(int[] arr) {

        int n = arr.length;
        Arrays.sort(arr);
        List<List<Integer>> result = new ArrayList<>();

        for(int i=0; i<(n-2); i++){

            if(i>0 && arr[i] == arr[i-1])
                continue;

            int left = i+1;
            int right = n-1;

            while(left < right){

                int sum = arr[left] + arr[right] + arr[i];

                if(sum == 0){
                    result.add(Arrays.asList(arr[i], arr[left], arr[right]));

                    while(left < right && arr[left] == arr[left+1]){
                        left++;
                    }
                    while(left < right && arr[right] == arr[right-1]){
                        right--;
                    }
                    left++;
                    right--;

                } else if(sum < 0){
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {

        int[] arr = {2, -2, 0, 1, -1};
        int n = 5;

        List<List<Integer>> triplets = findZeroSumTriplets(arr);

        for(List<Integer> triplet : triplets){
            System.out.println(triplet);
        }
    }
}
