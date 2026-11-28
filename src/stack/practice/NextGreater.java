package stack.practice;

/*
Next Greater Element

Given an array arr[ ] of integers, the task is to find the next greater element
for each element of the array in order of their appearance in the array.
Next greater element of an element in the array is the nearest element on the right
which is greater than the current element.

If there does not exist next greater of current element,
then next greater element for current element is -1.

 For example, next greater of the last element is always -1.

 Input: arr[] = [1, 3, 2, 4]
Output: [3, 4, 4, -1]
Explanation: The next larger element to 1 is 3, 3 is 4, 2 is 4 and for 4, since it doesn't exist, it is -1.

Input: arr[] = [6, 8, 0, 1, 3]
Output: [8, -1, 1, 3, -1]
Explanation: The next larger element to 6 is 8, for 8 there is no larger elements hence it is -1, for 0 it is 1 ,
for 1 it is 3 and then for 3 there is no larger element on right and hence -1.

Input: arr[] = [6, 8, 0, 1, 3]
Output: [8, -1, 1, 3, -1]
Explanation: The next larger element to 6 is 8, for 8 there is no larger elements hence it is -1, for 0 it is 1 ,
for 1 it is 3 and then for 3 there is no larger element on right and hence -1.

Input: arr[] = [50, 40, 30, 10]
Output: [-1, -1, -1, -1]
Explanation: There is no greater element for any of the elements in the array, so all are -1.

* */

// Mountain Peak ... same problem

/*
You are given a list of integers  heights representing the heights of n mountain peaks
For each peak, you need to find the height of the next higher peak that comes after it in the list.
If there is no higher peak after a given peak, return -1 for that peak.

input:
4
6 5 3 6

output:
-1 6 6 -1

Constraints:

1 ≤ n ≤ 100000
0 ≤ heights[i] ≤ 1000000
* */
import java.util.ArrayList;
import java.util.Stack;

public class NextGreater {

    static ArrayList<Integer> nextGreaterElement(int[] arr) {

        int n = arr.length;

        ArrayList<Integer> nextGreater = new ArrayList<>();

        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<n; i++){
            nextGreater.add(-1);
        }

        // traverse array from end to start

        for(int i = (n-1); i>=0; i--){

            //pop all elements from stack that are
            //less than or equal to current element

            while(!stack.isEmpty() && stack.peek() <= arr[i]){
                stack.pop();
            }

            //if stack is not empty
            // top of stack = next greater element
            if(!stack.isEmpty()){
                nextGreater.set(i, stack.peek());
            }

            stack.push(arr[i]);
        }
        return nextGreater;
    }


    public static void main(String[] args) {

        int[] arr = {6, 8, 0, 1, 3};

        int n = arr.length;

        ArrayList<Integer> result = nextGreaterElement(arr);

        for(int x: result){
            System.out.print(x + " ");
        }
    }
}
