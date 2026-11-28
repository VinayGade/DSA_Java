package hashing;

// Find length of the longest word in sentence

/*
Input  : A computer science portal for geeks
Output : Longest word's length = 8
* */
public class LongestWord {

    static int findLength(String sentence){

        String[] words = sentence.split(" ");

        int max = 0;
        for(String s: words){
            int length = s.length();
            max = Math.max(max, length);
        }
        return max;
    }

    public static void main(String[] args) {

        String sentence = "A computer science portal for geeks";
        int length = findLength(sentence);
        System.out.println(length);
    }
}
