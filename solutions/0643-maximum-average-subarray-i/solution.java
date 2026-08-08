class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        int i;
        for(i=0;i<k;i++)
        {
            sum+=nums[i];
        }
        double maxavg=Math.max(Integer.MIN_VALUE,sum/(double)k);
        for(i=1;i<=nums.length-k;i++)
        {
            sum-=nums[i-1];
            sum+=nums[i+k-1];
            maxavg=Math.max(maxavg,(double)sum/(double)k);
        }
        return maxavg;
    }
}
