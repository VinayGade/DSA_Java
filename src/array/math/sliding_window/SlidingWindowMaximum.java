package array.math.sliding_window;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/*
Sliding Window Maximum

Given:

int[] array and |array| = N and int X

Find the maximum element in each sub-array of size X

input:

3
4 2
1 2 3 4
4 3
4 3 2 1
3 1
9 7 10

output:

2 3 4
4 3
9 7 10

Explanation:

Test case 1:
x = 2
The maximum element in the subarray [1, 2] is 2.
The maximum element in the subarray [2, 3] is 3.
The maximum element in the subarray [3, 4] is 4.

Test case 2:
x = 3
The maximum element in the subarray [4 3 2] is 4.
The maximum element in the subarray [3 2 1] is 3.

Test case 3:
x = 1
The maximum element in the subarray [9] is 9.
The maximum element in the subarray [7] is 7.
The maximum element in the subarray [10] is 10.
* */
public class SlidingWindowMaximum {

    static String slidingWindowMaximum(int[] a, int n, int x) {

        Deque< Integer > deque = new ArrayDeque< >();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            while (!deque.isEmpty() && deque.peekFirst() <= (i - x)) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && a[deque.peekLast()] < a[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= (x - 1)) {
                result.append(a[deque.peekFirst()]).append(" ");
            }
        }
        // slidingWindow = result.toString().trim();
        return result.toString().trim();
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (--t >= 0) {

            int n = scanner.nextInt();
            int x = scanner.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++)
                a[i] = scanner.nextInt();

            String slidingWindow = slidingWindowMaximum(a, n, x);
            System.out.println(slidingWindow);
        }
    }
}
