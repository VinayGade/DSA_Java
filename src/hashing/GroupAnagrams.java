package hashing;

import java.util.*;
import java.util.stream.Collectors;

//Leetcode 49. Group Anagrams
/*
Given an array of strings strs, group the anagrams together.
You can return the answer in any order.

eg.
Input: strs = ["eat","tea","tan","ate","nat","bat"]
Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

* */

/*
input
strs =
["aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa","aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab"]

output:
[["aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa","aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab"]]

expected:
[["aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab"],["aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"]]
* */


public class GroupAnagrams {

    // Brute-Force Approach: HashMap
    public List<List<String>> groupAnagrams_Brute_Force(String[] strings) {
        int n = strings.length;
        if(n <= 1){
            List<List<String>> group = new ArrayList<>();
            List<String> list = new ArrayList<>();
            list.add(strings[0]);
            group.add(list);
            return group;
        }
        List<List<String>> anagramGroups = new ArrayList<>();
        Map<String, List<String>> groupedAnagrams = new HashMap<>();
        for(String word: strings){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedChars = new String(chars);
            Map<Character, Integer> frequencyMap = findFrequency(word);
            if(!groupedAnagrams.containsKey(sortedChars)){
                List<String> anagrams = new ArrayList<>();
                anagrams.add(word);
                groupedAnagrams.put(sortedChars, anagrams);
            }else{
                List<String> anagrams = groupedAnagrams.get(sortedChars);
                anagrams.add(word);
                groupedAnagrams.put(sortedChars, anagrams);
            }
        }
        for(Map.Entry<String, List<String>> entry: groupedAnagrams.entrySet()){
            List<String> anagramGroup = entry.getValue();
            anagramGroups.add(anagramGroup);
        }
        return anagramGroups;
    }

    Map<Character, Integer> findFrequency(String word){
        Map<Character, Integer> frequencies = new HashMap<>();
        for(char c: word.toCharArray()){
            frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
        }
        return frequencies;
    }

    /*
     More Efficient Approach: Optimizations in Brute Force approach
     Without computing frequency of characters in words
     Preferred Approach
     */
    public static List<List<String>> groupAnagrams_Optimised_Brute_Force(String[] strings) {
        int n = strings.length;
        if(n <= 1){
            List<List<String>> group = new ArrayList<>();
            List<String> list = new ArrayList<>();
            list.add(strings[0]);
            group.add(list);
            return group;
        }
        List<List<String>> anagramGroups = new ArrayList<>();
        Map<String, List<String>> groupedAnagrams = new HashMap<>();
        for(String word: strings){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedChars = new String(chars);
            if(!groupedAnagrams.containsKey(sortedChars)){
                List<String> anagrams = new ArrayList<>();
                anagrams.add(word);
                groupedAnagrams.put(sortedChars, anagrams);
            }else{
                List<String> anagrams = groupedAnagrams.get(sortedChars);
                anagrams.add(word);
                groupedAnagrams.put(sortedChars, anagrams);
            }
        }
        for(String key: groupedAnagrams.keySet()){
            anagramGroups.add(groupedAnagrams.get(key));
        }
        /*
        for(Map.Entry<String, List<String>> entry: groupedAnagrams.entrySet()){
            List<String> anagramGroup = entry.getValue();
            anagramGroups.add(anagramGroup);
        }
         */
        return anagramGroups;
    }

    // More readable code

    public static List<List<String>> groupAnagrams_Readable(String[] strings) {
        Map<String, List<String>> anagramGroups = new HashMap<>();

        for (String word : strings) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedWord = new String(chars);

            if (!anagramGroups.containsKey(sortedWord)) {
                anagramGroups.put(sortedWord, new ArrayList<>());
            }

            anagramGroups.get(sortedWord).add(word);
            /*
            List<String> anagrams = anagramGroups.get(sortedWord);
            anagrams.add(word);
            anagramGroups.put(sortedWord, anagrams);
             */
        }

