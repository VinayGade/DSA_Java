package array.math.rotate;

// Rotate Array by One

/*
Given an array arr, rotate the array by one position in clockwise direction.

Input: arr[] = [1, 2, 3, 4, 5]
Output: [5, 1, 2, 3, 4]
Explanation: If we rotate arr by one position in clockwise 5 come to the front
and remaining those are shifted to the end.

Input: arr[] = [9, 8, 7, 6, 4, 2, 1, 3]
Output: [3, 9, 8, 7, 6, 4, 2, 1]
Explanation: After rotating clock-wise 3 comes in first position.

* */
public class Rotate {

    public static void rotate(int[] arr) {
        // rotate array 1 position forward
        int n = arr.length;
        int last = arr[n-1];
        for(int i = (n-2); i >= 0; i--){
            arr[i+1] = arr[i];
        }
        arr[0] = last;
    }

    public static void main(String[] args) {
        int[] arr = {9, 8, 7, 6, 4, 2, 1, 3};

        rotate(arr);

        System.out.println("After Rotation: ");

        for(int x: arr){
            System.out.print(x+" ");
        }
    }
}
