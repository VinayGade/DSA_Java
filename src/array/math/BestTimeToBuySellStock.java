package array.math;

//LeetCode 121 Easy: Best Time to Buy and Sell Stock

/*

You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and
choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction.
If you cannot achieve any profit, return 0.

Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.

Example 2:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.

* */
public class BestTimeToBuySellStock {

    public int maxProfit(int[] prices){

        if(prices.length == 1)
            return 0;

        //int profit = 0;     // profit = sell - buy
        //int buy, sell = 0;
        int min=0;           // index (buy)
        int max=1;           // index (sell)

        int buy = prices[min];
        int sell = prices[max];

        //int maxProfit = prices[prices.length-1]-buy;

        int profit = sell-buy;
        int maxProfit = profit;

        for(int i=1; i<prices.length; i++){
            if(prices[i]<buy && i<prices.length-1){
                buy=prices[i];
                min=i;
                //max=i+1;
                sell = prices[i+1];
            }
            if(prices[i]>=sell && i>min){
                sell = prices[i];
                max=i;
            }
            profit = sell-buy;
            if(profit>=maxProfit)
                maxProfit = profit;
        }
        if(sell > buy) {
            //profit = sell - buy;
            return maxProfit;
        }else return 0;
        //return profit;
    }

    public int maxProfitMemoization(int[] prices){
        // at the beginning the minimum price is the first price
        int buy_price = prices[0];

        // at the beginning the minimum  profit is zero
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {

            // if the current price is less update the buy_price
            if (prices[i] < buy_price) {
                buy_price = prices[i];
            }
            else {
                // else check if we can get a better profit
                int current_profit = prices[i] - buy_price;
                profit = Math.max(current_profit, profit);
            }
        }

        return profit;
    }

    public static int findMaxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;

        int maxProfit = 0;

        for(int price: prices){
            if(price < minPrice)
                minPrice = price;
            else{
                int profit = price - minPrice;
                if(profit > maxProfit){
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {

        BestTimeToBuySellStock stock = new BestTimeToBuySellStock();

        int prices[] = {7,6,4,3,1};  // [7,6,4,3,1]  {7,1,5,3,6,4}
        int profit = stock.maxProfit(prices);

        System.out.println("profilt ="+profit);
    }
}
