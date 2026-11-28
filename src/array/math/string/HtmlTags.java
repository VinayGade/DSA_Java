package array.math.string;

import java.util.Scanner;

/*
HTML Tags:

In addition to Competitive Programming, Chef recently developed an interest in Web Dev and
 started learning HTML.
 Now he wants to create his own HTML Code Editor.
 As a subproblem, he wants to check if a typed HTML closing tag has correct syntax or not.

A closing HTML tag must:

Start with "</"
End with ">"
Have only lower-case alpha-numeric characters as its body (between "</" and ">"). That is, each character of the body should either be a digit or a lower-case English letter.
Have a non-empty body.
Help Chef by printing "Success" if the tag is fine. If not, print "Error".

input:
5
</h1>
Clearly_Invalid
</singlabharat>
</5>
<//aA>

output:
Success
Error
Success
Success
Error
* */
public class HtmlTags {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while(t-- > 0) {
            String tag = scanner.next();
            if(isValidTag(tag))
                System.out.println("Success");
            else
                System.out.println("Error");
        }
    }

    static boolean isValidTag(String s) {
        int n = s.length();

        if (n < 4) {
            return false;
        }
        else if (s.charAt(0) != '<' ||
                s.charAt(1) != '/' ||
                s.charAt(n - 1) != '>') {
            return false;
        }
        else {
            boolean flag = true;
            for (int i = 2; i < n - 1; i++) {
                if ((s.charAt(i) >= 'a' && s.charAt(i) <= 'z') || (s.charAt(i) >= '0' && s.charAt(i) <= '9')) {
                    continue;
                }
                else {
                    flag = false;
                    break;
                }
            }
            return flag;
        }
    }
}
