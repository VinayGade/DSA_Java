package array.math.rotate;

/*

Input:

nums = [1, 2, 3, 4, 5, 6, 7], k = 3

Output:

[5, 6, 7, 1, 2, 3, 4]

Explanation:

After 1st rotation → [7, 1, 2, 3, 4, 5, 6]
After 2nd rotation → [6, 7, 1, 2, 3, 4, 5]
After 3rd rotation → [5, 6, 7, 1, 2, 3, 4]

input:
5 2
10 20 30 40 50

output:
40 50 10 20 30

input:
5 3
7 8 9 1 2

output:
9 1 2 7 8
* */
public class RotateArray {

    static void reverse(int[] arr, int left, int right){

        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    static void rotate(int[] arr, int k){

        int n = arr.length;

        if(n==0)
            return;

        k = k%n;  // handle ...k > n

        reverse(arr, 0, n-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);
    }

    public static void main(String[] args) {

        int k = 3;

        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        rotate(arr, k);

        System.out.println("\nafter rotation:");

        for(int x: arr){
            System.out.print(x+" ");
        }
    }
}
