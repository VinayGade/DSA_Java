package stack.practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

// LC 316. Remove Duplicate Letters
/*
Given a string s, remove duplicate letters so that every letter appears once and only once.
You must make sure your result is the smallest in lexicographical order among all possible results.

Example 1:

Input: s = "bcabc"
Output: "abc"
Example 2:

Input: s = "cbacdcbc"
Output: "acdb"
* */
public class RemoveDuplicateLetters {

    // Approach 1: HashMap
    // incorrect ... doesn't generate result in the smallest in lexicographical order
    public String removeDuplicateLettersFromString(String s) {

        char[] sarr = s.toCharArray();
        Map<Character, Integer> map = findFrequency(sarr);

        Set<Map.Entry<Character, Integer>> entrySet =
                map.entrySet();
        char[] solution = new char[entrySet.size()];
        int i=0;
        for(Map.Entry<Character, Integer> entry: entrySet) {
            solution[i] = Character.valueOf(entry.getKey());
            i++;
        }
        return String.valueOf(solution);
    }

    Map<Character, Integer> findFrequency(char[] sarr){

        Map<Character, Integer> map = new HashMap<Character, Integer>();
        for(char c: sarr){
            map.put(c, map.getOrDefault(c, 0)+ 1);
        }
        return map;
    }

    // approach 2: Stack + Greedy Approach (O(n))

    static String removeDuplicateLetter(String s) {
        int[] lastIndex = new int[26]; // last occurrence of each character
        boolean[] seen = new boolean[26]; // whether a char is already in stack

        // Step 1: Record last occurrence of each character
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        Stack<Character> stack = new Stack<>();

        // Step 2: Iterate string
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // If already in stack, skip
            if (seen[c - 'a']) continue;

            // Maintain lexicographical order
            while (!stack.isEmpty() &&
                    c < stack.peek() &&
                    lastIndex[stack.peek() - 'a'] > i) {
                seen[stack.pop() - 'a'] = false;
            }

            stack.push(c);
            seen[c - 'a'] = true;
        }

        // Step 3: Build result
        StringBuilder sb = new StringBuilder();
        for (char c : stack) {
            sb.append(c);
        }
        return sb.toString();
    }

    // approach 3:  Recursive Greedy Approach (O(26·n))
    static String removeDuplicateLetters(String s) {

        if (s.length() == 0)
            return "";if (s.length() == 0)
            return "";

        int[] count = new int[26];
        for (char c : s.toCharArray())
            count[c - 'a']++;

        int pos = 0; // position of smallest lexicographic char
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < s.charAt(pos))
                pos = i;
            if (--count[s.charAt(i) - 'a'] == 0)
                break;
        }
        char smallest = s.charAt(pos);
        String next = s.substring(pos + 1).replaceAll("" + smallest, "");
        return smallest + removeDuplicateLetters(next);
    }

    public static void main(String[] args) {

        String s = "cbacdcbc";
        String result = removeDuplicateLetter(s);
        System.out.println(result);
    }
}
