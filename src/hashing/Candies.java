package hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// CodeChef : 1-star-difficulty-problems/DIFF1200/problems

/*
Abhi is a salesman. He was given two types of candies, which he is selling in n cities.
For the prices of the candies to be valid, Abhi's boss laid down the following condition:
A given type of candy must have distinct prices in all N cities.

In his excitement, Abhi wrote down the prices of both the candies on the same page and
in random order instead of writing them on different pages.
 Now he is asking for your help to find out if the prices he wrote are valid or not.

|A| = 2N

Find out whether it is possible to split A into 2 arrays. each of length N
such that both arrays consist of distinct elements.

Both arrays can have distinct elements only if no element in the original array
is repeated more than twice.

input:
4
3
4 8 4 6 7 3
3
4 8 6 8 7 8
2
2 4 5 3
4
8 7 9 8 4 6 2 8

output:
Yes
No
Yes
No
* */
public class Candies {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int T = scanner.nextInt();

        while(--T >= 0){
            int N = scanner.nextInt();
            int[] a = new int[2*N];

            for(int i=0; i<a.length; i++){
                a[i] = scanner.nextInt();
            }

            boolean result = isDistinctPrice(a, N);
            System.out.println(result ? "Yes" : "No");
        }
    }

    static boolean isDistinctPrice(int[] a, int n){

        boolean isDistinct = true;

        Map<Integer, Integer> frequencies = new HashMap<>();
        for(int x: a){
            frequencies.put(x, frequencies.getOrDefault(x, 0) + 1);
            if(frequencies.get(x) > 2){
                isDistinct=false;
                break;
            }
        }
        /*
        for(Map.Entry<Integer, Integer> entry: frequencies.entrySet()){
            if(entry.getValue() > 2){
                isDistinct = false;
                break;
            }
        }*/
        return isDistinct;
    }
}
