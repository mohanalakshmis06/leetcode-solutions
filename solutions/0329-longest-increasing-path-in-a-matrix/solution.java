class Solution {
    public int dfs(int[][] matrix,int r,int c,int[][] memo)
    {
        if(memo[r][c]!=0)
        return memo[r][c];
        int rows=matrix.length;
        int cols=matrix[0].length;
        int maxfromhere=1;
        int[][] dir={{-1,0},{1,0},{0,-1},{0,1}};
        for(int[] x:dir)
        {
            int r1=r+x[0];
            int c1=c+x[1];
            if(r1>=0 && r1<rows && c1>=0 && c1<cols && matrix[r1][c1]>matrix[r][c])
            {
                int currentlen=1+dfs(matrix,r1,c1,memo);
                maxfromhere=Math.max(currentlen,maxfromhere);
            }
        }
        memo[r][c]=maxfromhere;
        return maxfromhere;
    }
    public int longestIncreasingPath(int[][] matrix) {
        int rows=matrix.length;
        if(matrix==null||rows==0)
        return 0;
        int cols=matrix[0].length;
        int[][] memo=new int[rows][cols];
        int maxlength=0;
        for(int r=0;r<rows;r++)
        {
            for(int c=0;c<cols;c++)
            {
                int currentlength=dfs(matrix,r,c,memo);
                maxlength=Math.max(maxlength,currentlength);
            }
        }
        return maxlength;
    }
}
