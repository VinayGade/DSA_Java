package hashing;

import java.util.*;

// Winner of an election

/*

Given an array of n names arr of candidates in an election,
where each name is a string of lowercase characters.
A candidate name in the array represents a vote casted to the candidate.
Print the name of the candidate that received the maximum count of votes.
If there is a draw between two candidates, then print lexicographically smaller name.

Input: n = 13
arr[] = {john,johnny,jackie,johnny,john,jackie,jamie,jamie,john,johnny,jamie,johnny,john}
Output: john 4
Explanation: john has 4 votes casted for him, but so does johnny. john is lexicographically smaller,
so we print john and the votes he received.

Input: n = 3
arr[] = {andy,blake,clark}
Output: Andy 1
Explanation: All the candidates get 1 votes each. We print andy as it is lexicographically smaller.
* */
public class ElectionWinner {

    // Function to return the name of candidate that received maximum votes.
    public static String[] winner(String[] arr, int n) {

        String[] result = new String[2];

        Map<String, Integer> frequencies = findFrequency(arr);
        Set<Map.Entry<String, Integer>> entries = frequencies.entrySet();

        Set<String> winners = new TreeSet<>();

        String winner = arr[0];
        int max = 0;

        for(Map.Entry<String, Integer> entry: entries){
            int frequency = entry.getValue();
            if(frequency > max){
                max = frequency;
                winner = entry.getKey();
            }
        }

        winners.add(winner);

        for(Map.Entry<String, Integer> entry: entries){
            int frequency = entry.getValue();
            if(frequency == max){
                winners.add(entry.getKey());
            }
        }

        for(String w: winners){
            result[0] = w;
            result[1] = String.valueOf(frequencies.get(w));
            break;
        }

        return result;
    }

    static Map<String, Integer> findFrequency(String[] arr){

        Map<String, Integer> frequencies = new TreeMap<>();
        for(String x: arr){
            frequencies.put(x, frequencies.getOrDefault(x, 0) + 1);
        }
        return frequencies;
    }

    public static void main(String[] args) {

        int n = 13;
        String[] arr = {"john" , "johnny" , "jackie" , "johnny" ,"john" ,
                "jackie", "jamie", "jamie", "john", "johnny",
                "jamie", "johnny" ,"john"};
        String[] winner = winner(arr, n);
        System.out.println(winner[0] + " " + winner[1]);
    }

    //approach 2
    public static void findWinner(String[] votes)
    {
        // Insert all votes in a hashmap
        Map<String, Integer> map
                = new HashMap<String, Integer>();
        for (String str : votes) {
            if (map.keySet().contains(str))
                map.put(str, map.get(str) + 1);
            else
                map.put(str, 1);
        }

        // Traverse through map to find the candidate
        // with maximum votes.
        int maxValueInMap = 0;
        String winner = "";
        for (Map.Entry<String, Integer> entry :
                map.entrySet()) {
            String key = entry.getKey();
            Integer val = entry.getValue();
            if (val > maxValueInMap) {
                maxValueInMap = val;
                winner = key;
            }

            // If there is a tie, pick lexicographically
            // smaller.
            else if (val == maxValueInMap
                    && winner.compareTo(key) > 0)
                winner = key;
        }
        System.out.println(winner);
    }
}
