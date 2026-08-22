class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxqueue=new ArrayDeque<>();
        Deque<Integer> minqueue=new ArrayDeque<>();
        int maxlen=0;
        int start=0;
        for(int end=0;end<nums.length;end++)
        {
            int currnum=nums[end];
            while(!maxqueue.isEmpty()&&maxqueue.peekLast()<currnum)
            {
                maxqueue.pollLast();
            }
            maxqueue.addLast(currnum);
            while(!minqueue.isEmpty()&&minqueue.peekLast()>currnum)
            {
                minqueue.pollLast();
            }
            minqueue.addLast(currnum);
            while(maxqueue.peekFirst()-minqueue.peekFirst()>limit)
            {
                if(maxqueue.peekFirst()==nums[start])
                {
                    maxqueue.pollFirst();
                }
                if(minqueue.peekFirst()==nums[start])
                {
                    minqueue.pollFirst();
                }
                start++;
            }
            maxlen=Math.max(maxlen,end-start+1);
        }
        return maxlen;
    }
}
