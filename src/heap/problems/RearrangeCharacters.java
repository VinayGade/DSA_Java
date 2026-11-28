package heap.problems;

import java.util.*;

/*
LeetCode 767. Reorganize String (Rearrange characters)

Given a string S such that it may contain repeated lowercase alphabets.
Rearrange the characters in the string such that no two adjacent characters are same.

Example 1:

Input: s = "aab"
Output: "aba"

Example 2:

Input: s = "aaab"
Output: ""

Input:
S = geeksforgeeks
Output: 1
Explanation: egeskerskegof can be one way of
rearranging the letters.

Input:
S = bbbabaaacd
Output: 1
Explanation: abababdcab can be one way of
rearranging the letters.

Constraints:

1 <= s.length <= 500
s consists of lowercase English letters.
* */

public class RearrangeCharacters {

    static Map<Character, Integer> findCharacterFrequency(String s) {
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }
        return frequencyMap;
    }

    // Approach 1 : HashMap (Easy and efficient)

    static char findMostFrequent(Map<Character,Integer> map){

        int max = -1;
        char mostFrequent = ' ';

        for(Map.Entry<Character,Integer> entry : map.entrySet()){

            if(entry.getValue() > max){
                max = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        return mostFrequent;
    }

    public static String reorganizeString(String s) {
        int n = s.length();
        Map<Character, Integer> map = findCharacterFrequency(s);

        char mostFrequent = findMostFrequent(map);
        int maxFrequency = map.get(mostFrequent);

        // Greedy Check: If any char occurs more than half (rounded up), it's impossible
        if (maxFrequency > (n + 1) / 2) {
            return "";
        }

        char[] result = new char[n];
        int i = 0;

        // 1. Place the most frequent character first at indices 0, 2, 4...
        while (maxFrequency > 0) {
            result[i] = mostFrequent;
            i += 2;
            maxFrequency--;
        }

        // 2. Place the remaining characters
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            char ch = entry.getKey();

            // BUG FIX 1: Skip the most frequent character as it's already placed
            if (ch == mostFrequent) continue;

            int frequency = entry.getValue();
            while (frequency > 0) {
                // BUG FIX 2: If we exceed array bounds, switch to the first odd index
                if (i >= n) {
                    i = 1;
                }
                result[i] = ch;
                i += 2;
                frequency--;
            }
        }

        return new String(result);
    }

    // Approach 2 : Max Heap (Priority Queue)
    static String rearrangeCharacters(String s) {
        Map<Character, Integer> frequencyMap = findCharacterFrequency(s);

        // Max Heap based on frequency

        PriorityQueue<Map.Entry<Character, Integer>> maxHeap =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        maxHeap.addAll(frequencyMap.entrySet());

        StringBuilder result = new StringBuilder();

        Map.Entry<Character, Integer> prev = null;

        while(!maxHeap.isEmpty()){

            /*
            pop 1 character from maxHeap and add it to result string
            */

            Map.Entry<Character, Integer> current = maxHeap.poll();
            result.append(current.getKey());

            /*
            To remove already added character from maxHeap,
            decrease its frequency by 1
            */

            current.setValue(current.getValue() - 1);

            if(prev != null && prev.getValue() > 0){
                maxHeap.offer(prev);
            }
            prev = current;
        }

        // if result string length == original string length ...success

        if(result.length() == s.length()){
            return result.toString();
        }

        return "";
    }

    public static void main(String[] args) {

        String s = "geeksforgeeks";
        String replaced = rearrangeCharacters(s);
        System.out.println(replaced);

        s = "bbbabaaacd";
        replaced = reorganizeString(s);
        System.out.println(replaced);
    }

    // Approach 3 : Clean Code (using MaxHeap (PriorityQueue) and Frequencies array)

    public String reorganizeString2(String s) {
        int[] counts = countCharacterFrequencies(s);
        PriorityQueue<Character> maxHeap = buildMaxHeap(counts);

        // Optimization: Check if the most frequent char exceeds the limit early
        if (isImpossible(counts, s.length())) {
            return "";
        }

        return buildReorganizedString(maxHeap, counts);
    }

    private int[] countCharacterFrequencies(String s) {
        int[] counts = new int[26];
        for (char c : s.toCharArray()) {
            counts[c - 'a']++;
        }
        return counts;
    }

    private PriorityQueue<Character> buildMaxHeap(int[] counts) {
        // Sort characters in descending order of their frequency
        PriorityQueue<Character> maxHeap = new PriorityQueue<>(
                (a, b) -> counts[b - 'a'] - counts[a - 'a']
        );

        for (int i = 0; i < 26; i++) {
            if (counts[i] > 0) {
                maxHeap.add((char) (i + 'a'));
            }
        }
        return maxHeap;
    }

    private boolean isImpossible(int[] counts, int length) {
        int maxAllowed = (length + 1) / 2;
        for (int count : counts) {
            if (count > maxAllowed) return true;
        }
        return false;
    }

    private String buildReorganizedString(PriorityQueue<Character> maxHeap, int[] counts) {
        StringBuilder result = new StringBuilder();

        while (maxHeap.size() >= 2) {
            char first = maxHeap.poll();
            char second = maxHeap.poll();

            result.append(first);
            result.append(second);

            if (--counts[first - 'a'] > 0) maxHeap.add(first);
            if (--counts[second - 'a'] > 0) maxHeap.add(second);
        }

        if (!maxHeap.isEmpty()) {
            result.append(maxHeap.poll());
        }

        return result.toString();
    }
}
