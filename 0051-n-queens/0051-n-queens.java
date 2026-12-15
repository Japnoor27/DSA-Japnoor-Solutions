
class Solution {

    public List<List<String>> solveNQueens(int n) {
        int board[][] = new int[n][n];

        List<List<String>> sol = new ArrayList<>();

        solveNQUtil(board, 0, n, sol);

        return sol;
    }

    int isSafe(int board[][], int row, int col, int N) {

        for(int i=0; i<col; i++)
            if(board[row][i] == 1) return 0;

        for(int i=row-1, j=col-1; i>=0 && j>=0; i--,j--)
            if(board[i][j] == 1) return 0;

        for(int i=row+1, j=col-1; i<N && j>=0; i++,j--)
            if(board[i][j] == 1) return 0;

        return 1;
    }

    boolean solveNQUtil(int board[][], int col, int N,
                        List<List<String>> sol) {

        if(col == N) {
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
            return true;
        }

        boolean found = false;

        for(int i=0; i<N; i++) {
            if(isSafe(board, i, col, N) == 1) {

                board[i][col] = 1;

                if(solveNQUtil(board, col+1, N, sol))
                    found = true;

                board[i][col] = 0;
            }
        }

        return found;
    }
}
