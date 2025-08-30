package stack.practice;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class PreviousSmallerElements {

    /*
    This problem is very similar to next Greater Element

input:
3
5
4 5 2 10 8
3
3 2 1
4
1 2 3 4

output:
-1 4 -1 2 2
-1 -1 -1
-1 1 2 3
    * */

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

    static int[] previousSmallerElement(int[] A, int N){

        int[] result = new int[N];
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<N; i++){
            while(!stack.isEmpty() && A[stack.peek()] >= A[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i] = -1;
            }else{
                result[i] = A[stack.peek()];
            }
            stack.push(i);
        }
        return result;
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int T = scanner.nextInt();

        while(--T >= 0) {
            int N = scanner.nextInt();
            int[] a = new int[N];

            for(int i=0; i<N; i++) {
                a[i] = scanner.nextInt();
            }

            int[] result = previousSmallerElement(a, N);

            for (int j = 0; j < N; j++) {
                System.out.print(result[j]+" ");
            }
            System.out.println();
        }
    }
}
