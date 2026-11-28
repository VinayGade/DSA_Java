package stack.practice;

// Remove consecutive duplicates

/*
You are given string s. You need to remove the pair of duplicates.
Note: The pair should be of adjacent elements and after removing a pair
the remaining string is joined together.

Input: s = "aaabbaaccd"
Output: ad
Explanation:
Remove (aa)abbaaccd =>abbaaccd
Remove a(bb)aaccd => aaaccd
Remove (aa)accd => accd
Remove a(cc)d => ad

Input: s = "aaaa"
Output: Empty String
Explanation:
Remove (aa)aa => aa
Again removing pair of duplicates then (aa)
will be removed and we will get 'Empty String'.
* */

import java.util.Stack;

public class ConsecutiveDuplicates {

    public static String removePair(String s) {

        char[] arr = s.toCharArray();
        int n = arr.length;

        Stack<Character> stack = new Stack<>();

        stack.push(arr[0]);

        for(int i = 1; i < n; i++){

            if(!stack.isEmpty() && arr[i] == stack.peek()){
                stack.pop();
                continue;
            }else{
                stack.push(arr[i]);
            }
        }

        String result = new String("");

        if(!stack.isEmpty()){
            while(!stack.isEmpty()){
                result = stack.peek() + result;
                stack.pop();
            }
        }

        return result;
    }

    public static void main(String[] args) {

        String s = "aaabbaaccd";
        String result = removePair(s);

        System.out.println(result);
    }
}
