class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int m=mat.length;
        int n=mat[0].length;
        int r=m-1;
        int c=0;
        while(r>=0 && c<=n-1)
        {
            if(mat[r][c]==target)
            return true;
            else if(mat[r][c]>target)
            r--;
            else 
            c++;
        }
        return false;
    }
}
