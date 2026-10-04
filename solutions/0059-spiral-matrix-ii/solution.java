class Solution {
    public int[][] generateMatrix(int n) {
        int[][] matrix=new int[n][n];
        int x=0;
        int y=0;
        int dx=1;
        int dy=0;
        for(int i=1;i<=n*n;i++)//total n*n cells
        {
            matrix[y][x]=i;
            if(!(0<=x+dx && x+dx<n && y+dy<n && 0<=y+dy) || matrix[y+dy][x+dx]!=0)
            {
                int temp=dx;
                dx=-dy;
                dy=temp;
            }
            x+=dx;
            y+=dy;
        }
        return matrix;
    }
}
