package hashing;

import java.util.*;

public class SuperstarDishes {

    /**
     * Finds the superstar dishes in an array.
     *
     * @param arr The array of dishes.
     * @return A list of superstar dishes.
     */

    public static List< Integer > findSuperstarDishes(int[] dishes) {

        int count = dishes.length / 3;

        Map< Integer, Integer > map = findDishesFrequency(dishes);

        List < Integer > popular = new ArrayList< >();

        for (Map.Entry < Integer, Integer > entry: map.entrySet()) {
            int frequency = entry.getValue();
            if (frequency > count)
                popular.add(entry.getKey());
        }
        return popular;
    }

    /**
     * Finds the frequency of each dish in the array.
     *
     * @param arr The array of dishes.
     * @return A map of dish frequencies.
     */

    public static Map < Integer, Integer > findDishesFrequency(int[] dishes) {

        Map < Integer, Integer > frequencies = new HashMap< >();

        for (int x: dishes) {
            frequencies.put(x, frequencies.getOrDefault(x, 0)+ 1);
        }

        return frequencies;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0) {

            int n = scanner.nextInt();
            int[] dishes = new int[n];

            for(int i=0; i<n; i++){
                dishes[i] = scanner.nextInt();
            }

            List< Integer > superstarDishes = findSuperstarDishes_Moore(dishes);

            for(int popular: superstarDishes){
                System.out.print(popular+" ");
            }
        }
    }

    //More efficient: Boyer–Moore Majority Voting
    public static List<Integer> findSuperstarDishes_Moore(int[] arr) {
        int n = arr.length;
        int candidate1 = 0, candidate2 = 1; // two possible candidates
        int count1 = 0, count2 = 0;

        // Step 1: Find potential candidates
        for (int num : arr) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
            else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Step 2: Verify the candidates
        count1 = 0; count2 = 0;
        for (int num : arr) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        // Collect results
        List<Integer> result = new ArrayList<>();
        if (count1 > n / 3) result.add(candidate1);
        if (count2 > n / 3) result.add(candidate2);

        return result;
    }
}
