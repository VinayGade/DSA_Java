package sort.problems;

// Sticks: Codechef : 1 * to 2 *

/*
Chef and his little brother are playing with sticks.
They have total N sticks.

 Length of i-th stick is Ai.
 Chef asks his brother to choose any four sticks and to make a rectangle with those sticks its sides.
 Chef warns his brother to not to break any of the sticks, he has to use sticks as a whole.

 Also, he wants that the rectangle formed should have the maximum possible area
 among all the rectangles that Chef's brother can make.

 Chef's little brother takes this challenge up and overcomes it. Can you also do so?
 That is, you have to tell whether it is even possible to create a rectangle?
If yes, then you have to tell the maximum possible area of rectangle.

input:

3
5
1 2 3 1 2
4
1 2 2 3
10
2 8 10 8 10 2 20 15 30 15 20

output:

2
-1
300

Explanation:
Example case 1. Chef's brother can choose sticks of lengths 1, 2, 1, 2.
He can create a rectangle with area 1 * 2 = 2.

Example case 2. It's impossible to choose 4 sticks so that they form a rectangle.
* */

import java.util.*;

public class Sticks {

    static Map<Integer, Integer> findStickFrequencies(int[] sticks){
        Map<Integer, Integer> frequencies = new HashMap<>();
        for(int stick: sticks){
            frequencies.put(stick, frequencies.getOrDefault(stick, 0) + 1);
        }
        return frequencies;
    }

    static int computeLargestArea(int[] sticks){
        Map<Integer, Integer> frequencies = findStickFrequencies(sticks);
        List<Integer> sides = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry: frequencies.entrySet()){
            int length = entry.getKey();
            int frequency = entry.getValue();
            //int pairs = frequency % 2 == 0 ? (int)(frequency / 2) : (int)((frequency + 1) / 2);
            int pairs = frequency / 2;
            for(int i = 0; i < pairs; i++){
                sides.add(length);
            }
        }
        sides.sort(Comparator.reverseOrder());
        int count = sides.size();
        if(count < 2)
            return -1;
        else{
            return sides.get(0) * sides.get(1);
        }
    }

    // Approach 2: Largest 2 sides
    static int computeLargestAreaLargestSides(int[] sticks) {
        // Step 1: Sort the array in ascending order
        Arrays.sort(sticks);

        int maxSide1 = -1;
        int maxSide2 = -1;

        // Step 2: Scan from right to left (largest to smallest)
        int i = sticks.length - 1;
        while (i >= 1) {
            if (sticks[i] == sticks[i - 1]) {
                // Found a valid pair
                if (maxSide1 == -1) {
                    maxSide1 = sticks[i];
                } else {
                    maxSide2 = sticks[i];
                    // Found both largest sides, calculate area immediately
                    return maxSide1 * maxSide2;
                }
                // Skip both sticks in this pair
                i -= 2;
            } else {
                // Move to the next stick
                i--;
            }
        }

        // If less than 2 pairs were found
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for(int i = 0; i < t; i++){
            int n = scanner.nextInt();
            int[] sticks = new int[n];
            for(int j = 0; j < n; j++){
                sticks[j] = scanner.nextInt();
            }
            int largestArea = computeLargestArea(sticks);
            System.out.println(largestArea);
        }
        scanner.close();
    }
}
