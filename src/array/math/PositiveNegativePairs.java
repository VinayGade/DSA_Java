package array.math;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class PositiveNegativePairs {

    public static ArrayList<Integer> findPairs(int arr[], int n) {

        ArrayList<Integer> result = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        // Store all elements
        for (int num : arr) {
            set.add(num);
        }

        // To avoid duplicates
        ArrayList<Integer> positives = new ArrayList<>();

        for (int num : arr) {
            if (num > 0 && set.contains(-num)) {
                positives.add(num);
            }
        }

        // Sort to maintain required order
        Collections.sort(positives);

        for (int num : positives) {
            result.add(-num);
            result.add(num);
        }

        if (result.isEmpty()) {
            result.add(0);
        }

        return result;
    }

}
