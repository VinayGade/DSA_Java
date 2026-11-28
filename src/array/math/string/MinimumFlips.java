package array.math.string;

// Min Number of Flips

/*
Given a binary string s of length n.
We need to make this string a sequence of alternate characters
by flipping some of the bits,
our goal is to minimize the number of bits to be flipped.

Input: s = "0001010111"
Output: 2
Explanation: We can flip the 1st and 8th bit. After this we have "0101010101"
* */

public class MinimumFlips {

    public static int minFlips(String s) {

        int n = s.length();

        if(n == 2){
            if(s.charAt(0) != s.charAt(1))
                return 0;
            else
                return 1;
        }

        StringBuffer sb1 = new StringBuffer();
        StringBuffer sb2 = new StringBuffer();

        for(int i = 0; i < n; i ++){
            sb1.append("1");
            sb1.append("0");
        }
        for(int i = 0; i < n; i ++){
            sb2.append("0");
            sb2.append("1");
        }

        String s1 = sb1.toString();
        String s2 = sb2.toString();

        int count1 = 0;
        int count2 = 0;

        for(int i = 0; i < n; i++){
            if(s1.charAt(i) != s.charAt(i)){
                count1++;
            }
        }
        for(int i = 0; i < n; i++) {
            if (s2.charAt(i) != s.charAt(i)) {
                count2++;
            }
        }
        return Math.min(count1, count2);
    }

    public static int minimumFlips(String s) {
        int n = s.length();
        int count = 0;

        for(int i = 0; i < n; i++){
            char expected = (i%2 == 0) ? '0' : '1';
            if(s.charAt(i) != expected)
                count++;
        }

        int count2 = n - count;
        return Math.min(count, count2);
    }

    public static void main(String[] args){
        String s = "0001010111";
        int count = minFlips(s);
        System.out.print(count);

        System.out.println();

        String s2 = "1011010110";
        int flip_count = minimumFlips(s2);
        System.out.print(flip_count);
    }
}
