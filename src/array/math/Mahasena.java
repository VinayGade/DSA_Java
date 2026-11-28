package array.math;

import java.util.Scanner;

// CodeChef : Difficulty : 533: Mahasena

/*

Kattapa, as you all know was one of the greatest warriors of his time.
The kingdom of Maahishmati had never lost a battle under him (as army-chief),
 and the reason for that was their really powerful army, also called as Mahasena.

 Kattapa was known to be a very superstitious person.
 He believed that a soldier is "lucky"
 if the soldier is holding an even number of weapons, and "unlucky" otherwise.
He considered the army as "READY FOR BATTLE" if the count of "lucky" soldiers is
 strictly greater than the count of "unlucky" soldiers, and "NOT READY" otherwise.

 Given the number of weapons each soldier is holding, your task is to determine
 whether the army formed by all these soldiers is "READY FOR BATTLE" or "NOT READY".

input:

 4
11 12 13 14

output:
NOT READY

input:
3
2 3 4

output:
READY FOR BATTLE
* */

public class Mahasena {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++){
            a[i] = scanner.nextInt();
        }

        boolean ready = isReadyArmy(a, n);

        String result = ready ? "READY FOR BATTLE" : "NOT READY";

        System.out.println(result);
    }

    static boolean isReadyArmy(int [] weapons, int n){

        if(n == 1)
            return weapons[0]%2 == 0;

        int evens = 0;
        int odds = 0;

        for(int i=0; i<n; i++){
            if(weapons[i] % 2 == 0){
                evens++;
            }else{
                odds++;
            }
        }
        return evens > odds;
    }
}
