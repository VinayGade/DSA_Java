package array.math.two_pointers;

import java.util.Scanner;

// Chef and String

// https://www.codechef.com/practice/course/dsa-challenges/DSAMONDAY12P/problems/XYSTRPP
/*
students standing in a row and numbered 1 to N from left to right.
You are given a string S with length N
where for each valid i ,
 the ith  character of S is 'x' if the ith student is a girl or
 the ith  character of S is 'y' if the ith student is a boy.
Students standing next to each other in the row are friends.

The students are asked to form pairs for a dance competition.
Each pair must consist of a boy and a girl.
 Two students can only form a pair if they are friends.
  Each student can only be part of at most one pair.

  What is the maximum number of pairs that can be formed?

  input:
  3
xy
xyxxy
yy

output:
1
2
0

* */

public class ChefAndString {

    public static int findMaximumPairs(String s) {

        char[] arr = s.toCharArray();

        int n = arr.length;

        boolean[] visited = new boolean[n];

        if (n < 2)
            return 0;

        else if (n == 2){
            if (arr[0] != arr[1])
                return 1;
            else return 0;
        }
        else {
            int count = 0;
            int i = 0;
            int j = 1;
            while (j < n) {
                if (!visited[i] && arr[i] != arr[j]) {
                    count++;
                    visited[j] = true;
                }
                i++;
                j++;
            }
            return count;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0){
            String students = scanner.next();
            int pairsCount = findMaximumPairs(students);
            System.out.println("\nNumber of pairs = "+pairsCount);
        }
    }

    public int findMaximumPairsCount(String s) {
        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i > 0) {
                if ((s.charAt(i) == 'x' && s.charAt(i - 1) == 'y') ||
                        (s.charAt(i) == 'y' && s.charAt(i - 1) == 'x')) {
                    c++;
                    i++; // skip next character
                }
            }
        }
        return c;
    }
}
