package array.math;

import java.util.Scanner;

/*
Chef and Nested Parentheses

Chef is playing with a string s that contains digits, arithmetic operators, and parentheses.
He wants to find out the maximum nesting depth of parentheses in the string.

A nesting depth is the maximum number of parentheses that are open at the same time.
Chef wants you to help him calculate this.

input:
4
((1+2)+3)
(5+(6*7))
(1+(2*(3+4)))
()()()

output:
2
2
3
1
* */

public class ChefNestedParentheses {

    private static int maxNestingDepth(String s) {

        int depth = 0;
        int maxDepth = 0;

        char[] arr = s.toCharArray();
        int n = arr.length;

        for(int i=0; i<n; i++){
            if(arr[i] == '('){
                depth++;
                maxDepth = Math.max(depth, maxDepth);
            }else if(arr[i] == ')'){
                depth--;
            }
        }
        return maxDepth;
    }

    private static int maxNestingParenthesesDepth(String s) {
        int maxDepth = 0;
        int currentDepth = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                currentDepth++;
                if (currentDepth > maxDepth) {
                    maxDepth = currentDepth;
                }
            } else if (ch == ')') {
                currentDepth--;
            }
        }

        return maxDepth;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0){

            String s = scanner.next();
            int depth = maxNestingDepth(s);

            System.out.println(depth);
        }

        scanner.close();
    }
}
