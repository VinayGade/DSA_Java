package hashing;

// Union of Arrays with Duplicates

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 Union of Arrays with Duplicates:

 You are given two arrays a[] and b[], return the Union of both the arrays in any order.

 The Union of two arrays is a collection of all distinct elements present in
 either of the arrays.
 If an element appears more than once in one or both arrays,
 it should be included only once in the result.

 Note: Elements of a[] and b[] are not necessarily distinct.
 return the Union in any order but the driver code will print the result in sorted order only

 Input: a[] = [1, 2, 3, 2, 1], b[] = [3, 2, 2, 3, 3, 2]
 Output: [1, 2, 3]
 Explanation: Union set of both the arrays will be 1, 2 and 3.

 Input: a[] = [1, 2, 3], b[] = [4, 5, 6]
 Output: [1, 2, 3, 4, 5, 6]
 Explanation: Union set of both the arrays will be 1, 2, 3, 4, 5 and 6.

 Input: a[] = [1, 2, 1, 1, 2], b[] = [2, 2, 1, 2, 1]
 Output: [1, 2]
 Explanation: Union set of both the arrays will be 1 and 2.
 */
public class ArrayUnion {

    public static ArrayList<Integer> findUnion(int[] a, int[] b) {

        Set<Integer> seta = new HashSet<>();

        for(int x: a){
            seta.add(x);
        }

        Set<Integer> setb = new HashSet<>();

        for(int y: b){
            seta.add(y);
        }

        TreeSet<Integer> union = new TreeSet<>();

        for(int u: seta){
            union.add(u);
        }
        for(int v: setb){
            union.add(v);
        }

        ArrayList<Integer> unionList = new ArrayList<>();
        unionList.addAll(union);

        return unionList;
    }

    public static void main(String[] args) {

        int a[] ={1, 2, 3, 2, 1};
        int b[] = {3, 2, 2, 3, 3, 2};

        ArrayList<Integer> union = findUnion(a, b);

        for(int x: union){
            System.out.print(x+" ");
        }
    }
}
