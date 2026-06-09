class Solution {
    public boolean exist(char[][] board, String word) {
        ArrayList<String> al = new ArrayList<>();
        int row = board.length;
        int col = board[0].length;
        boolean ans;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (board[i][j] == word.charAt(0)) {
                    ans = solve(board, word, i, j, 0);
                    if (ans) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isValid(int row, int col, char[][] board, String word, int k) {
        if (row >= 0 && col >= 0 && row < board.length && col < board[0].length
                && board[row][col] == word.charAt(k)) {
            return true;
        }
        return false;
    }

    public boolean solve(char[][] board, String word, int row, int col, int k) {
        if (word.length() == k) {
            return true;
        }

        if (isValid(row, col, board, word, k)) {
            board[row][col] = ' ';

            if (solve(board, word, row + 1, col, k + 1)) {
                return true;
            }
            if (solve(board, word, row - 1, col, k + 1)) {
                return true;
            }
            if (solve(board, word, row, col + 1, k + 1)) {
                return true;
            }
            if (solve(board, word, row, col - 1, k + 1)) {
                return true;
            }

            board[row][col] = word.charAt(k);
        }
        return false;

    }

}
