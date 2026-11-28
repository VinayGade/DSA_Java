package stack.practice;

// Remove Outermost Parentheses

/*
You are given a valid parentheses string s
A valid parentheses string is composed of '(' and ')' that are properly balanced.

A valid parentheses string is called primitive if it cannot be split into
two smaller valid parentheses strings.

Your task is to remove the outermost parentheses from every primitive part of s
print the final result.
* */

        /*
input:
4
((()))
(()(()))
()()
((())())(()(()))

output:
(())
()(())

(())()(())

LeetCode 1021. Remove Outermost Parentheses

A valid parentheses string is either empty "", "(" + A + ")", or A + B,
 where A and B are valid parentheses strings, and + represents string concatenation.

 For example, "", "()", "(())()", and "(()(()))" are all valid parentheses strings.

 A valid parentheses string s is primitive if it is nonempty, and there does not exist a way
 to split it into s = A + B, with A and B nonempty valid parentheses strings.

 Given a valid parentheses string s, consider its primitive decomposition:
 s = P1 + P2 + ... + Pk, where Pi are primitive valid parentheses strings.

 Return s after removing the outermost parentheses of every primitive string
 in the primitive decomposition of s.

Example 1:

Input: s = "(()())(())"
Output: "()()()"
Explanation:
The input string is "(()())(())", with primitive decomposition "(()())" + "(())".
After removing outer parentheses of each part, this is "()()" + "()" = "()()()".

Example 2:

Input: s = "(()())(())(()(()))"
Output: "()()()()(())"
Explanation:
The input string is "(()())(())(()(()))", with primitive decomposition "(()())" + "(())" + "(()(()))".
After removing outer parentheses of each part, this is "()()" + "()" + "()(())" = "()()()()(())".

Example 3:

Input: s = "()()"
Output: ""
Explanation:
The input string is "()()", with primitive decomposition "()" + "()".
After removing outer parentheses of each part, this is "" + "" = "".
        * */

import java.util.Stack;

public class RemoveOutermostParentheses {

    public static String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int depth = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (depth > 0)
                    result.append(ch);
                depth++;
            } else {
                depth--;
                if (depth > 0)
                    result.append(ch);
            }
        }
        return result.toString();
    }

    public static String removeOuterParenthesesUsingStack(String s) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (!stack.isEmpty()) {
                    result.append(ch);
                }
                stack.push(ch);
            } else if (ch == ')') {
                stack.pop();
                if (!stack.isEmpty()) {
                    result.append(ch);
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String parentheses = "((())())(()(()))";

        String afterRemovingOutermost = removeOuterParentheses(parentheses);

        System.out.print(afterRemovingOutermost);
    }
}
