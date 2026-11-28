package queue.stack;

import java.util.Stack;

public class QueueUsingStacks {

    private Stack<Long> stack1 = new Stack<>();
    private Stack<Long> stack2 = new Stack<>();

    public void pushElement(long x) {
        stack1.push(x);
    }

    public long popElement() {
        long front = transfer();
        return stack2.pop(); // remove front
    }

    public long peekElement() {
        return transfer();
    }

    public long transfer(){
        if(stack2.isEmpty()){
            while(!stack1.isEmpty()){
                stack2.push(stack1.pop());
            }
        }
        return stack2.peek();
    }

    public boolean isEmptyResult() {
        return stack1.isEmpty() && stack2.isEmpty();
    }
}
