class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        boolean[][] vis=new boolean[m][n];
        //dfs for first & last column
        for(int i=0;i<m;i++)
        {
            if(board[i][0]=='O' && vis[i][0]==false)
            {
                dfs(i,0,board,vis);
            }
            if(board[i][n-1]=='O' && vis[i][n-1]==false)
            {
                dfs(i,n-1,board,vis);
            }          
        }
        //dfs for first row & last row
        for(int j=0;j<n;j++)
        {
            if(board[0][j]=='O' && vis[0][j]==false)
            {
                dfs(0,j,board,vis);
            }
            if(board[m-1][j]=='O' && vis[m-1][j]==false)
            {
                dfs(m-1,j,board,vis);
            }          
        }
        //other non visited zero form the surrounded region
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(board[i][j]=='O'&&vis[i][j]==false)
                {
                    board[i][j]='X';
                }
            }
        }
    }
    public void dfs(int r,int c,char[][] board,boolean[][] vis)
    {
        if(r<0 || r>=board.length || c<0 || c>=board[0].length || vis[r][c]==true || board[r][c]=='X')
            return;
        vis[r][c]=true;
        dfs(r+1,c,board,vis);
        dfs(r-1,c,board,vis);
        dfs(r,c-1,board,vis);
        dfs(r,c+1,board,vis);
    }
}
