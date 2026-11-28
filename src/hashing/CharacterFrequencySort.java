package hashing;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

// LeetCode 451. Sort Characters By Frequency

// Chef and Character Frequency Sort

/*
Rearrange all the characters of a given string S in decreasing order of their frequency.
If two characters have the same frequency, sort them in lexicographical (ASCII) order.

input: CookBook
output: ooookkBC

input: aabbbcddd
output: bbbdddaac

Input: s = "tree"
Output: "eert"

Input: s = "cccaaa"
Output: "aaaccc"

Input: s = "Aabb"
Output: "bbAa"
* */
public class CharacterFrequencySort {

    public static String sortByFrequency(String s) {

        char[] arr = s.toCharArray();

        Map<Character, Integer> frequencyMap = findFrequency(arr);

        /*
        // way 1:
        List<Map.Entry<Character, Integer>> frequencies =
                new ArrayList<>();

        frequencies.addAll(frequencyMap.entrySet());
         */

        // way 2:

        List<Map.Entry<Character, Integer>> frequencies =
                new ArrayList<>(frequencyMap.entrySet());

        // way 1:
        /*
        frequencies.sort((entry1, entry2) ->
                entry2.getValue() - entry1.getValue());
        */

        // way 2:
        Collections.sort(frequencies, (entry1, entry2) ->
                entry2.getValue() - entry1.getValue());

        StringBuilder result = new StringBuilder();

        for(Map.Entry<Character, Integer> e: frequencies){
            char c = e.getKey();
            int f = e.getValue();
            while( f > 0){
                result.append(c);
                f--;
            }
        }
        return result.toString();
    }

    // Approach 2: Optimized using Map and List
    public static String sortByFrequency_Optimised(String s) {

        char[] arr = s.toCharArray();

        // Count frequency of each character
        Map<Character, Integer> freq = findFrequency(arr);

        // Convert map to list of characters
        List<Character> chars = new ArrayList<>(freq.keySet());

        // Sort by frequency (descending), then lexicographical (ascending)
        chars.sort((a, b) -> {
            int fa = freq.get(a);
            int fb = freq.get(b);
            if (fa != fb) {
                return fb - fa; // higher frequency first
            }
            return a - b; // lexicographical order if equal frequency
        });

        // Build result string
        StringBuilder result = new StringBuilder();
        for (char c : chars) {
            int count = freq.get(c);
            for (int i = 0; i < count; i++) {
                result.append(c);
            }
        }

        return result.toString();
    }

    static Map<Character, Integer> findFrequency(char[] arr){
        Map<Character, Integer> map = new HashMap<>();
        for(char c: arr){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        return map;
    }

    // Approach 4: Heap (priority Q)

    static String frequencySort(String s) {
        char[] arr = s.toCharArray();
        Map<Character, Integer> freq = findFrequency(arr);

        PriorityQueue<Map.Entry<Character, Integer>> maxHeap = new PriorityQueue<>((a, b) ->
                b.getValue() - a.getValue());

        maxHeap.addAll(freq.entrySet());

        StringBuilder sb = new StringBuilder();

        while(!maxHeap.isEmpty()){
            Map.Entry<Character, Integer> entry = maxHeap.poll();
            char c = entry.getKey();
            int f = entry.getValue();

            for(int i=0; i<f; i++){
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // Approach 5: most optimised approach: bucket (Java 11)
    /*
    public static String sortByFrequencyOptimized(String s) {
        int[] freq = new int[128]; // ASCII

        // Count frequencies
        for (char c : s.toCharArray()) {
            freq[c]++;
        }

        // Bucket: index = frequency
        List<Character>[] buckets = new List[s.length() + 1];
        for (int i = 0; i < 128; i++) {
            if (freq[i] > 0) {
                int f = freq[i];
                if (buckets[f] == null) {
                    buckets[f] = new ArrayList<>();
                }
                buckets[f].add((char) i);
            }
        }

        // Build result
        StringBuilder sb = new StringBuilder();
        for (int i = buckets.length - 1; i > 0; i--) {
            if (buckets[i] != null) {
                for (char c : buckets[i]) {
                    sb.append(String.valueOf(c).repeat(i));
                }
            }
        }

        return sb.toString();
    }
     */

    // Approach 6: Java 11: Functional Programming
    /*
    public static String sortByFrequencyFP(String s) {
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())
                )
                .map(e -> String.valueOf(e.getKey()).repeat(e.getValue().intValue()))
                .collect(Collectors.joining());
    }*/


    public static void main(String[] args) {
        String s = "CookBook";
        String sorted = sortByFrequency(s);
        System.out.println(sorted);
    }
}
