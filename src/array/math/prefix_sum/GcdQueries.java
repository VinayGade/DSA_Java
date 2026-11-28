package array.math.prefix_sum;

import java.util.Scanner;

/*

        Gcd Queries

        You are given an array A of integers of size N.
        You will be given Q queries where each query is represented by two integers L, R.

        You have to find the gcd(Greatest Common Divisor) of the array
        after excluding the part from range L to R inclusive (1 Based indexing).

        You are guaranteed that after excluding the part of the array remaining array is non empty.

        input:
        1
        3 3
        2 6 9
        1 1
        2 2
        2 3

        output:
        3
        1
        2

        Explanation:

        The given array is [2, 6, 9]

        On excluding the range [1, 1] the remaining elements are [ 6, 9]
        GCD of 6, 9 = 3

*/

public class GcdQueries {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        while(t-- > 0){
            //String[] nums = scanner.nextLine().split();
            int n = scanner.nextInt();
            int q = scanner.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++){
                a[i] = scanner.nextInt();
            }
            int[] suffix = gcdSuffix(a, n);
            int[] prefix = gcdPrefix(a, n);
            for(int j = 0; j < q; j++){
                int l = scanner.nextInt();
                int r = scanner.nextInt();  // 1 - based indexing
                l--;
                r--;  // 0 - based indexing
                int result = gcdQueries(prefix, suffix, l, r, n);
                System.out.println(result);
            }
        }
        scanner.close();
    }

    /*
    static int gcdQueries(int[] prefix, int[] suffix, int l, int r, int n){
        int result = 0;
        if(l == 0){
            if(r == n - 1){
                return result;
            }else{
                result = suffix[r+1];
            }
        }else{
            if(r == n - 1){
                result = prefix[l-1];
            }else{
                result = gcd(prefix[l-1], suffix[r+1]);
            }
        }
        return result;
    }*/

    static int gcdQueries(int[] prefix, int[] suffix, int l, int r, int n) {
        if (l == 0) {
            return suffix[r + 1];
        }
        if (r == n - 1) {
            return prefix[l - 1];
        }
        return gcd(prefix[l - 1], suffix[r + 1]);
    }

    static int gcd(int x, int y){
        if(y == 0)
            return x;
        return gcd(y, x % y);
    }

    static int[] gcdSuffix(int[] a, int n){
        int[] suffix = new int[n];
        suffix[n - 1] = a[n - 1];
        for(int i = n - 2; i >= 0; i--){
            suffix[i] = gcd(suffix[i+1], suffix[i]);
        }
        return suffix;
    }

    static int[] gcdPrefix(int[] a, int n){
        int[] prefix = new int[n];
        prefix[0] = a[0];
        for(int i = 1; i < n; i++){
            prefix[i] = gcd(prefix[i-1], prefix[i]);
        }
        return prefix;
    }
}
