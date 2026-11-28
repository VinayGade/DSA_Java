package array.math;

import java.util.Arrays;


/*
Bus Conductor

You are conductor of a bus. You are given two arrays chairs[] and passengers[]
of equal length, where chairs[i] is the position of the ith chair and passengers[j]
is the position of the jth passenger.
 You may perform the following move any number of times:

Increase or decrease the position of the ith passenger by 1
(i.e., moving the ith passenger from position x to x+1 or x-1)
Return the minimum number of moves required to move each passenger to get a chair.
Note: Although multiple chairs can occupy the same position, each passenger must be
assigned to exactly one unique chair.

Input: chairs[] = [3, 1, 5], passengers[] = [2, 7, 4]
Output: 4
Explanation: The passengers are moved as follows:
- The first passenger is moved from position 2 to position 1 using 1 move.
- The second passenger is moved from position 7 to position 5 using 2 moves.
- The third passenger is moved from position 4 to position 3 using 1 move.
In total, 1 + 2 + 1 = 4 moves were used.
* */
public class BusConductor {

    static int findMoves(int[] chairs, int[] passengers) {

        int sum=0;
        Arrays.sort(chairs);
        Arrays.sort(passengers);
        for(int i=0;i<chairs.length;i++){
            sum+=Math.abs(chairs[i]-passengers[i]);
        }
        return sum;
    }

    public static void main(String[] args) {
        int chairs[] = {2, 2, 6, 6};
        int passengers[] = {1, 3, 2, 6};
        int moves = findMoves(chairs, passengers);

        System.out.print(moves);
    }
}
