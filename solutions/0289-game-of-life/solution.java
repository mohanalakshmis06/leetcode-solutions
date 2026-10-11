class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length;
        int n=board[0].length;
        int[] dx={-1,-1,0,1,1,1,0,-1};
        int[] dy={0,1,1,1,0,-1,-1,-1};
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(board[i][j]==1)
                {
                    int count=0;
                    for(int k=0;k<8;k++)
                    {
                        int nexti=i+dx[k];
                        int nextj=j+dy[k];
                        if(nexti>=0 && nexti<m && nextj>=0 && nextj<n)
                        {
                            if(board[nexti][nextj]==1||board[nexti][nextj]==-2)
                            count++;
                        }
                    }
                    if(count<2)
                    board[i][j]=-2;
                    else if(count>3)
                    board[i][j]=-2;//-2 means update to dead previous live, -1 means update to live previous dead
                }
                else
                {
                    int count=0;
                    for(int k=0;k<8;k++)
                    {
                        int nexti=i+dx[k];
                        int nextj=j+dy[k];
                        if(nexti>=0 && nexti<m && nextj>=0 && nextj<n)
                        {
                            if(board[nexti][nextj]==1||board[nexti][nextj]==-2)
                            count++;
                        }
                    }
                    if(count==3)
                    board[i][j]=-1;
                }
            }
        }
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(board[i][j]==-1)
                board[i][j]=1;
                else if(board[i][j]==-2)
                board[i][j]=0;
            }
        }
    }
}
