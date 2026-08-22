class Solution {
    public int longestSubarray(int[] nums) {
        Map<Integer,Integer> freq=new HashMap<>();
        int maxlen=0;
        int start=0;
        for(int end=0;end<nums.length;end++)
        {
            freq.put(nums[end],freq.getOrDefault(nums[end],0)+1);
            while(freq.getOrDefault(0,0)>1)
            {
                freq.put(nums[start],freq.getOrDefault(nums[start],0)-1);
                if(freq.getOrDefault(nums[start],0)==0)
                {
                    freq.remove(nums[start]);
                }
                start++;
            }
            maxlen=Math.max(maxlen,end-start);//end-start becoz we are removing 1 element
        }
        return maxlen;
    }
}
