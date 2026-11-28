package array.math.two_pointers;

/*
LeetCode 455. Assign Cookies

( Cookie distribution )

You are a generous parent and have a collection of cookies to give to your children.
Each child can receive at most one cookie.

Each child has a greed factor g[i], which is the minimum size of a cookie
that will make the child happy.

Each cookie has a size s[j].
A child will be content if the size of the cookie they receive is
greater than or equal to their greed factor.

Your task is to maximize the number of content children and return that number.
* */

/*
input:
2
4 3
2 3 1 4
1 3 2
3 5
1 2 2
2 3 1 4 5

output:
3
3

Explanation:
Test case 1: Children have greed factors [2,3,1,4] and cookies [1,3,2].

Assign cookie 1 ? child with greed 1
Assign cookie 2 ? child with greed 2
Assign cookie 3 ? child with greed 3
The child with greed 4 cannot be satisfied. Maximum content children = 3
Test case 2: Children [1,2,2] and cookies [2,3,1,4,5]

Assign cookie 1 ? child with greed 1
Assign cookie 2 ? child with greed 2
Assign cookie 3 ? child with greed 2
All children are content. Maximum content children = 3
* */

import java.util.Arrays;

public class CookieDistribution {

    static int maxContentChildren(int[] g, int[] s) {

        /*
        g : Greed Factor
        s : Size of Cookie
        */

        int n = g.length;
        int m = s.length;

        Arrays.sort(g);
        Arrays.sort(s);

        int count = 0;

        int i = 0; // iterate over greed[]
        int j = 0; // iterate over sizes[]

        while(i < n && j < m){
            if(g[i] <= s[j]){
                count++;
                i++;
            }
            j++;
        }
        return count;
    }

    public static void main(String[] args) {

        int[] g = {2, 3, 1, 4};
        int[] s = {1, 3, 2};

        int count = maxContentChildren(g, s);

        System.out.print(count);
    }
}
