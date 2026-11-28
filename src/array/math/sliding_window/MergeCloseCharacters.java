package array.math.sliding_window;

// LeetCode 3853. Merge Close Characters

/*
Example 1:
Input: s = "abca", k = 3

Output: "abc"

Example 2:
Input: s = "aabca", k = 2

Output: "abca"

Example 3:
Input: s = "yybyzybz", k = 2

Output: "ybzybz"
* */
public class MergeCloseCharacters {

    // Approach 1: StringBuilder ... easy and efficient

    public static String mergeCharacters(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        boolean mergeFound = true;

        // Keep simulating as long as we are finding valid merges
        while (mergeFound) {
            mergeFound = false;

            // Scan for the first valid pair matching the criteria
            for (int i = 0; i < sb.length(); i++) {
                char leftChar = sb.charAt(i);

                // Look ahead up to distance k
                for (int j = i + 1; j <= i + k && j < sb.length(); j++) {
                    if (sb.charAt(j) == leftChar) {
                        // Merge: delete the right character
                        sb.deleteCharAt(j);
                        mergeFound = true;
                        break; // Break inner loop to restart scanning from the left
                    }
                }

                // If a merge happened, break outer loop to restart from the smallest left index
                if (mergeFound) {
                    break;
                }
            }
        }

        return sb.toString();
    }

    // Optimised approch ... easy and efficient

    public String mergeRepeatedCharacters(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int[] pos = new int[26];
        for (int i = 0; i < 26; i++)
            pos[i] = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int idx = c - 'a';

            if (pos[idx] != -1 && (sb.length() - pos[idx]) <= k) {
                continue;
            }

            pos[idx] = sb.length();
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {

        String s = "yybyzybz";
        int k = 2;

        String afterMerged = mergeCharacters(s, k);
        System.out.println(afterMerged);
    }

    // Appraoch 2: StringBuilder with Math

    public String mergeChars(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        int i = 0;
        while (i < sb.length()) {
            int match = -1;
            // Define window range [i+1, i+k]
            int limit = Math.min(i + k + 1, sb.length());

            for (int j = i + 1; j < limit; j++) {
                if (sb.charAt(i) == sb.charAt(j)) {
                    match = j;
                    break;
                }
            }

            if (match != -1) {
                // Remove the duplicate
                sb.deleteCharAt(match);
                // Backtrack to re-evaluate previous characters in new context
                i = Math.max(i - k, 0);
            } else {
                i++;
            }
        }
        return sb.toString();
    }

    // incorrect approch
    /*
    public String mergeCharacters(String s, int k) {

        StringBuilder result = new StringBuilder();

        char[] arr = s.toCharArray();
        int n = arr.length;

        int i = 0;
        int j = i+1;
        while(i < n){
            while(j <= k){
                if(arr[i] == arr[j]){
                    arr[j] = '0';
                    break;
                }
                j++;
            }
            i++;
        }

        for(char ch: arr){
            if(ch == '0')
                continue;
            else
                result.append(ch);
        }
        return result.toString();
    }*/
}
