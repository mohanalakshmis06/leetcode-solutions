class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int left=0;
        int product=1; //cannot assign as 1, as sometimes k can be 0, and the array can also have zeros
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            product*=nums[i];
            while(product>=k&& left<nums.length)
            {
                product/=nums[left];
                left++;
            }
            count+=(i-left+1);//i is right
        }
        return count;
    }
}
