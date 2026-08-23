class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        if(n==0||k==0)
        return new int[0];
        Deque<Integer> dq=new ArrayDeque<>();
        int[] res=new int[n-k+1];
        int residx=0;
        for(int i=0;i<n;i++)
        {
            while(!dq.isEmpty()&&dq.peekFirst()<=i-k)
            {
                dq.pollFirst();
            }
            while(!dq.isEmpty()&&nums[i]>=nums[dq.peekLast()])
            {
                dq.pollLast();
            }
            dq.addLast(i);
            if(i>=k-1)
            {
                res[residx++]=nums[dq.peekFirst()];
            }
        }
        return res;
    }
}
