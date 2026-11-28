package graph.problems.dfs;

// LeetCode 79. Word Search

/*

Given an m x n grid of characters board and a string word, return true if word exists in the grid.

The word can be constructed from letters of sequentially adjacent cells,
 where adjacent cells are horizontally or vertically neighboring.
The same letter cell may not be used more than once.

Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
Output: true

Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
Output: true

Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
Output: false
* */

public class WordSearch {

    private static boolean dfs(char[][] board, String word, int i, int j, int k){
        int m = board.length;
        int n = board[0].length;
        int p = word.length();

        if( k == p)
            return true;

        if(i < 0 || i>=m || j < 0 || j >= n || board[i][j] != word.charAt(k))
            return false;

        char temp = board[i][j];

        board[i][j] = '#'; // marked cell as visited

        boolean found = dfs(board, word, i+1, j, k+1) ||
                dfs(board, word, i-1, j, k+1) ||
                dfs(board, word, i, j+1, k+1) ||
                dfs(board, word, i, j-1, k+1);

        board[i][j] = temp; // restore old value of cell

        return found;
    }

    public static boolean searchWord(char[][] board, String word){

        int m = board.length;
        int n = board[0].length;
        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++){
                boolean found = dfs(board, word, i, j, 0);
                if(found){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        char[][] board = {{'a', 'b', 'c', 'e'},
                {'s', 'f', 'c', 's'},
                {'a', 'd', 'e', 'e'}};   // 3 * 4 matrix : m = 3, n = 4

        String word = "abcced";

        String found = searchWord(board, word) ? "YES" : "NO";

        System.out.print(found);
    }
}
