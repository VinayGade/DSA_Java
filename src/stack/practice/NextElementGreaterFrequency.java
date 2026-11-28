package stack.practice;

// Next element with greater frequency

/*

Given an array arr[] of integers, for each element,
 find the first element to its right that has a higher frequency than the current element.

 If no such element exists, return -1 for that position.

 Input: arr[] = [2, 1, 1, 3, 2, 1]
Output: [1, -1, -1, 2, 1, -1]
Explanation: Frequencies: 1 → 3 times, 2 → 2 times, 3 → 1 time.
For arr[0] = 2, the next element 1 has a higher frequency → 1.
For arr[1] and arr[2], no element to the right has a higher frequency → -1.
For arr[3] = 3, the next element 2 has a higher frequency → 2.
For arr[4] = 2, the next element 1 has a higher frequency → 1.
For arr[5] = 1, no elements to the right → -1.

Input: arr[] = [5, 1, 5, 6, 6]
Output: [-1, 5, -1, -1, -1]
Explanation: Frequencies: 1 → 1 time, 5 → 2 times, 6 → 2 times.
For arr[0] and arr[2], no element to the right has a higher frequency → -1.
For arr[1] = 1, the next element 5 has a higher frequency → 5.
For arr[3] and arr[4], no element to the right has a higher frequency → -1.

* */

import java.util.*;

public class NextElementGreaterFrequency {

    public static ArrayList<Integer> nextFreqGreater(int[] arr) {

        int n = arr.length;

        ArrayList<Integer> result = new ArrayList<Integer>();

        Map<Integer, Integer> frequencies = findFrequencies(arr);

        Stack<Integer> stack = new Stack<>();

        // iterate array from right to left

        for(int i = (n-1); i>=0; i--){
            while(!stack.isEmpty() &&
                    frequencies.get(arr[i]) >= frequencies.get(stack.peek())){
                stack.pop();
            }
            if(stack.isEmpty()){
                result.add(-1);
            }else{
                result.add(stack.peek());
            }
            /*
            int count = stack.isEmpty() ? -1 : stack.peek();
            result.add(count);
            */
            stack.push(arr[i]);
        }
        Collections.reverse(result);
        return result;
    }

    static Map<Integer, Integer> findFrequencies(int[] arr){

        Map<Integer, Integer> map = new HashMap<>();

        for(int x: arr){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 1, 3, 2, 1};

        List<Integer> result = nextFreqGreater(arr);

        System.out.println("Next Frequency Greater element:");

        for(int x: result){
            System.out.print(x+" ");
        }
    }
}
