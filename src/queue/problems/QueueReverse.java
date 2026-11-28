package queue.problems;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class QueueReverse {

    // reverse queue using stack
    public static void reverseQueue(Queue<Integer> q) {

        Stack<Integer> stack = new Stack<>();
        while(!q.isEmpty()){
            stack.push(q.poll());
        }
        while(!stack.isEmpty()){
            q.offer(stack.pop());
        }
    }

    // approach 2 : Recursion
    public static void reverseQ(Queue<Integer> q) {
        // code here
        if (q.isEmpty())
            return;

        Integer num = q.remove();
        reverseQueue(q);
        q.add(num);
    }

    public static void main(String[] args) {


        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(5);
        queue.add(10);
        queue.add(15);
        queue.add(20);
        queue.add(25);

        reverseQueue(queue);

        System.out.println("Reverse queue:");

        for(int x: queue){
            System.out.print(x+" ");
        }

        Queue<Integer> queue2 = new ArrayDeque<>();
        queue2.add(1);
        queue2.add(2);
        queue2.add(3);
        queue2.add(4);
        queue2.add(5);

        reverseQueue(queue2);

        System.out.println("Reverse queue2:");

        for(int x: queue2){
            System.out.print(x+" ");
        }
    }
}
