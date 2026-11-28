package stack.practice.util;

public class StackLL {

    Node top;
    int count;
    public void push(int x){
        Node n = new Node();
        n.data = x;
        n.next = top;
        top = n;
        count++;
    }
    public void clear(){
        top = null;
        count = 0;
    }
    public int size(){
        return count;
    }
}
