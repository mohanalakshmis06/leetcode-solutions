/*
 To check what original element from a ends up at position (i, j) in the rotated matrix b, you look backwards:
 $0^\circ$ Rotation: a[i][j] stays at b[i][j]
 $90^\circ$ Rotation: The element coming into b[i][j] is from a[n - j - 1][i]
 $180^\circ$ Rotation: The element coming into b[i][j] is from a[n - i - 1][n - j - 1]
 $270^\circ$ Rotation: The element coming into b[i][j] is from a[j][n - i - 1]
*/
class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        //mat and target are same dimension square matrices
        int m=mat.length;
        int n=mat[0].length;
        int c0=0,c90=0,c180=0,c270=0;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(mat[i][j]==target[i][j])
                c0++;
                if(mat[i][j]==target[n-j-1][i])
                c90++;
                if(mat[i][j]==target[n-i-1][n-j-1])
                c180++;
                if(mat[i][j]==target[j][n-i-1])
                c270++;
            }
        }
        if(c0==n*n||c90==n*n||c180==n*n||c270==n*n)//n==m as square matrices
        return true;
        else
        return false;
    }
}
