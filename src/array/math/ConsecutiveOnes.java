package array.math;

/*
input:
5
0 1 1 0 1

output:
2
* */
public class ConsecutiveOnes {

    public static int findMaxConsecutiveOnes(int[] arr) {

        int n = arr.length;

        if(n == 1){
            if(arr[0] == 1)
                return 1;
            else
                return 0;
        }

        int count = 0;
        int maxCount = 0;

        for(int x: arr){

            if(x == 1){
                count++;
                maxCount = Math.max(maxCount, count);
            }else{
                count = 0;
            }
        }

        return maxCount;

        /*
        for(int i=0; i<(n-1); i++){

            if(arr[i] == 1){
                if(count == 0){
                    count++;
                }
                if(arr[i] == arr[i+1]){
                    count++;
                }
            }
        }
        return count;
        */
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 0, 0, 1, 1};

        int count = findMaxConsecutiveOnes(arr);

        System.out.println(count);
    }

}
