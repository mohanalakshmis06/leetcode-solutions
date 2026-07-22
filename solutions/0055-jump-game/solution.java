class Solution {
    // 1 = GOOD (can reach), -1 = BAD (cannot reach), 0 = UNKNOWN
    int[] memo; 

    public boolean canJump(int[] nums) {
        memo = new int[nums.length];
        memo[nums.length - 1] = 1; // Last index is always reachable from itself
        return dp(0, nums);
    }

    private boolean dp(int position, int[] nums) {
        if (memo[position] != 0) {
            return memo[position] == 1;
        }

        int maxJump = Math.min(position + nums[position], nums.length - 1);
        for (int nextPosition = position + 1; nextPosition <= maxJump; nextPosition++) {
            if (dp(nextPosition, nums)) {
                memo[position] = 1;
                return true;
            }
        }

        memo[position] = -1;
        return false;
    }
}

