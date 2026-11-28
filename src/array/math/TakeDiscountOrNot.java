package array.math;

// CodeChef

/*
array of N items in shop |A| = N . You know that the price of the i-th item is A[i]

Chef wants to buy all the N items.

There is also a discount coupon that costs X rupees.
and reduces the cost of every item by Y rupees.
If the price of an item was initially <= y; then it becomes free, i.e. cost = 0
Determine whether Chef should buy the discount coupon or not.

 Chef will buy the discount coupon if and only if
  the total price he pays after buying the discount coupon  is strictly less than
  the price he pays without buying the discount coupon.

input:
5
4 30 10
15 8 22 6
4 40 10
15 8 22 6
4 34 10
15 8 22 6
2 10 100
60 80
3 30 5
50 60 50

output:
COUPON
NO COUPON
NO COUPON
COUPON
NO COUPON
* */

public class TakeDiscountOrNot {

    public String checkCoupon2(int n, int x, int y, int[] prices) {

        /*
        x = coupon cost
        y = dicount
        */

        int totalCost = 0;

        // calculate total cost without applying discount

        for(int price: prices){
            totalCost += price;
        }

        // calculate total cost after applying discount
        int totalCostWithDiscount = 0;

        for(int price: prices){
            price -= y;
            if(price < 0){
                price = 0;
            }
            totalCostWithDiscount += price;
        }

        // Add coupon cost since we used it
        totalCostWithDiscount += x;

        if(totalCostWithDiscount < totalCost){
            return "COUPON";
        }else{
            return "NO COUPON";
        }
    }

    public String checkCoupon(int n, int x, int y, int[] prices) {

        /*
        x = coupon cost
        y = dicount
        */

        // calculates total cost without applying discount
        int totalCost = 0;

        // calculate total cost after applying discount
        int totalCostWithDiscount = 0;

        for(int price: prices){
            totalCost += price;
            price -= y;
            if(price < 0){
                price = 0;
            }
            totalCostWithDiscount += price;
        }

        // Add coupon cost since we used it
        totalCostWithDiscount += x;

        return (totalCostWithDiscount < totalCost) ? "COUPON" : "NO COUPON";
    }

    // Approach 3
    public String checkCouponRequired(int n, int x, int y, int[] prices) {
        /*
        n : total number of items
        x : cost of coupon
        y : discount (if coupon is purchased)
        */

        int totalCost = 0; // without applying coupon
        int totalCostApplyingDiscount = x;      // if coupon is purchased

        for(int price: prices){
            totalCost += price;

            if(price <= y){
                price = 0;
            }else{
                totalCostApplyingDiscount =
                        totalCostApplyingDiscount + price - y;
            }
        }

        if(totalCostApplyingDiscount < totalCost)
            return "COUPON";
        else
            return "NO COUPON";
    }

    // Approach 4: easy and tricky

    public String checkIfCouponRequired(int n, int x, int y, int[] prices) {
        long save = 0;
        for (int i = 0; i < n; i++) {
            if (prices[i] >= y) {
                save += y;
            } else {
                save += prices[i];
            }
        }
        if (save > x) {
            return "COUPON";
        } else {
            return "NO COUPON";
        }
    }
}
