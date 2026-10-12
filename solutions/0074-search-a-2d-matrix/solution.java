class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        int left=0;
        int right=m*n-1;
        /*
        • row = mid / cols: Integer division tells us how many full rows we have completely skipped past to reach mid.
    • col = mid % cols: The remainder tells us our exact column offset within that current row.
Example: If cols = 4 and our virtual mid = 6:
• row = 6 / 4 = 1
• col = 6 % 4 = 2
• matrix[1][2] is the exact element!

        */
        while(left<=right)
        {
            int mid=(left+right)/2;
            int row=mid/n;//n-->cols
            int col=mid%n;
            if(matrix[row][col]==target)
            return true;
            else if(matrix[row][col]<target)
            left=mid+1;
            else
            right=mid-1;
        }
        return false;
    }
}
