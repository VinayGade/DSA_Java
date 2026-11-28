package stack.practice;

import java.util.Scanner;
import java.util.Stack;

//CodeChef: Stack and Queues: Compilers and Parsers

/*
For an expression to be valid, a “<” symbol must always have a corresponding “>” character
somewhere (not necessary immediately) after it. Moreover, each “>” symbol should correspond
to exactly one “<” symbol.

So, for instance, the instructions:
<>
<>
<><>

are all valid. While:
>>
><><
are not.

Given some expressions which represent some instructions to be analyzed, you should tell
the length of the longest prefix of each of these expressions that is valid,
or 0 if there's no such a prefix.
* */

/*
input:
3
<<>>
><
<>>>

Output:
4
0
2
* */
public class CompilersParsers {

    public static void main(String[] args) throws java.lang.Exception {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        for (int i = 0; i < n; i++) {
            String expression = scanner.nextLine();
            int count = compile(expression);
            System.out.println(count);
        }
    }

    // Approach 1 : partially correct logic

    public static int longestPrefixLength(String expression) {

        char[] arr = expression.toCharArray();

        int n = arr.length;

        if(arr[0] == '>')
            return 0;

        Stack<Character> stack = new Stack<>();

        int length = 0;
        int i = 0;
        while(i < n){
            if(arr[i] == '<'){
                stack.push(arr[i]);
                length++;
            }
            else{
                if(stack.isEmpty())
                    break;
                else{
                    stack.pop();
                    length++;
                }
            }
            i++;
        }
        return length;
    }

    // Approach 2 : using Stack and 2 counters: maxValidLength, currentLength

    static int compile(String expression) {

        int maxValidLength = 0;
        int currentLength = 0;
        char[] exp = expression.toCharArray();
        Stack<Character> symbols = new Stack<>();

        for (int i = 0; i < exp.length; i++) {
            if (exp[i] == '<') {
                symbols.push('<');
            } else if (exp[i] == '>') {
                if (!symbols.isEmpty() && symbols.peek() == '<') {
                    symbols.pop();
                    currentLength += 2; // Increment by 2 as we have matched a pair
                    if (symbols.isEmpty()) {
                        maxValidLength = currentLength;
                    }
                } else {
                    break;
                }
            }
        }
        return maxValidLength;
    }

    // Approach 3 : Clean Code (without using Stack)
    public static int compileParse(String expression) {

        int balance = 0;
        int length = 0;
        for(int i = 0; i < expression.length(); i++){
            if(expression.charAt(i) == '<')
                balance++;
            else
                balance--;
            if(balance < 0)
                break;
            if(balance == 0)
                length = i + 1;
        }
        return length;
    }
}
