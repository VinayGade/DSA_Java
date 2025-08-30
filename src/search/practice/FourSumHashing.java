package search.practice;

/*
Hashing - Four Sum

CodeChef: practice : microsoft-interview-questions

Given an array a[] of n integers and target x ,
return an array of all the unique quadruplets

unique quadruple: (a+b+c+d) == x

input:
3
4 4
1 1 1 1
4 5
1 1 1 1
6 6
1 2 3 2 1 0

output:

1
1 1 1 1
0
2
0 1 2 3
1 1 2 2
* */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class FourSumHashing {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            int N = scanner.nextInt();
            int X = scanner.nextInt();

            int[] a = new int[N];

            for (int i = 0; i < N; i++) {
                a[i] = scanner.nextInt();
            }

            Arrays.sort(a);

            List < List < Integer >> quadruples = fourSum(a, X);

            int m = quadruples.size();
            System.out.println(m);

            for (List < Integer > quadruple: quadruples) {

                if (m > 0) {

                    System.out.print(quadruple.get(0) + " " +
                            quadruple.get(1) + " " + quadruple.get(2) + " " +
                            quadruple.get(3));

                    System.out.println();
                }
            }
        }
        scanner.close();
    }

    static List <List< Integer >> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List < List < Integer >> result = new ArrayList< >();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            for (int j = i + 1; j < n; j++) {
                if (j > (i + 1) && nums[j] == nums[j - 1])
                    continue;

                int start = j + 1;
                int end = n - 1;

                while (start < end) {

                    long sum = nums[i];
                    sum += nums[j];
                    sum += nums[start];
                    sum += nums[end];

                    if (sum == target) {

                        result.add(Arrays.asList(
                                nums[i], nums[j], nums[start], nums[end]));
                        int low = nums[start];
                        int high = nums[end];
                        start++;
                        end--;

                        while (start < end && nums[start] == low)
                            start++;

                        while (start < end && nums[end] == high)
                            end--;
                    } else if (sum > target)
                        end--;
                    else
                        start++;
                }
            }
        }
        return result;
    }
}
