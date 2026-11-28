package stack.practice;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Stack;

/*
Removing consecutive duplicates

You are given string s.
You need to remove the consecutive duplicates from the given string using a Stack.

Input: s = "aaaaaabaabccccccc"
Output: ababc
Explanation: The order is in the following way 6->a, 1->b, 2->a, 1->b, 7->c.
So, only one element from each group will remain and rest all are removed.
Therefore, final string will be:- ababc.

Input: s = "abbccbcd"
Output: abcbcd
Explanation: The order is in the following way 1->a, 2->b, 2->c, 1->b, 1->c, 1->d.
So, only one element from each group will remain and rest all are removed.
Therefore, final string will be:- abcbcd.
* */

public class RemoveAdjacentDuplicates {

    public static String removeConsecutiveDuplicates(String s) {

        int n = s.length();
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<n; i++){

            char ch = s.charAt(i);

            if(stack.isEmpty() || stack.peek() != ch){
                stack.push(ch);
            }
        }

        StringBuilder result = new StringBuilder();

        while(!stack.isEmpty()){
            result.insert(0, stack.peek());
            stack.pop();
        }

        return result.toString();
    }

    public String removeDuplicates(String s) {
        if(s.length() == 1)
            return s;

        Stack<Character> stack = new Stack<>();

        for(char c: s.toCharArray()){
            if(stack.isEmpty()) //empty stack push
                stack.push(c);

            else if(stack.peek() == c)// two chars are the same
                stack.pop();

            else
                stack.push(c);

        }

        //return the stack as a string
        StringBuilder unique = new StringBuilder();

        for(char c: stack)
            unique.append(c);

        return unique.toString();
    }

    // Best approach to remove adjacent duplicates

    // remove adjacent duplicates using sliding window
    public static String removeAdjacentDuplicates(String str) {
        int n = str.length();
        if (n == 0) return str;

        StringBuilder result = new StringBuilder();
        int i = 0;

        // Traverse through the string using a sliding window
        while (i < n) {
            // Add current character
            result.append(str.charAt(i));

            // Skip all consecutive duplicates
            while (i + 1 < n && str.charAt(i) == str.charAt(i + 1)) {
                i++;
            }
            i++;
        }
        return result.toString();
    }

    public static String removeAllDuplicateCharacters(String string){

        int n = string.length();
        StringBuilder result = new StringBuilder();
        int index = -2;

        for(int i = 0; i < n; i++){
            char c = string.charAt(i);
            index = string.indexOf(c, i+1);
            if(index == -1){
                result.append(c);
            }
        }
        return result.toString();
    }

    // remove all duplicate letters using sorting
    public static String removeAllDuplicateCharactersSorting(String str){

        StringBuilder sb = new StringBuilder();
        if(!str.isEmpty()) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);

            sb.append(chars[0]);
            for (int i = 1; i < chars.length; i++) {
                if (chars[i] != chars[i - 1]) {
                    sb.append(chars[i]);
                }
            }
        }
        return sb.toString();
    }

    // remove all duplicate letters using sorting
    public static String removeAllDuplicateCharactersUsingSet(String str){

        StringBuilder sb = new StringBuilder();
        Set<Character> set = new LinkedHashSet<>();

        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }
        for (Character c : set) {
            sb.append(c);
        }
        return sb.toString();
    }

    // Best Approach
    // remove all duplicate letters using Boolean array
    public static String removeDuplicatesBoolean(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        boolean[] seen = new boolean[256]; // ASCII characters (0-255)
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (!seen[c]) { // If character not seen before
                seen[c] = true;
                result.append(c);
            }
        }
        return result.toString();
    }

    // remove all duplicate letters using Java SE 8 Streams API

    public static String removeDuplicatesStream(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        // Convert to IntStream, distinct(), then collect to String
        return input.chars()
                .distinct()
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
    }

    // LeetCode 1047: Remove all adjacent duplicate characters from String

    /*
    You are given a string s consisting of lowercase English letters.
    A duplicate removal consists of choosing two adjacent and equal letters and removing them.

    We repeatedly make duplicate removals on s until we no longer can.

    Return the final string after all such duplicate removals have been made.
    It can be proven that the answer is unique.

Example 1:

Input: s = "abbaca"
Output: "ca"

Example 2:

Input: s = "azxxzy"
Output: "ay"
    * */
    public static String removeAllAdjacentDuplicates(String str) {

        int n = str.length();
        if (n == 0) return str;

        char[] sarr = str.toCharArray();

        StringBuilder result = new StringBuilder();
        int index = 0;

        for(int i=0; i<n; i++){
            char ch = sarr[i];

            if(result.length() == 0){
                result.append(ch);
            }else{
                if(result.charAt(index - 1) == ch){
                    result.deleteCharAt(index - 1);
                }else{
                    result.append(ch);
                }
            }
            index = result.length();
        }
        return result.toString();
    }

    // using Stack

    public static String removeAllConsecutiveDuplicates(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (!stack.isEmpty() && ch == stack.peek()) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }
        StringBuilder result = new StringBuilder();
        for (char c : stack) {
            result.append(c);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s = "aaaaaabaabccccccc";

        String result = removeAllDuplicateCharacters(s);

        System.out.println("Original String : "+s);

        System.out.println("\nAfter Removing all duplicates : "+result);

        String res = removeConsecutiveDuplicates(s);

        System.out.println("\nAfter Removing consecutive duplicates : "+res);

        String str = "geeksforgeeks";

        String result2 = removeAdjacentDuplicates(str);

        System.out.println("Original String : "+str);

        System.out.println("\nAfter Removing consecutive duplicates : "+result2);

        String input = "azxxzy";

        String resultAfterDeletion = removeAllAdjacentDuplicates(input);

        System.out.println("\nOriginal String : "+input);

        System.out.println("\nAfter Removing al consecutive duplicates : ");
        System.out.println(resultAfterDeletion);

        String input2 = "abbaca";

        resultAfterDeletion = removeAllConsecutiveDuplicates(input2);

        System.out.println("\nOriginal String : "+input2);

        System.out.println("\nAfter Removing al adjacent duplicates : ");
        System.out.println(resultAfterDeletion);
    }

}
