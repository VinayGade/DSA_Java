package greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CoinsForAmount {

    /*
    * Coins And Amount
    *
     Consider infinite supply of following value coins:

     coins = [10, 5, 2, 1]
     Amount = 52
     if Someone asks for an Amount, how will you give that amount using minimum coins ?

     in above case,
     * 52 = (5 * 10 + 1 * 2) = ( 5 coins of 10 Rs) + (1 coin of 2 Rs)
    *
    * */

    /*
    CodeChef : visa-interview-questions

    Minimum Coins Needed

    Given an infinite supply of Indian currency denominations
    {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1}  and
    target amount
    find the minimum number of coins/notes needed to make the amount.
    Return the list of denominations used in descending order.

    input:
    43

    output:
    20 20 2 1
    * */

    static int countCoins(int[] coins, int n, int amount){
        Arrays.sort(coins);
        int count = 0;
        for(int i=(n-1); i>=0; i--){
            if(amount==0)
                break;
            if(coins[i]<=amount){
                int c = (int)(amount/coins[i]);
                count = count+c;
                amount = amount - c * coins[i];
            }
        }
        return count;
    }

    /*
    public static void main(String[] args) {

        int[] coins = {10, 5, 2, 1};
        int amount = 52;
        int count = countCoins(coins, coins.length, amount);
        System.out.println("Total number of coins required = "+count);
    }*/

    public static void main(String[] args) throws java.lang.Exception {

        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        List<Integer> result = findCoinsForAmount(N);

        for (int coin : result) {
            System.out.print(coin + " ");
        }
        System.out.println();

    }

    static List<Integer> findCoinsForAmount(int amount){

        Integer[] coins = {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        // Denominations in descending order

        List<Integer> result = new ArrayList<>();

        for (int coin : coins) {
            while (amount >= coin) {
                amount -= coin;
                result.add(coin);
            }
        }
        return result;
    }
}
