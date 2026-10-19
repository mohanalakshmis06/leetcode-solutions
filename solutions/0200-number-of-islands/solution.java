class Solution {
    public void dfs(int r,int c,char[][] grid)
    {
        if(r<0 || r>=grid.length || c<0 || c>=grid[0].length || grid[r][c]=='0') //•  Once you sink the current cell by setting grid[r][c] = '0', your code immediately calls dfs(r-1, c, grid) (Up). If that cell happens to be water ('0'), your function won't stop! It will just sink it to '0' again and continue searching indefinitely until the computer runs out of stack memory.

            return;
        //sink the island as mark for the visited land
        grid[r][c]='0';
        dfs(r-1,c,grid);//up
        dfs(r+1,c,grid);//down
        dfs(r,c-1,grid);//left
        dfs(r,c+1,grid);//right
    }
    public int numIslands(char[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]=='1')
                {
                count++;
                dfs(i,j,grid);
                }
            }
        }
        return count;
    }
}
