package hashing;

// LeetCode 187. Repeated DNA Sequences

/*

The DNA sequence is composed of a series of nucleotides abbreviated as 'A', 'C', 'G', and 'T'.
For example, "ACGAATTCCG" is a DNA sequence.

When studying DNA, it is useful to identify repeated sequences within the DNA.

Given a string s that represents a DNA sequence, return all the 10-letter-long sequences
(substrings) that occur more than once in a DNA molecule. You may return the answer in any order.

Example 1:

Input: s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
Output: ["AAAAACCCCC","CCCCCAAAAA"]
Example 2:

Input: s = "AAAAAAAAAAAAA"
Output: ["AAAAAAAAAA"]

Constraints:

1 <= s.length <= 10^5
s[i] is either 'A', 'C', 'G', or 'T'.

* */

import java.util.*;

public class RepeatedDNA {

    //Approach 1: HashMap:  find frequencies

    public List<String> findRepeatedDNASequences(String s) {
        List<String> result = new ArrayList<>();

        int n = s.length();
        Map<String, Integer> frequencies = findSubstringFrequecy(s, n);

        for(Map.Entry<String, Integer> entry: frequencies.entrySet()){
            if(entry.getValue() > 1){
                result.add(entry.getKey());
            }
        }

        return result;
    }

    // count frequencies of every substring
    public Map<String, Integer> findSubstringFrequecy(String s, int n){
        Map<String, Integer> frequencies = new HashMap<>();

        for(int i=0; (i+9) < n; i++){
            String subStr = s.substring(i, i + 10);

            if(frequencies.containsKey(subStr)){
                frequencies.put(subStr, frequencies.get(subStr) + 1);
            }else{
                frequencies.put(subStr, 1);
            }
        }
        return frequencies;
    }

    //Approach 2: HashSet: optimised
    public static List<String> findRepeatedDnaSequences(String s) {

        int n = s.length();

        Set<String> set = new HashSet<>();
        Set<String> resultSet = new HashSet<>();

        for(int i=0; (i+9) < n; i++){
            String subStr = s.substring(i, i + 10);

            if(!set.add(subStr)){
                resultSet.add(subStr);
            }
        }

        return new ArrayList<>(resultSet);
    }

    public static void main(String[] args) {
        String s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";
        List<String> result = findRepeatedDnaSequences(s);

        for(String dna: result){
            System.out.println(dna);
        }
    }
}
