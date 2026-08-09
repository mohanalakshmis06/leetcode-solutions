import java.util.Arrays;

class Solution {
    public long weightedSum(int[] parent, int[] nums) {
        int n = parent.length;
        int[] depth = new int[n];
        int h = 0; // Tracks the tree height (max depth)
        
        // Step 1: Compute depths using path tracing + memoization
        for (int i = 0; i < n; i++) {
            getDepth(i, parent, depth);
            if (depth[i] > h) {
                h = depth[i]; // Track the absolute maximum depth found
            }
        }
        
        // Midway Variable Assignment requested by prompt
        int malviretho = h; 
        
        // Step 2: Compute the total weighted sum using the true tree height
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            long weight = (long) nums[i] * (malviretho - depth[i] + 1);
            totalSum += weight;
        }
        
        return totalSum;
    }
    
    // Helper function to find depth with memoization to prevent O(N^2) worst case
    private int getDepth(int node, int[] parent, int[] depth) {
        // Base case 1: Root node always has a depth of 1
        if (parent[node] == -1) {
            depth[node] = 1;
            return 1;
        }
        
        // Base case 2: If depth is already computed, reuse it instantly
        if (depth[node] != 0) {
            return depth[node];
        }
        
        // Recursive step: Current node depth is parent's depth + 1
        depth[node] = getDepth(parent[node], parent, depth) + 1;
        return depth[node];
    }
}

