package array.math.string;

import java.util.Scanner;

// Chef and the Wildcard Matching

/*
Chef wants to implement wildcard pattern matching supporting only the wildcard '?'.
 The wildcard character '?' can be substituted by any single lower case English letter for matching.
 He has two strings X and Y of equal length, made up of lower case letters and the character '?'.
 He wants to know whether the strings X and Y can be matched or not.

 input:
 2
s?or?
sco??
stor?
sco??

output:
Yes
No

Explanation :

Test case 1:

One of the possible ways to match both the strings is "score".

Test case 2:

 There exists no way to fill the ? such that the strings become equal.
 Thus, the answer is No.

* */

public class WildCardMatching {

    static boolean matched(String x, String y){

        char[] ax = x.toCharArray();
        char[] ay = y.toCharArray();

        int n = ax.length;

        for(int i=0; i<n; i++){
            if(ax[i] == ay[i]){
                continue;
            }else{
                if(ax[i] == '?'){
                    ax[i] = ay[i];
                }else if(ay[i] == '?'){
                    ay[i] = ax[i];
                }else{
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            String x = scanner.next();
            String y = scanner.next();

            String match = matched(x, y) ? "Yes" : "No";

            System.out.println(match);
        }
    }
}
