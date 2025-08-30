package heap.problems;

import java.util.PriorityQueue;

public class MinimumDifference {

    static int MinimumDifference(int[] arr) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        for(int x: arr){
            queue.offer(x);
        }

        int difference = Integer.MAX_VALUE;

        while(!queue.isEmpty()){

            if(queue.size() <= 1)
                break;

            int x = queue.poll();
            int y = queue.peek();

            difference = Math.min(difference, (y-x));
        }

        return difference;
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 5, 9, 7};

        int minDifference = MinimumDifference(arr);

        System.out.println(minDifference);

    }
}
