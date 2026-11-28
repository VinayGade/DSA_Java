package hashing;

import java.util.HashMap;
import java.util.Map;

public class EqualArrays {

    public static boolean checkEqual(int a[], int b[]) {
        int n = a.length, m = b.length;
        if (n != m)
            return false;

        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        int count = 0;

        for(int i=0; i<n; i++){

            if(!map.containsKey(a[i])){
                map.put(a[i], 1);
            }else{
                count = map.get(a[i]);
                count++;
                map.put(a[i], count);
            }
        }

        for (int i = 0; i < n; i++) {
            if (!map.containsKey(b[i]))
                return false;
            if (map.get(b[i]) == 0)
                return false;
            count = map.get(b[i]);
            --count;
            map.put(b[i], count);
        }

        return true;
    }

    public static void main(String[] args) {

        int a[] = {1, 2, 5, 4, 0};
        int b[] = {2, 4, 5, 0, 1};

        boolean equal = checkEqual(a, b);
        System.out.println(equal ? "equal" : "not equal");
    }
}
