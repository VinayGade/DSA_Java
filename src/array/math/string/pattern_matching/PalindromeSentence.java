package array.math.string.pattern_matching;

/*
Given a single string s, the task is to check if it is a palindrome sentence or not.
A palindrome sentence is a sequence of characters, such as word, phrase, or series of
symbols that reads the same backward as forward after converting all uppercase letters
to lowercase and removing all non-alphanumeric characters (including spaces and punctuation).

Input: s = "Too hot to hoot"
Output: true
Explanation: If we remove all non-alphanumeric characters and convert all uppercase letters to lowercase,
 string s will become "toohottohoot" which is a palindrome.
* */
public class PalindromeSentence {

    static boolean isPalinSent(String s) {

        int n = s.length();

        String sentence = "";

        for(int i=0; i<n; i++){

            char c = s.charAt(i);
            if(c != ' '){
                sentence += c;
            }
        }

        sentence = sentence.toLowerCase();
        int size = sentence.length();

        int left = 0;
        int right = size-1;

        while(left < right){
            if(sentence.charAt(left) != sentence.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }


    static boolean isPalindromeSentence(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int n = s.length();

        for(int i=0; i<(n/2); i++){
            if(s.charAt(i) != s.charAt(n-1-i)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String s = "Too hot to hoot";
        boolean flag = isPalindromeSentence(s);


    }
}
