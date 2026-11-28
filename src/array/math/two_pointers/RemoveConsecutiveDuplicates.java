package array.math.two_pointers;

/*
Input: s = "aaaaabbbbbb"
Output: ab

Input: s = "geeksforgeeks"
Output: geksforgeks

Input: s = "aabccba"
Output: abcba
* */


public class RemoveConsecutiveDuplicates {

    static String removeConsecutiveDuplicates(String s){

        int n = s.length();
        String result = "";

        int i = 0;
        //int j = 1;

        while(i < n){
            result = result + s.charAt(i);
            int j = i+1;
            while(j < n && s.charAt(i) == s.charAt(j)){
                j++;
            }
            //i = i+j+1;
            i=j;
        }
        return result;
    }

    public static void main(String[] args) {

        //String s = "aaaaabbbbbb";

        String s = "geeksforgeeks";
        String res = removeConsecutiveDuplicates(s);

        System.out.println(res);
    }
}
