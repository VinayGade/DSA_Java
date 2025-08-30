package search.practice;

/*
 Index of last occurrence

Find the index of the last occurrence of element in sorted array.

arr[] = [5, 10, 10, 15, 15]
x = 15

output: 4
* */

public class IndexLastOccurrence {

    static int findLastOccurrence(int[] arr, int key){

        int n = arr.length;
        int last = -1;
        int left = 0;
        int right = n-1;

        while(left <= right){

            int mid = (left + right) / 2;

            if(arr[mid] < key){
                left = mid + 1;
            }else if(arr[mid] > key){
                right = mid - 1;
            }else{
                /*
                if(mid != (n-1) || arr[mid] != arr[mid + 1]){
                    last = mid;
                    break;
                }else{
                    left = mid + 1;
                }
                 */
                last = mid;
                left = mid + 1;
            }
        }
        return last;
    }

    public static void main(String[] args) {

        int[] arr = {5, 10, 10, 15, 15};
        int x = 15;

        int lastOccurrence = findLastOccurrence(arr, x);

        System.out.println(lastOccurrence);
    }
}
