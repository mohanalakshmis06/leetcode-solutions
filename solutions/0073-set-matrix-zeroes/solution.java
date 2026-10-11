class Solution {
    public void setZeroes(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        boolean firstRowZero = false, firstColZero = false;

        // 1. Check whether the first row / first column originally have a zero
        for (int j = 0; j < n; j++) if (mat[0][j] == 0) firstRowZero = true;
        for (int i = 0; i < m; i++) if (mat[i][0] == 0) firstColZero = true;

        // 2. Use first row and column as markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][j] == 0) {
                    mat[i][0] = 0;
                    mat[0][j] = 0;
                }
            }
        }

        // 3. Zero out cells based on the markers (skip first row/column)
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][0] == 0 || mat[0][j] == 0) mat[i][j] = 0;
            }
        }

        // 4. Finally handle the first row and first column
        if (firstRowZero) for (int j = 0; j < n; j++) mat[0][j] = 0;
        if (firstColZero) for (int i = 0; i < m; i++) mat[i][0] = 0;
    }
}
