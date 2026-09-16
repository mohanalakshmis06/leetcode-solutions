class Solution {
    public int firstMissingPositive(int[] nums) {
        int i=0;
        while(i<nums.length)
        {
            int curr=nums[i]-1;
            if(curr<0 || curr>=nums.length)
            { 
                i++;
            }
            else if(nums[i]!=nums[curr])
            {
                int temp=nums[i];
                nums[i]=nums[curr];
                nums[curr]=temp;
            }
            else
            i++;
        }
        for(int idx=0;idx<nums.length;idx++)
        {
            if(nums[idx]!=idx+1)
            return idx+1;
        }
        return nums.length+1;
    }
}
