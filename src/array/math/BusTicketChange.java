package array.math;

// Bus Ticket Change
/*
You are given an array arr[] representing passengers in a queue.
Each bus ticket costs 5 coins, and arr[i] denotes the note a passenger uses to pay (which can be 5, 10, or 20).
You must serve the passengers in the given order and always provide the correct change
 so that each passenger effectively pays exactly 5 coins.
 Your task is to determine whether it is possible to serve all passengers in the queue
  without ever running out of change.

Examples:
Input: arr[] = [5, 5, 5, 10, 20]
Output: true
Explanation: From the first 3 customers, we collect three $5 bills in order.
From the fourth customer, we collect a $10 bill and give back a $5.
From the fifth customer, we give a $10 bill and a $5 bill.
Since all customers got correct change we return true.

Input: arr[] = [5, 5, 10, 10, 20]
Output: false
Explanation: From the first two customers in order, we collect two $5 bills.
For the next two customers in order, we collect a $10 bill and give back a $5 bill.
For the last customer, we can not give the change of $15 back
because we only have two $10 bills. Since not every customer received the correct change,
the answer is false.
* */

public class BusTicketChange {

    public static boolean canServe(int[] arr) {

        int count5 = 0;
        int count10 = 0;
        int count20 = 0;

        if(arr[0] > 5){
            return false;
        }

        int n = arr.length;

        for(int i=0; i<n; i++){
            if(arr[i] == 5){
                count5++;
            }else{
                if(arr[i] == 10){
                    count10++;
                    if(count5 > 0){
                        count5--;
                    }else{
                        return false;
                    }
                }else{ // arr[i] == 20
                    count20++;
                    if(count10 > 0){
                        count10--;
                        if(count5 > 0){
                            count5--;
                        }else{
                            return false;
                        }
                    }else{
                        count20++;
                        if(count5 > 2){
                            count5 -= 3;
                        }else{
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {

        int[] arr = {5, 5, 5, 10, 20};  // arr[] = [5, 5, 10, 10, 20]

        boolean canServe = canServe(arr);

        System.out.print(canServe ? "YES": "NO");
    }
}
