class Solution {
    public int kadanemaxsum(int[] nums)
    {
        int maxsum=nums[0];
        int currsum=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            currsum=Math.max(currsum+nums[i],nums[i]);
            maxsum=Math.max(maxsum,currsum);
        }
        return maxsum;
    }
    public int maxSubarraySumCircular(int[] nums) {
        int noncircular_sum=kadanemaxsum(nums);
        int totalsum=0;
        for(int i=0;i<nums.length;i++)
        {
            totalsum+=nums[i];
            nums[i]=-nums[i];
        }
        int circularsum=totalsum+kadanemaxsum(nums);
        if(circularsum==0)
        return noncircular_sum;
        else
        return Math.max(circularsum,noncircular_sum);
        
    }
}
