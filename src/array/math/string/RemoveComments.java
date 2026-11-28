package array.math.string;

// LeetCode 722. Remove Comments

/*
Given a C++ program, remove comments from it.
The program source is an array of strings source where source[i] is the ith line of the source code.
This represents the result of splitting the original source code string by the newline character '\n'.

In C++, there are two types of comments, line comments, and block comments.

1. The string "//" denotes a line comment, which represents that it and
   the rest of the characters to the right of it in the same line should be ignored.

2. The string "/*" denotes a block comment, which represents that all characters
  until the next (non-overlapping) occurrence of "closing comment" should be ignored.
  (Here, occurrences happen in reading order: line by line from left to right.)
   To be clear, the string "closing comment" does not yet end the block comment,
    as the ending would be overlapping the beginning.

The first effective comment takes precedence over others.

1. For example, if the string "//" occurs in a block comment, it is ignored.

2. Similarly, if the string "/*" occurs in a line or block comment, it is also ignored.

If a certain line of code is empty after removing comments, you must not output that line:
 each string in the answer list will be non-empty.

 There will be no control characters, single quote, or double quote characters.

 For example, source = "string s = "/* Not a comment. "closing comment";" will not be a test case.

Also, nothing else such as defines or macros will interfere with the comments.

It is guaranteed that every open block comment will eventually be closed, so "/*"
outside of a line or block comment always starts a new comment.

Finally, implicit newline characters can be deleted by block comments.
 Please see the examples below for details.

 After removing the comments from the source code, return the source code in the same format.
* */

/*
Constraints:

1 <= source.length <= 100
0 <= source[i].length <= 80
source[i] consists of printable ASCII characters.
Every open block comment is eventually closed.
There are no single-quote or double-quote in the input.
 */

import java.util.ArrayList;
import java.util.List;

public class RemoveComments {

    public static List<String> removeComments(String[] source) {
        List<String> codeWithoutComments = new ArrayList<>();
        StringBuilder newLine = new StringBuilder();
        boolean inBlock = false;

        for (String line : source) {
            int i = 0;
            int len = line.length();

            // If we are not in a block comment, we start a fresh line canvas.
            // If we ARE in a block comment, we keep appending to the previous line's canvas.
            while (i < len) {
                // Case 1: Currently inside a block comment /* ... */
                if (inBlock) {
                    if (i + 1 < len && line.charAt(i) == '*' && line.charAt(i + 1) == '/') {
                        inBlock = false;
                        i += 2; // Skip the '/'
                    } else {
                        i++;
                    }
                }
                // Case 2: Out of a comment block, looking for comment symbols
                else {
                    // Check for Line Comment "//"
                    if (i + 1 < len && line.charAt(i) == '/' && line.charAt(i + 1) == '/') {
                        break; // Ignore the entire rest of the line
                    }
                    // Check for Block Comment Start "/*"
                    else if (i + 1 < len && line.charAt(i) == '/' && line.charAt(i + 1) == '*') {
                        inBlock = true;
                        i += 2; // Skip the '*'
                    }
                    // It's normal code character
                    else {
                        newLine.append(line.charAt(i));
                        i++;
                    }
                }
            }

            // Only add the line if we aren't currently waiting for a block comment to close
            // AND the accumulated line actually contains characters.
            if (!inBlock && newLine.length() > 0) {
                codeWithoutComments.add(newLine.toString());
                newLine.setLength(0); // Reset the buffer for the next line
            }
        }

        return codeWithoutComments;
    }

    public static void main(String[] args) {

        String[] source = {"/*Test program */", "int main()", "{ ", "  // variable declaration ", "int a, b, c;", "/* This is a test", "   multiline  ", "   comment for ", "   testing */", "a = b + c;", "}"};

        List<String> code = removeComments(source);

        System.out.println("\nBefore removing comments : ");
        System.out.println("Source : \n");

        for(String line : source){
            System.out.println(line);
        }

        System.out.println("\nAfter removing comments : ");
        System.out.println("Source Code: \n");

        for(String newLine : code){
            System.out.println(newLine);
        }
    }

    // Approach 2 : easy
    public List<String> removeCommentsFromCode(String[] source) {
        boolean blockActive = false;
        List<String> result = new ArrayList<String>();
        StringBuilder builder = new StringBuilder();
        for(String line: source){
            if(!blockActive){
                builder = new StringBuilder();
            }
            for(int i=0; i<line.length(); i++){
                char c = line.charAt(i);
                if(!blockActive){
                    if(c=='/'){
                        if(i<line.length()-1 && line.charAt(i+1)=='/'){
                            break;
                        } else if(i<line.length()-1 && line.charAt(i+1)=='*'){
                            i++;
                            blockActive = true;
                        } else{
                            builder.append(c);
                        }
                    } else  {
                        builder.append(c);
                    }
                } else {
                    if(c=='*'){
                        if(i<line.length()-1 && line.charAt(i+1)=='/'){
                            blockActive = false;
                            i++;
                        }
                    }
                }
            }
            if(!blockActive && builder.length()!=0){
                result.add(builder.toString());
            }
        }
        return result;
    }
}
