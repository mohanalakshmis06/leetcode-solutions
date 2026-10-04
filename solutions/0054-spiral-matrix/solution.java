class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int x=0,y=0;
        //x=cols,y=rows
        int dx=1,dy=0;//right movement
        int rows=matrix.length;
        int cols=matrix[0].length;
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<rows*cols;i++)
        {
            res.add(matrix[y][x]);
            matrix[y][x]=-101;
            if(!(0<=x+dx && x+dx<cols && y+dy<rows && 0<=y+dy)||matrix[y+dy][x+dx]==-101)
            {
                int temp=dx;
                dx=-dy;
                dy=temp;
            }
            x+=dx;
            y+=dy;
        }
        return res;
    }
}
