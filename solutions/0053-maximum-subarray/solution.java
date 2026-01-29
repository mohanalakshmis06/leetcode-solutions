class Solution {
    public int maxSubArray(int[] nums) {
        int Max=nums[0];
        int sum=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            sum=Math.max(nums[i],sum+nums[i]);
            Max=Math.max(Max,sum);
        }
        return Max;
    }
}
