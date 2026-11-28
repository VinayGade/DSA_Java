package search.practice;

/*
Perfect Root Finder

Chef is playing with numbers and came across an interesting problem.
 Given two positive integers N and M, Chef wants to find an integer X
 such that when X is raised to the power of N, it equals M.

 Formally, find an integer X satisfying;

 X^N = M

 If no such integer exists, output -1.

 input:
 4
2 16
5 243
3 10
6 729

output:
4
3
-1
3

Explanation:
Test case 1: N = 2, M = 16 ? 4^2 = 16 ? output 4
Test case 2: N = 5, M = 243 ? 3^5 = 243 ? output 3
Test case 3: N = 3, M = 10 ? no integer cube root for 10 ? output -1
Test case 4: N = 6, M = 729 ? 3^6 = 729 ? output 3
* */

import java.util.Scanner;

public class RootFinder {

    static int nthRoot(int n, int m) {

        int low = 1;
        int high = m;

        while(low <= high){
            int mid = low + (high - low) / 2;

            long value = power(mid, n, m);

            if(value == m)
                return mid;
            else if(value < m)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    static long power(int base, int exp, int limit){

        long result = 1;

        for(int i=0; i<exp; i++){
            result *= base;
            if(result > limit)
                return result;
        }
        return result;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0){
            int n = scanner.nextInt();
            int m = scanner.nextInt();

            int x = nthRoot(n, m);
            System.out.println( x + " ^ " + n + " = "+m);
        }
    }
}
