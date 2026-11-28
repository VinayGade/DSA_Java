package heap.problems;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

// codechef :  Consecutive Card Grouping

// /practice/heaps/problems
/*
You are given several test cases.
In each test case, you have a list of integers representing cards hand.
Your task is to determine if it's possible to arrange all the cards into groups such that:

Each group contains exactly groupSize cards.
The cards in every group must form a sequence of consecutive integers.

input:
1
9 3
5 6 7 10 6 7 8 11 12

output:
YES

The cards can be grouped as:

[5, 6, 7]
[6, 7, 8]
[10, 11, 12]
 All groups have size 3 and contain consecutive numbers.
* */

public class ConsecutiveCardGrouping {

    public static boolean canGroup(int[] hand, int groupSize) {

        int n = hand.length;

        if(n % groupSize != 0){
            return false;
        }

        Arrays.sort(hand);

        Map<Integer, Integer> map = new LinkedHashMap<>();

        for(int x: hand){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(map.keySet());

        while(!minHeap.isEmpty()){
            int start = minHeap.peek();

            for(int card = start; card < (start + groupSize); card++){

                if(!map.containsKey(card) || map.get(card) == 0){
                    return false;
                }

                map.put(card, map.get(card) - 1);

                if(map.get(card) == 0){
                    if(card != minHeap.peek()){
                        return false;
                    }
                    minHeap.poll();
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int groupSize = 3;
        int[] hand = {5, 6, 7, 10, 6, 7, 8, 11, 12};

        boolean result = canGroup(hand, groupSize);

        System.out.print(result ? "YES" : "NO");
    }
}
