package backtracking;

/*
Equal Line Segments

Consider a line of length N.
The line is divided into 4 parts.
 Assume it has four parts of lengths a, b, c, and d, respectively.
 out of these four parts, there are 2 pairs of parts which are equal in length.
 However, not all four parts are equal in length. i.e. a == b and c == d but b != c.
  To conclude, we need 2 pairs of equal segments of a line.
  Determine how many ways we can divide this line into these 4 parts: a, b, c, d.

eg.

input:
N = 14

possible pairs:
(a, b)   (c, d)
----------------
(1, 1)   (6, 6)
(2, 2)   (5, 5)
(3, 3)   (4, 4)

output:
count = 3

Note: All pairs should be distinct. We cannot have same pair repeatedly.
eg. for above example; if we consider a new pair (a= 4, b=4) and (c=3, d=3); it is invalid.
since (3, 3) and (4, 4) have been already taken.
* */



import java.util.HashMap;
import java.util.Map;

public class EqualSegments {

    public static void main(String[] args) {

        int n = 16;
        //int count = countEqualSegments(n);

        int count = countEqualLineSegments(n);

        System.out.print(count);
    }

    // incorrect approach
    private static int countEqualSegments(int n) {

        if(n % 2 != 0){   // if length of n is odd; we cannot have 2 pairs of equal segments.
            return 0;
        }

        // 2 - pointers approach on HashMap

        Map<Integer, Integer> pairs = new HashMap<>();

        int count = 0;
        int i = 1;
        int j = n - 2;

        pairs.put(i, i);
        pairs.put(j/2, j/2);

        int a = i;
        int b = j/2;

        if((2 * a + 2 * b) == n) {
            count++;
        }
        i++;
        j--;

        while(i < j){
            if(!pairs.containsKey(i)){
                a = i;
                pairs.put(a, a);
                i++;
                if(!pairs.containsKey(j/2)) {
                    b = (j/2);
                    pairs.put(b, b);
                    j--;
                }
                if((2 * a + 2 * b) == n){
                    count++;
                }
            }
        }
        return count;
    }

    /*
Problem Recap :

We need to divide a line of total length N into 4 parts:
a, b, c, d

Conditions:

a == b

c == d

b != c

2a + 2c = N
→ a + c = N / 2

(a, b) and (c, d) are distinct pairs
→ (a, b) and (c, d) are not the same.

We’re asked to count distinct valid pairs (a,b), (c,d).

Mathematical Derivation

From a + c = N / 2, we can iterate possible integer a values.

a can range from 1 to N/4 - 1
(because a != c and both must be positive integers)

Then c = N/2 - a

We just need to ensure a != c.

eg.
N = 14
(a + c) = 7 ...(a + b) == (N/2)

a    c     valid
1    6       T
2    5       T
3    4       T
    * */

    private static int countEqualLineSegments(int n) {

        // N must be even (since 2a + 2c = N)
        if (n % 2 != 0) {
            return 0;
        }

        int count = 0;
        int half = n / 2;

        // Iterate possible a values
        for (int a = 1; a < half / 2; a++) {
            int c = half - a;

            if (a != c) {
                count++;
            }
        }

        return count;
    }

    // alternate efficient approach using formula:

    /*
    We observed that valid a ranges from 1 to (N/4 - 1).

    count = (N / 4) - 1,   if N % 4 == 0
count = floor(N / 4),  if N % 4 != 0 but N even
count = 0,              if N odd

example:

| N  | Formula result | Valid pairs                          |
| -- | -------------- | ------------------------------------ |
| 14 | floor(14/4)=3  | ✅ 3                                  |
| 16 | (16/4)-1=3     | ✅ (1,1)(7,7), (2,2)(6,6), (3,3)(5,5) |
| 10 | floor(10/4)=2  | ✅ (1,1)(4,4), (2,2)(3,3)             |

    * */

    private static int countEqualSegmentsFormula(int n) {
        if (n % 2 != 0) return 0;
        return (n % 4 == 0) ? (n / 4 - 1) : (n / 4);
    }

}


