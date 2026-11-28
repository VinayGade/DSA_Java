package array.math;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactors {

    public static ArrayList < Integer > factor(int n) {
        ArrayList< Integer > ret = new ArrayList < > ();
        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                ret.add(i);
                n /= i;
            }
        }
        return ret;
    }

    public static void main(String[] args) {
        int number = 150;    // 300  1000 250
        ArrayList < Integer > primeFactors = factor(number);
        primeFactors.forEach(x->System.out.print(x+" "));
        System.out.println();

        int[] numbers = new int[3];
        numbers[0] = 8;
        numbers[1] = 9;
        numbers[2] = 10;

        List<List<Integer>> result = primeFactorization(numbers);

        for(List<Integer> factors: result){
            factors.forEach(x->System.out.print(x+" "));
            System.out.println();
        }
    }

    public static List<List<Integer>> primeFactorization(int[] numbers) {

        List<List<Integer>> result = new ArrayList<>();
        for(int n: numbers){
            List<Integer> factors = factorize(n);
            result.add(factors);
        }
        return result;
    }

    static List<Integer> factorize(int n) {

        List<Integer> factors = new ArrayList < > ();

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                while (n % i == 0) {
                    factors.add(i);
                    n /= i;
                }
            }
        }
        return factors;
    }

    static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        if (n <= 3)
            return true;
        if (n % 2 == 0 || n % 3 == 0)
            return false;

        for (int i = 5; (i * i) <= n; i = i + 6) {
            if (n % i == 0 || n % (i + 2) == 0)
                return false;
        }
        return true;
    }

    // The most efficient approach

    public static List<Integer> factorizeN(int n) {
        List<Integer> factors = new ArrayList<>();

        // Factor out 2
        while (n % 2 == 0) {
            factors.add(2);
            n /= 2;
        }

        // Check odd numbers only
        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }

        // If remaining n is prime
        if (n > 1) {
            factors.add(n);
        }

        return factors;
    }
}
