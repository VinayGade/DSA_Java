package array.math.two_pointers;

import java.util.Scanner;

public class Necklace {

    // Codechef: amazon: problems: Necklace (** array rotation to left)

    /*
    Your best friend has a very interesting necklace with n pearls.
    On each of the pearls of the necklace there is an integer.
    However, your friend wants to modify the necklace a bit and asks you for help.
    She wants to move the first pearl k  spots to the left (and do so with all other pearls).

    For example: if the necklace was originally :

    necklace : [1, 5, 3, 4, 2]
    k = 2
    after rotation: [3, 4, 2, 1, 5]
    * */

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0){

            int N = scanner.nextInt();
            int K = scanner.nextInt();
            int[] necklace = new int[N];

            for (int i = 0; i < N; i++){
                necklace[i] = scanner.nextInt();
            }

            necklace = rotate(necklace, N, K);

            for (int i = 0; i < N; i++){
                System.out.print(necklace[i] + " ");
            }
            System.out.println();
        }
    }

    private static int[] rotate(int[] necklace, int n, int k) {

        int[] temp = new int[n];

        // shallow copy
        for(int i=0; i<n; i++){
            temp[i] = necklace[i];
        }
        //Arrays.copyOf(array, n);

        int j = k;
        for(int i=0; i<n; i++){
            if(k == n){
                k = 0;
            }
            necklace[i] = temp[k];
            k++;
        }
        return necklace;
    }
}
