class Solution {
    public int[] findErrorNums(int[] nums) {
        int duplicate=0;
        int missing=0;
        for(int num:nums)
        {
            int idx=Math.abs(num)-1;
            if(nums[idx]<1)
            {
                duplicate=idx+1;
            }
            else
            nums[idx]=-(nums[idx]);
        }
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>0)
            missing=i+1;
        }
        return new int[]{duplicate,missing}; 
    }
}
