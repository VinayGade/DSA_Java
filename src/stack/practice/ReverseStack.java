package stack.practice;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseStack {

    // Recursive Approach

    public void reverse(Stack<Integer> stack){

        if(stack.isEmpty())
            return;
        int top = stack.pop();
        reverse(stack);
        pushAtBottom(stack, top);
    }

     void pushAtBottom(Stack<Integer> stack, int data){

        if(stack.isEmpty()) {
            stack.push(data);
            return;
        }

        int top = stack.pop();
        pushAtBottom(stack, data);
        stack.push(top);
    }

    // Approach 2: using Queue

    public static Stack<Integer> reverseIntegerStack(Stack<Integer> inputStack) {
        Queue<Integer> queue = new LinkedList<>();
        while (!inputStack.isEmpty()) {
            queue.offer(inputStack.pop());
        }
        while (!queue.isEmpty()) {
            inputStack.push(queue.poll());
        }
        return inputStack;
    }

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Input stack elements");

        for(int x: stack){
            System.out.print(x+" ");
        }

        System.out.println("\ntop of the stack ="+stack.peek());

        ReverseStack reverseStack = new ReverseStack();

        reverseStack.reverse(stack);

        System.out.println("\nAfter Reverse stack elements");

        System.out.println("\ntop of the stack ="+stack.peek());

        while(!stack.isEmpty()){
            System.out.print(stack.peek()+" ");
            stack.pop();
        }

        // 1, 2, 3, 4, 5, 6, 7, 8, 9

        Stack<Integer> stack2 = new Stack<>();

        stack2.push(1);
        stack2.push(2);
        stack2.push(3);
        stack2.push(4);

        stack2.push(5);
        stack2.push(6);
        stack2.push(7);
        stack2.push(8);

        stack2.push(9);

        System.out.println("\nInput stack elements");

        for(int y: stack2){
            System.out.print(y+" ");
        }

        System.out.println("\ntop of the stack ="+stack2.peek());

        Stack<Integer> reversed = reverseIntegerStack(stack2);

        System.out.println("\nAfter Reverse stack elements");

        System.out.println("\ntop of the stack ="+reversed.peek());

        while(!reversed.isEmpty()){
            System.out.print(reversed.peek()+" ");
            reversed.pop();
        }


    }
}
