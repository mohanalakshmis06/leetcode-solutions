class Solution {
    public int missingNumber(int[] nums) {
        int i=0;
        while(i<nums.length)
        {
            int curr=nums[i];//starting from 0-n hence nums[i]-1 is not used
            if(nums[i]>=nums.length || nums[i]==nums[curr])
            i++;
            else
            {
                int temp=nums[i];
                nums[i]=nums[curr];
                nums[curr]=temp;
            }
        }
        for(int idx=0;idx<nums.length;idx++)
        {
            if(idx!=nums[idx])
            return idx;
        }
        return nums.length;//[0,n], the array manadatarily contain a missing number 
    }
}
