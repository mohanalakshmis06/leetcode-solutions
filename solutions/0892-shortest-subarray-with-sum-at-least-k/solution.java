class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n=nums.length;
        if(n==0) 
        return -1;
        int minlen=Integer.MAX_VALUE;
        long[] prefixsum=new long[n+1];
        for(int i=0;i<n;i++)
        {
            prefixsum[i+1]=prefixsum[i]+nums[i];
        }
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<=n;i++)
        {
            while(!dq.isEmpty()&&prefixsum[i]-prefixsum[dq.peekFirst()]>=k)
            {
                minlen=Math.min(minlen,i-dq.pollFirst());
            }
            while(!dq.isEmpty()&&prefixsum[i]<=prefixsum[dq.peekLast()])
            {
                dq.pollLast();
            }
            dq.addLast(i);
        }
        return minlen==Integer.MAX_VALUE?-1:minlen;
    }
}
