import java.util.LinkedList;
import java.util.Queue;

class Solution {
    class Pair {
        int row;
        int col;
        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public void solve(char[][] board) {
        if (board == null || board.length == 0) return;

        int row = board.length;
        int col = board[0].length;

        boolean[][] visited = new boolean[row][col];
        Queue<Pair> q = new LinkedList<>();

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (i == 0 || j == 0 || i == row - 1 || j == col - 1) {
                    if (board[i][j] == 'O') {
                        board[i][j] = '#';
                        q.offer(new Pair(i, j));
                        visited[i][j] = true;
                    }
                }
            }
        }

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            Pair temp = q.poll();

            for (int i = 0; i < 4; i++) {
                int nr = temp.row + dRow[i];
                int nc = temp.col + dCol[i];

                if (nr >= 0 && nr < row && nc >= 0 && nc < col) {
                    if (board[nr][nc] == 'O' && !visited[nr][nc]) {
                        board[nr][nc] = '#';
                        visited[nr][nc] = true;
                        q.offer(new Pair(nr, nc));
                    }
                }
            }
        }

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (board[i][j] == 'O' && !visited[i][j]) {
                    board[i][j] = 'X';
                } else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }
}
