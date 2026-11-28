package array.math.two_pointers;

// DNA Storage

// https://www.codechef.com/practice/course/dsa-challenges/DSAMONDAY14P/problems/DNASTORAGEP

/*
For encoding an even-length binary string into a sequence of A, T, C, G.
we iterate from left to right and replace the characters as follows:
"00" -> A
"01" -> T
"10" -> C
"11" -> G

Given a binary string  S and |S| = N ... N is even
 find the encoded sequence.

* */

/*
input:
4
2
00
4
0011
6
101010
4
1001

output:
A
AG
CCC
CT

* */

public class DNAStorage {

    public static String decodeDNA(int n, String s) {

        char[] arr = s.toCharArray();

        //int n = arr.length;

        StringBuilder DNA = new StringBuilder();

        int i = 0;
        int j = 1;

        while(j < n){
            if(arr[i] == '0'){
                if(arr[j] == '0'){ // "00" -> A
                    DNA.append("A");
                }else{             // "01" -> T
                    DNA.append("T");
                }
            }else{
                if(arr[j] == '0'){ // "10" -> C
                    DNA.append("C");
                }else{             // "11" -> G
                    DNA.append("G");
                }
            }
            i+=2;
            j+=2;
        }
        return DNA.toString();
    }

    public static void main(String[] args) {

        int n = 6;
        String s = "101010";

        String DNA = decodeDNA(n, s);

        System.out.print(DNA);
    }
}
