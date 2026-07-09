class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        
        // A safe large number to represent infinity without causing integer overflow bugs
        int INF = m + n; 
        
        // PASS 1: Top-Left to Bottom-Right (Check Up and Left)
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 1) {
                    int top = (r > 0) ? mat[r - 1][c] : INF;
                    int left = (c > 0) ? mat[r][c - 1] : INF;
                    
                    // The distance is the minimum of the two neighbors + 1
                    mat[r][c] = Math.min(top, left) + 1;
                }
            }
        }
        
        // PASS 2: Bottom-Right to Top-Left (Check Down and Right)
        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                if (mat[r][c] != 0) {
                    int bottom = (r < m - 1) ? mat[r + 1][c] : INF;
                    int right = (c < n - 1) ? mat[r][c + 1] : INF;
                    
                    // Compare previous calculated value with (down/right neighbors + 1)
                    mat[r][c] = Math.min(mat[r][c], Math.min(bottom, right) + 1);
                }
            }
        }
        
        return mat;
    }
}

