package dp.memoization;

//LeetCode 134. Gas Station
// CodeChef: Petrol ki Problem

/*
There are n gas stations along a circular route, where the amount of gas at the ith station
is gas[i].

You have a car with an unlimited gas tank and it costs cost[i] of gas to travel from
the ith station to its next (i + 1)th station.
You begin the journey with an empty tank at one of the gas stations.

Given two integer arrays gas and cost, return the starting gas station's index
if you can travel around the circuit once in the clockwise direction, otherwise return -1.

If there exists a solution, it is guaranteed to be unique

Example 1:

Input: gas = [1,2,3,4,5], cost = [3,4,5,1,2]
Output: 3
Explanation:
Start at station 3 (index 3) and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
Travel to station 4. Your tank = 4 - 1 + 5 = 8
Travel to station 0. Your tank = 8 - 2 + 1 = 7
Travel to station 1. Your tank = 7 - 3 + 2 = 6
Travel to station 2. Your tank = 6 - 4 + 3 = 5
Travel to station 3. The cost is 5. Your gas is just enough to travel back to station 3.
Therefore, return 3 as the starting index.
Example 2:

Input: gas = [2,3,4], cost = [3,4,3]
Output: -1
Explanation:
You can't start at station 0 or 1, as there is not enough gas to travel to the next station.
Let's start at station 2 and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
Travel to station 0. Your tank = 4 - 3 + 2 = 3
Travel to station 1. Your tank = 3 - 3 + 3 = 3
You cannot travel back to station 2, as it requires 4 unit of gas but you only have 3.
Therefore, you can't travel around the circuit once no matter where you start.

* */

// Petrol ki Problem
/*
we are given n petrol pumps that are placed along a circular route.
Each petrol pum has a certain amount of petrol given in an array petrol[] where petrol[i]
is the amount of petrol available at the ith petrol pump.
Additionally, we have an array cost[] where cost[i] represents the amount of petrol needed
 to travel from the ith petrol pump to the next petrol pump (i + 1)th.
  figure out where to start from to make such a trip, or if such a trip is even possible.
   If it is possible, we need to return the index of the starting petrol pump,
    otherwise, we return -1.
    It is important to note that if an answer exists, it is unique.
 */

/*

input:
4
5 8 2 8
6 5 6 6

output:
3

Its only if they start from the last petrol pump that they start ,they can reach the same petrol pump again.

input
3
2 3 4
3 4 3

output:
-1

No matter where they start, they cannot complete the trip.
* */

public class GasStation {

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int position = 0, sum = 0, total = 0;
        for(int i=0; i<gas.length; i++){
            sum += gas[i] - cost[i];
            if(sum < 0){
                total += sum;
                sum = 0;
                position = i+1;
            }
        }
        total += sum;
        return total>=0 ? position : -1;
    }

    public static void main(String[] args) {
        int [] gas = {1,2,3,4,5};
        int[] cost = {3,4,5,1,2};
        int output = canCompleteCircuit(gas, cost);
        System.out.println("gas station's index to travel around circuit : "+output);
    }

    //approach :  2 - pointers
    static int canCompleteTrip(int[] petrol, int[] cost) {
        // n represents the total number of gas stations
        int n = petrol.length;

        // Initialize index pointers for the circular route
        int start = n - 1; // Start from the last station
        int end = n - 1;   // End at the last station initially

        // Initialize a sum to keep track of the remaining gas and count of stations checked
        int sum = 0;
        int stationsChecked = 0;

        // Iterate until we've checked all stations
        while (stationsChecked < n) {
            // Calculate the remaining gas after visiting a station
            sum += petrol[end] - cost[end];
            stationsChecked++; // Increment the number of stations checked
            end = (end + 1) % n; // Move to the next station circularly

            // If we have a deficit (sum < 0), try starting from an earlier station
            while (sum < 0 && stationsChecked < n) {
                start--; // Decrement start index to check an earlier station
                sum += petrol[start] - cost[start]; // Update sum for the new start station
                stationsChecked++; // Increment the number of stations checked
            }
        }

        // If we have remaining gas (sum >= 0),
        // return the starting station
        // Else, return -1 indicating the trip cannot be completed
        return sum >= 0 ? start : -1;
    }
}
