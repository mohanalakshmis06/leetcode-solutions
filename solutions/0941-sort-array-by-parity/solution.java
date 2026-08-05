class Solution {
    public int[] sortArrayByParity(int[] nums) {
        if(nums.length==1)
        return nums;
        int l;
        //either move all even numbers front or move all odd numbers at the end 
        if(nums[0]%2==0)
        l=1;
        else
        l=0;
        int r=1;
        while(r<nums.length)
        {
            if(nums[r]%2==0)
            {
                int temp=nums[r];
                nums[r]=nums[l];
                nums[l]=temp;
                l++;
            }
            r++;
        }
        return nums;
    }
}
