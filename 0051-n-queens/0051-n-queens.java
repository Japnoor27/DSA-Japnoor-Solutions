
class Solution {

    public List<List<String>> solveNQueens(int n) {
        int board[][] = new int[n][n];

        List<List<String>> sol = new ArrayList<>();

        solveNQUtil(board, 0, n, sol);

        return sol;
    }

    boolean isSafe(int board[][], int row, int col, int N) {

        // Check current column
        for(int i=0; i<row; i++)
            if(board[i][col] == 1) return false;

        // Upper-left diagonal
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--,j--)
            if(board[i][j] == 1) return false;

        // Upper-right diagonal
        for(int i=row-1, j=col+1; i>=0 && j<N; i--,j++)
            if(board[i][j] == 1) return false;

        return true;
    }

    void solveNQUtil(int board[][], int row, int N,
                     List<List<String>> sol) {

        if(row == N) {
            List<String> ans = new ArrayList<>();

            for(int i=0; i<N; i++) {
                String s = "";

                for(int j=0; j<N; j++) {
                    if(board[i][j] == 1)
                        s += "Q";
                    else
                        s += ".";
                }

                ans.add(s);
            }

            sol.add(ans);
            return;
        }

        for(int j=0; j<N; j++) {

            if(isSafe(board, row, j, N)) {

                board[row][j] = 1;

                solveNQUtil(board, row+1, N, sol);

                board[row][j] = 0;
            }
        }
    }
}
