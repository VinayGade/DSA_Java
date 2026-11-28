package array.math.two_pointers;

/*
Chef and Two Strings

Chef has found two very old sheets of paper,
each of which originally contained a string of lowercase Latin letters.
The strings on both the sheets have equal lengths.
However, since the sheets are very old, some letters have become unreadable.

Chef would like to estimate the difference between these strings.
Let's assume that the first string is named s1 and second s2

The unreadable symbols are specified with the question mark symbol '?'.

Chef would like to know the minimal and the maximal difference between the two strings,
if he changes all unreadable symbols to lowercase Latin letters.

input:

3
a?c
??b
???a
???a
?abac
aba?w

output:

1 3
0 3
3 5

explaination:

case 1:

a = 'a?c'  => a = 'abc'
b = '??b'  => b = 'abb'

Hence minimum difference = 1

case 2:

a = 'a?c'  => a = 'abc'
b = '??b'  => b = 'cab'

Hence maximum difference = 1
* */

import java.util.Scanner;

public class ChefAnd2Strings {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        for (int i = 0; i < N; i++) {
            String A = scanner.next();
            String B = scanner.next();
            Pair minMaxDifference = calculateDifference(A, B);
            System.out.println(minMaxDifference.toString());
        }
    }

    static Pair calculateDifference(String A, String B){
        char[] a = A.toCharArray();
        char[] b = B.toCharArray();
        int minDiff = 0;
        int maxDiff = 0;
        int n = a.length;
        int i = 0;
        int j = 0;
        while(i < n && j < n){

            if(a[i] == b[j]){
                if(b[j] == '?'){
                    maxDiff++;
                }
            }else{
                if(a[i] == '?' || b[j] == '?'){
                    maxDiff++;
                }else{
                    minDiff++;
                    maxDiff++;
                }
            }
            i++;
            j++;
        }
        return new Pair(minDiff, maxDiff);
    }

    static class Pair{
        int min;
        int max;

        public Pair(int min, int max){
            this.min = min;
            this.max = max;
        }

        @Override
        public String toString(){
            return this.min+" "+this.max;
        }
    }
}
