class Solution {
    public int maxResult(int[] nums, int k) {
       int n=nums.length;
       int[] dp=new int[n];
       dp[0]=0;//max possible score to reach the particular index
       Deque<Integer> dq=new ArrayDeque<>();
       dq.addLast(0);
       for(int i=0;i<n;i++)
       {
        while(!dq.isEmpty() && dq.peekFirst()<i-k)
        {
            dq.pollFirst();
        }
        dp[i]=dp[dq.peekFirst()]+nums[i];
        while(!dq.isEmpty() && dp[i]>=dp[dq.peekLast()])
        {
            dq.pollLast();
        }
        dq.addLast(i);
       }
        return dp[n-1];
    }
}
