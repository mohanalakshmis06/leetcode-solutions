class Solution {
    public int[] findDiagonalOrder(int[][] matrix) {
        if(matrix==null || matrix.length==0)
        return new int[0];
        int m=matrix.length;
        int n=matrix[0].length;
        int[] res=new int[m*n];
        int row=0;
        int col=0;
        for(int i=0;i<m*n;i++)
        {
            res[i]=matrix[row][col];
            if((row+col)%2==0)//even--up right
            {
                // FIX: Check right wall first to handle top-right corner safely
                if(col==n-1)
                row++;
                else if(row==0)
                col++;
                else
                {
                    row--;//up
                    col++;//right
                }
            }
            else//odd-->down left
            {
                // FIX: Check bottom wall first to handle bottom-left corner safely
                if(row==m-1)
                col++;
                else if(col==0)
                row++;
                else
                {
                    col--;//left
                    row++;//down
                }
            }
        }
        return res;
    }
}
