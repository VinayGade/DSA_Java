package array.math.two_pointers;

// LC 345. Reverse Vowels of a String

/*
Given a string s, reverse only all the vowels in the string and return it.
The vowels are 'a', 'e', 'i', 'o', and 'u', and
they can appear in both lower and upper cases, more than once.

Input: s = "IceCreAm"

Output: "AceCreIm"

Input: s = "leetcode"

Output: "leotcede"

* */
public class ReverseVowels {

    public static String reverseVowels(String s) {

        char[] chars = s.toCharArray();
        int n = chars.length;

        int start = 0;
        int end = n-1;

        while(start < end){
            while(start < end && !isVowel(chars[start])){
                start++;
            }
            while(start < end && !isVowel(chars[end])){
                end--;
            }
            if(start < end){
                swap(chars, start, end);
                start++;
                end--;
            }
        }
        return new String(chars);
    }

    static void swap(char[] word, int start, int end){
        char temp = word[start];
        word[start] = word[end];
        word[end] = temp;
    }

    static boolean isVowel(char c){
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public static void main(String[] args) {

        String s = "IceCreAm";
        String result = reverseVowels(s);

        System.out.println("String after reversing vowels: "+result);
    }
}
