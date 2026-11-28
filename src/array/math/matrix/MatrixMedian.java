package array.math.matrix;

/*
Matrix Median

given a row-wise sorted 2D matrix of size N * M.
Your task is to find the median of the matrix.

The median is the middle element after sorting all elements of the matrix in non-decreasing order.
It is guaranteed that  N * M is always odd. So the median always exists.

input:
3 3
1 4 9
2 5 6
3 7 8

output:
5

If we flatten and sort the matrix, we get:
1 2 3 4 5 6 7 8 9 The middle element is 5, which is the median.

input:
3 3
10 20 30
5 15 25
1 2 3

Output:
10

Flattened array: [10, 20, 30, 5, 15, 25, 1, 2, 3]
 sorted [1, 2, 3, 5, 10, 15, 20, 25, 30]
 Median = 10

* */
public class MatrixMedian {

    static int findMedian(int[][] matrix, int N, int M) {

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<N; i++){
            min = Math.min(min, matrix[i][0]);
            max = Math.max(max, matrix[i][M-1]);
        }

        int desired = (N * M + 1)/2;

        while(min < max){
            int mid = min + (max - min) / 2;
            long place = 0;
            for(int i=0; i<N; i++){
                place += upperBound(matrix[i], mid);
            }
            if(place < desired)
                min = mid + 1;
            else
                max = mid;
        }
        return min;
    }

    static int upperBound(int[] row, int val){
        int left = 0;
        int right = row.length;
        while(left < right){
            int mid = left + (right - left) / 2;
            if(row[mid] <= val)
                left = mid+1;
            else
                right = mid;
        }
        return left;
    }

    public static void main(String[] args) {

        int m = 3;
        int n = 3;

        int[][] matrix = {{1, 4, 9}, {2, 5, 6}, {3, 7, 8}};
        int median = findMedian(matrix, n, m);

        System.out.print(median);

    }
}
