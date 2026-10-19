class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==1)
                {
                    perimeter+=4;
                     if(i>0 && grid[i-1][j]==1)
                    {
                        perimeter-=2;
                    }
                    if(j>0 && grid[i][j-1]==1)
                    {
                        perimeter-=2;
                    }
                }  
            }
        }
        return perimeter;
    }
}
/*
Fix 2: The Optimal Iterative Approach (No DFS Needed)

Since the problem states there is exactly one island and no internal lakes, you don't actually need DFS or recursion at all! You can calculate the perimeter iteratively in a single pass:
1. Every single land cell starts with 4 sides.
2. If it has a neighbor to its top, they share an edge, so we subtract 2 sides (1 from each cell).
3. If it has a neighbor to its left, they share an edge, so we subtract 2 sides
*/
