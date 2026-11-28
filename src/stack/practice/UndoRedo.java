package stack.practice;

import java.util.Scanner;
import java.util.Stack;

public class UndoRedo {

    class Solution {
        public String doc = "";
        Stack<Character> redost = new Stack<>();

        // append operation
        public void append(char X) {
            doc += X;

            // clear redo stack on new write
            while (!redost.isEmpty()) redost.pop();
        }

        // undo operation
        public void undo() {
            if (!doc.isEmpty()) {
                char last = doc.charAt(doc.length() - 1);
                doc = doc.substring(0, doc.length() - 1);
                redost.push(last);
            }
        }

        // redo operation
        public void redo() {
            if (!redost.isEmpty()) {
                char ch = redost.pop();
                doc += ch;
            }
        }

        // read operation
        public String read() { return doc; }
    }

    public static void main(String[] args) {

        UndoRedo.Solution solution = new UndoRedo().new Solution();

        Scanner scanner = new Scanner(System.in);

        

    }
}
