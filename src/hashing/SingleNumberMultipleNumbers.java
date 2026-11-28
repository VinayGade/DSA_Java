package hashing;

import java.util.HashMap;
import java.util.Map;

// codechef/practice/arrays

// Single number in multiple numbers

/*
in array, every number occurs exactly twice except for one number that occurs only once.
find and return that unique number.

input:

3
1
10
5
9 1 9 2 1
5
7 3 5 3 7

output:

10
2
5
* */

public class SingleNumberMultipleNumbers {

    public static int singleNumber(int[] arr) {

        Map<Integer, Boolean> map = new HashMap<>();
        int single = -1;

        // number -> isRepeated
        for(int x: arr){
            if(map.containsKey(x)){
                map.put(x, true);
            }else{
                map.put(x, false);
            }
        }

        for(Map.Entry<Integer, Boolean> entry: map.entrySet()){
            boolean visited = entry.getValue();
            if(!visited){
                single = entry.getKey();
                break;
            }
        }
        return single;
    }

    public static void main(String[] args) {

        int n = 5;

        int[] arr = {9, 1, 9, 2, 1};

        int single = singleNumber(arr);

        System.out.println(single);
    }

    // Approach 2 : XOR

    /*

Duplicates cancel out Any element appearing twice can cancel itself in certain operations that are associative and commutative, such as XOR.

XOR properties (core idea for the optimal solution):

    x ^ x = 0 → XOR of a number with itself is 0
    x ^ 0 = x → XOR of a number with 0 is the number itself
    XOR is commutative and associative, so the order of operations does not matter

if you XOR all elements of the array, the duplicates will cancel out, leaving the unique element.
    * */

    public int singleNumber2(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num; // XOR accumulates the unique number
        }
        return result;
    }
}
