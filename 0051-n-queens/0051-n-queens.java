class Solution {
    public int isSafe(int[][] board,int row,int col,int n){
        for(int i=0;i<col;i++) if(board[row][i]==1) return 0;
        for(int i=row-1,j=col-1;i>=0 && j>=0 ; i--,j--) if(board[i][j]==1) return 0;
        for(int i=row+1,j=col-1 ; i<n && j>=0 ;i++ , j--) if(board[i][j]==1) return 0;
        return 1;
    }
     public boolean solveNQUtil(int[][]board,int col,int n,List<List<String>>res){
        if(col==n){
            List<String> ans=new ArrayList<>();
            for(int i=0;i<n;i++){
                String s="";
                for(int j=0;j<n;j++){
                    if(board[i][j]==1){
                        s+="Q";
                    }
                    else{
                        s+=".";
                    }
                }
                ans.add(s);
            }
            res.add(ans);
            return true;
        }
        boolean found=false;
        for(int i=0;i<n;i++){
            if(isSafe(board,i,col,n)==1){
                board[i][col]=1;
                if(solveNQUtil(board,col+1,n,res)){
                    found=true;
                
                }
            }
            board[i][col]=0;
        }
        return found;
     }
    public List<List<String>> solveNQueens(int n) {
        int[][] board=new int[n][n];
        List<List<String>> res=new ArrayList<>();
        solveNQUtil(board,0, n,res);
return res;
        
    }
}