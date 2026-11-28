package stack.practice;

import java.util.*;

public class StackSort {

    /*
2
4
1 2 4 3
4
1 3 4 2

YES
NO
    * */

    public void sortStack(Stack<Integer> stack) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        while(!stack.isEmpty()){
            queue.offer(stack.pop());
        }
        while(!queue.isEmpty()){
            stack.push(queue.poll());
        }
    }

    // recursion

    public static void insertSorted(Stack<Integer> st, int x) {
        if (st.isEmpty() || st.peek() <= x) {
            st.push(x);
            return;
        }
        int temp = st.peek();
        st.pop();
        insertSorted(st, x);
        st.push(temp);
    }

    public void sortStackRercursive(Stack<Integer> st) {
        if (st.isEmpty())
            return;

        int x = st.peek();   // top element
        st.pop();
        sortStackRercursive(st);
        insertSorted(st, x);
    }

    public void sortStackUsingAuxiliaryStack(Stack<Integer> st) {
        Stack<Integer> auxStack = new Stack<>();

        while (!st.isEmpty()) {
            // Pop the top element from original stack
            int temp = st.pop();

            // While auxiliary stack has elements larger than temp,
            // move them back to the main stack
            while (!auxStack.isEmpty() && auxStack.peek() > temp) {
                st.push(auxStack.pop());
            }

            // Push temp into auxiliary stack
            auxStack.push(temp);
        }

        // Transfer back from auxStack to original stack so that
        // the smallest element is at the bottom and largest is at the top
        while (!auxStack.isEmpty()) {
            st.push(auxStack.pop());
        }
    }

    static boolean stackSort(int[] a, int N) {

        List< Integer > b = new ArrayList< >();
        Stack< Integer > stack = new Stack < > ();

        for (int i = 0; i < N; i++) {

            stack.push(a[i]);

// Pop from stack to B while stack is not empty and top of stack // is less than the next element in A
            while (!stack.isEmpty() && (i == N - 1 || stack.peek() < a[i + 1])) {
                b.add(stack.pop());
            }
        }

        // Pop remaining elements in stack to B
        while (!stack.isEmpty()) {
            b.add(stack.pop());
        }

        // Check if list B is sorted
        for (int i = 0; i < b.size() - 1; i++) {
            if (b.get(i) > b.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    static boolean stackSort_Optimized(int[] A, int N) {

        Stack<Integer> S = new Stack<>();
        int expected = 1;
        for (int num : A) {
            while (!S.empty() && S.peek() == expected) {
                S.pop();
                expected++;
            }
            if (num == expected)
                expected++;
            else {
                if (!S.empty() && S.peek() < num)
                    return false;
                S.push(num);
            }
        }
        return true;
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {

            int N = scanner.nextInt();
            int[] a = new int[N];

            for (int i = 0; i < N; i++)
                a[i] = scanner.nextInt();

            String sorted = stackSort(a, N) ? "YES" : "NO";
            System.out.println(sorted);
        }
    }

}
