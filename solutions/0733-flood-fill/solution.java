class Solution {
    public void dfs(int r,int c,int[][] image,int initialcolor,int color)
    {
        if(r<0 || r>=image.length || c<0 || c>=image[0].length || image[r][c]!=initialcolor)
            return;
        image[r][c]=color;
        dfs(r-1,c,image,initialcolor,color);
        dfs(r+1,c,image,initialcolor,color);
        dfs(r,c-1,image,initialcolor,color);
        dfs(r,c+1,image,initialcolor,color);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int initialcolor=image[sr][sc];
        if(initialcolor==color)
            return image;
        dfs(sr,sc,image,initialcolor,color);
            return image;
    }
}
