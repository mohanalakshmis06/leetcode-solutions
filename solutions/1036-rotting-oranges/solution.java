class Solution {
    public int orangesRotting(int[][] grid) {
        if(grid==null || grid.length==0)
        return -1;
        Queue<int[]> rot=new LinkedList<>();
        int countfresh=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                {
                    rot.offer(new int[]{i,j});
                }
                else if(grid[i][j]==1)
                {
                    countfresh++;
                }
            }
        }
        int minute=0;//track of minutes
        if(countfresh==0)
            return minute;
        int[] dx=new int[]{-1,1,0,0};
        int[] dy=new int[]{0,0,-1,1};
        while(!rot.isEmpty())
        {
            minute++;
            int size=rot.size();
            for(int i=0;i<size;i++)
            {
                int[] point=rot.poll();
                for(int j=0;j<4;j++)//checking all 4 directions around a rotten orange
                {
                    int x=point[0]+dx[j];
                    int y=point[1]+dy[j];
                    if(x<0 || x>=grid.length || y<0 || y>=grid[0].length || grid[x][y]==2 || grid[x][y]==0)
                        continue;
                    grid[x][y]=2;
                    rot.offer(new int[]{x,y});
                    countfresh--;
                }
            }
        }
        return countfresh==0? minute-1:-1;
    }
}
