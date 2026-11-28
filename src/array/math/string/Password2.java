package array.math.string;

/*
1. Password must contain at least one lower case letter

2. Password must contain at least one upper case letter strictly inside
(first or the last character won’t be considered)

3. Password must contain at least one digit strictly inside

4. Password must contain at least one special character
from the set {'@', '#', '%', '&', '?' } strictly inside

5. Password must be at least 10 characters in length, but it can be longer.

input:

3
#cookOff#P1
U@code4CHEFINA
gR3@tPWD

output:
NO
YES
NO
* */

import java.util.Scanner;

public class Password2 {

    static boolean isValidPassword(String s){
        int n = s.length();

        if(n < 10)
            return false;  // Condition (5)

        char[] password = s.toCharArray();

        char first = password[0];
        char last = password[n-1];

        boolean digit = false;
        boolean lower = false;
        boolean upper = false;
        boolean special = false;

        // Condition (2), (3)
        /*
        if(Character.isDigit(first) || Character.isDigit(last) ||
            Character.isUpperCase(first) || Character.isUpperCase(last))
            return false;
            */

        for(int i = 0; i < n; i++){
            if(Character.isDigit(password[i])){ // Condition (3)
                if(i > 0 && i < (n-1))
                    digit = true;
            }
            else if(Character.isUpperCase(password[i])){ // Condition (2)
                if(i > 0 && i < (n-1))
                    upper = true;
            }
            else if(Character.isLowerCase(password[i])){ // Condition (1)
                lower = true;
            }
            else if(password[i] == '@' ||
                    password[i] == '#' ||
                    password[i] == '%' ||
                    password[i] == '&' ||
                    password[i] == '?'){       // Condition (4)

                if(i > 0 && i < (n-1))
                    special = true;
            }else continue;
        }

        return digit && upper && lower && special;
    }

    // Approach 2 : easy and efficient

    static boolean isValid(String s) {
        int n = s.length();
        if (n < 10) return false;

        boolean lower = false;
        boolean upperInside = false;
        boolean digitInside = false;
        boolean specialInside = false;

        String specialChars = "@#%&?";

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            // Condition 1: Lower case anywhere
            if (Character.isLowerCase(c)) lower = true;

            // Conditions 2, 3, 4: Strictly inside
            if (i > 0 && i < n - 1) {
                if (Character.isUpperCase(c)) upperInside = true;
                if (Character.isDigit(c)) digitInside = true;
                if (specialChars.indexOf(c) != -1) specialInside = true;
            }
        }

        return lower && upperInside && digitInside && specialInside;
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();
        while(--t >= 0){
            String s = scanner.next();
            String valid = isValidPassword(s) ? "YES" : "NO";
            System.out.println(valid);
        }
    }
}
