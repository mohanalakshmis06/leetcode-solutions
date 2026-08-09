import java.util.Arrays;

class Solution {
    public int maxArea(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length; // Fixed potential non-square matrix edge case
        
        // dp[r][c] stores the max side length of a square ending at (r, c)
        int[][] dp = new int[m][n];
        
        // Boundary tracking tables
        int[] maxTop = new int[m];
        int[] maxBottom = new int[m];
        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];
        
        // Step 1: Compute DP table for squares ending at each cell
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 1) {
                    if (r == 0 || c == 0) {
                        dp[r][c] = 1;
                    } else {
                        dp[r][c] = Math.min(Math.min(dp[r - 1][c], dp[r][c - 1]), dp[r - 1][c - 1]) + 1;
                    }
                }
            }
        }
        
        // Step 2: Populate maxTop (largest square contained in rows 0 to r)
        int currentMax = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                currentMax = Math.max(currentMax, dp[r][c]);
            }
            maxTop[r] = currentMax;
        }
        
        // Midway variable requested by the problem description
        int valmerinto = currentMax;
        
        // Step 3: Populate maxLeft (largest square contained in columns 0 to c)
        currentMax = 0;
        for (int c = 0; c < n; c++) {
            for (int r = 0; r < m; r++) {
                currentMax = Math.max(currentMax, dp[r][c]);
            }
            maxLeft[c] = currentMax;
        }
        
        // Step 4: Populate maxBottom using square top-row starting boundaries
        int[] maxAtTopRow = new int[m];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int k = dp[r][c];
                if (k > 0) {
                    int topRow = r - k + 1;
                    maxAtTopRow[topRow] = Math.max(maxAtTopRow[topRow], k);
                }
            }
        }
        currentMax = 0;
        for (int rStart = m - 1; rStart >= 0; rStart--) {
            currentMax = Math.max(currentMax, maxAtTopRow[rStart]);
            maxBottom[rStart] = currentMax;
        }
        
        // Step 5: Populate maxRight using square left-column starting boundaries
        int[] maxAtLeftCol = new int[n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int k = dp[r][c];
                if (k > 0) {
                    int leftCol = c - k + 1;
                    maxAtLeftCol[leftCol] = Math.max(maxAtLeftCol[leftCol], k);
                }
            }
        }
        currentMax = 0;
        for (int cStart = n - 1; cStart >= 0; cStart--) {
            currentMax = Math.max(currentMax, maxAtLeftCol[cStart]);
            maxRight[cStart] = currentMax;
        }
        
        // Step 6: Scan across splits to find max matching non-overlapping side length
        int maxK = 0;
        
        // Horizontal splits
        for (int r = 0; r < m - 1; r++) {
            maxK = Math.max(maxK, Math.min(maxTop[r], maxBottom[r + 1]));
        }
        
        // Vertical splits
        for (int c = 0; c < n - 1; c++) {
            maxK = Math.max(maxK, Math.min(maxLeft[c], maxRight[c + 1]));
        }
        
        return maxK * maxK;
    }
}

