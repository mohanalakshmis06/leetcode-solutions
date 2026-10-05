class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int[][] res=new int[rows*cols][2];
        int[] dr=new int[]{0,1,0,-1};//right,down,left,up
        int[] dc=new int[]{1,0,-1,0};
        int dir=0;
        int r=rStart;
        int c=cStart;
        int steps=1;
        int count=0;
        res[count++]=new int[]{r,c};
        while(count<rows*cols)
        {
            for(int k=0;k<2;k++)
            {
                for(int i=0;i<steps;i++)
                {
                    r+=dr[dir];
                    c+=dc[dir];
                    if(r>=0 && r<rows && c>=0 && c<cols)
                    {
                        res[count++]=new int[]{r,c};
                    }
                }
                dir=(dir+1)%4;
            }
            steps++;
        }
        return res;
    }
}
