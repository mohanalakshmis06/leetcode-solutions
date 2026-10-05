class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] res = new int[m][n];
        
        // Step 1: Pre-fill the grid with -1
        for (int[] row : res) {
            Arrays.fill(row, -1);
        }

        // Step 2: Initialize our 4 boundaries
        int top = 0, bottom = m - 1;
        int left = 0, right = n - 1;

        ListNode curr = head;

        // Loop runs while we have space left and our list has nodes
        while (top <= bottom && left <= right && curr != null) {
            
            // 1. Traverse Right (along the top boundary)
            for (int j = left; j <= right && curr != null; j++) {
                res[top][j] = curr.val;
                curr = curr.next;
            }
            top++; // Squeeze top boundary down

            // 2. Traverse Down (along the right boundary)
            for (int i = top; i <= bottom && curr != null; i++) {
                res[i][right] = curr.val;
                curr = curr.next;
            }
            right--; // Squeeze right boundary left

            // 3. Traverse Left (along the bottom boundary)
            for (int j = right; j >= left && curr != null; j--) {
                res[bottom][j] = curr.val;
                curr = curr.next;
            }
            bottom--; // Squeeze bottom boundary up

            // 4. Traverse Up (along the left boundary)
            for (int i = bottom; i >= top && curr != null; i--) {
                res[i][left] = curr.val;
                curr = curr.next;
            }
            left++; // Squeeze left boundary right
        }

        return res;
    }
}