        return new ArrayList<>(anagramGroups.values());
    }

    // The Perfect code

    public static List<List<String>> groupAnagrams_Readable_Java_9(String[] strings) {
        Map<String, List<String>> anagramGroups = new HashMap<>();
        for (String word : strings) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);
            if (anagramGroups.containsKey(sortedKey))
                anagramGroups.get(sortedKey).add(word);
            else{
                //anagramGroups.put(sortedKey, new ArrayList<>(List.of(word))); // Java 9
                anagramGroups.put(sortedKey, new ArrayList<>(Arrays.asList(word))); // Java 8
            }
        }
        return new ArrayList<>(anagramGroups.values());
    }


    public static List<List<String>> groupAnagrams_Accurate(String[] strings) {
        int n = strings.length;
        if(n <= 1){
            List<List<String>> group = new ArrayList<>();
            if(n == 0)
                return group;
            group.add(Arrays.asList(strings[0]));
            return group;
        }
        List<List<String>> anagramGroups = new ArrayList<>();
        Map<String, List<String>> groupedAnagrams = new HashMap<>();
        for(String word: strings){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);
            if(groupedAnagrams.containsKey(sortedKey)){
                groupedAnagrams.get(sortedKey).add(word);
            }else{
                List<String> list = new ArrayList<>();
                list.add(word);
                groupedAnagrams.put(sortedKey, list);
            }
        }
        for(String key: groupedAnagrams.keySet()){
            anagramGroups.add(groupedAnagrams.get(key));
        }
        return anagramGroups;
    }

    // using Map's computeIfAbsent method
    public List<List<String>> groupAnagrams_Optimised(String[] strs) {
        if (strs == null || strs.length == 0)
            return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);
            map.computeIfAbsent(sortedKey, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    // Approach: Prime Product Encoding

    // 26 primes for 'a' through 'z'
    private static final int[] PRIMES = {
            2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
            31, 37, 41, 43, 47, 53, 59, 61, 67, 71,
            73, 79, 83, 89, 97, 101
    };

    public static List<List<String>> groupAnagrams_best(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();

        // Pre-allocate hash map capacity to prevent rehashing overhead
        Map<Long, List<String>> map = new HashMap<>(strs.length);

        for (String str : strs) {
            long hashKey = 1;
            for (int i = 0; i < str.length(); i++) {
                hashKey *= PRIMES[str.charAt(i) - 'a'];
            }

            map.computeIfAbsent(hashKey, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    // Approach: Character Frequency Encoding (CFE)

    public List<List<String>> groupAnagrams_CFE(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            int[] count = new int[26];
            for (char c : str.toCharArray()) {
                count[c - 'a']++;
            }

            // Generate a unique string key based on character counts
            // Example for "eat": "#1#0#0#0#1...#1"
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; i++) {
                sb.append('#').append(count[i]);
            }
            String key = sb.toString();

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    //easiest approach

    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0)
            return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for(String s: strs){
            char[] chars=s.toCharArray();
            Arrays.sort(chars);
            String key=String.valueOf(chars);

            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);

            // replace code at line 29 to 32 with line 36

            // map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // The Best approach
    public List<List<String>> groupAnagrams_optimised_best(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>(strs.length * 2);

        for (String str : strs) {
            char[] count = new char[26];
            for (int i = 0; i < str.length(); i++) {
                count[str.charAt(i) - 'a']++;
            }
            // Counts become a 26-char String key
            String key = new String(count);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    static List<List<String>> groupAnagrams(String[] strs, int n){
        Map<String, Integer> map = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);

            if (map.containsKey(sortedStr)) {
                ans.get(map.get(sortedStr)).add(str);
            } else {
                map.put(sortedStr, ans.size());
                ans.add(new ArrayList<>(Arrays.asList(str)));
            }
        }

        return ans;
    }

    public static void sort(String[] array){

        HashMapList<String, String> mapList = new HashMapList<>();

        //Group words by anagram
        for(String s: array){
            String key = sortChars(s);
            mapList.put(key, s);
        }

        //convert Hashtable to array
        int index = 0;
        for(String key: mapList.keySet()){
            ArrayList<String> list = mapList.get(key);
            for (String t: list){
                array[index] = t;
                index++;
            }
        }
    }

    static String sortChars(String s){
        char[] content = s.toCharArray();
        Arrays.sort(content);
        return new String(content);
    }

    public static List<List<String>> groupAnagrams(List<String> strs, int n) {

        return new ArrayList<>(
                //Arrays.stream(strs)
                strs.stream()
                .collect(Collectors.groupingBy(str -> {
                    char[] charArray = str.toCharArray();
                    Arrays.sort(charArray);
                    return new String(charArray);
                }))
                .values());
    }

    public static List<List<String>> groupAnagrams(int n, String[] strs) {
        return Arrays.stream(strs)
                .collect(Collectors.groupingBy(
                        str -> {
                            char[] chars = str.toCharArray();
                            Arrays.sort(chars);
                            return new String(chars);
                        }
                ))
                .values()
                .stream()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> anagramsGroup = groupAnagrams_Accurate(strs);

        System.out.println("\nOriginal Strings: ");
        for(String word: strs){
            System.out.print(word+" ");
        }

        System.out.println("\nGroup anagrams using Optimised Brute Force Approach : HashMap");
        for(List<String> group: anagramsGroup){
            System.out.print(group+" ");
        }

        List<List<String>> anagramsGroups = groupAnagrams_Readable(strs);
        System.out.println("\nGroup anagrams Readable Approach : HashMap");
        for(List<String> group: anagramsGroups){
            System.out.print(group+" ");
        }

        List<List<String>> anagramGroups = groupAnagrams_Optimised_Brute_Force(strs);

        System.out.println("\nAnagram Groups: ");
        anagramGroups.forEach(System.out::println);

        List<List<String>> anagramsGrouped = groupAnagrams_best(strs);

        System.out.println("\nAnagram grouped: ");
        anagramsGrouped.forEach(System.out::println);

        System.out.println("\nGroup anagrams using HashMap");
        anagramsGroup.forEach(list->{
            System.out.print("\n[");
            list.forEach(anagram -> System.out.print(anagram+", "));
            System.out.print("]");
        });

        System.out.println("\nGroup anagrams using Comparator sorting");
        Arrays.sort(strs, new AnagramComparator());
        for(String s: strs){
            System.out.print(s+" ");
        }

        System.out.println("\nGroup anagrams using HashMapList");
        sort(strs);
        for(String s: strs){
            System.out.print(s+" ");
        }

        System.out.println("\nGroup anagrams using Stream API");
        List<List<String>> anagramList = groupAnagrams(Arrays.asList(strs), strs.length);
        for(List<String> anagrams: anagramList){
            anagrams.forEach(anagram -> System.out.print(anagram+" "));
            System.out.println();
        }
    }
}

class AnagramComparator implements Comparator<String>{

    public String sortChars(String s){
        char[] content = s.toCharArray();
        Arrays.sort(content);
        return new String(content);
    }

    @Override
    public int compare(String s1, String s2) {
        return sortChars(s1).compareTo(sortChars(s2));
    }
}
