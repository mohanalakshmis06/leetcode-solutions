class Solution {
    public void sortColors(int[] nums) {
        int r=0;
        int b=nums.length-1;
        int w=0;
        while(w<=b && w<nums.length)
        {
            if(nums[w]==2)
            {
                int temp=nums[b];
                nums[b]=nums[w];
                nums[w]=temp;
                b--;
            }
            else if(nums[w]==0)
            {
                int temp=nums[r];
                nums[r]=nums[w];
                nums[w]=temp;
                r++;
                w++;
            }
            else
            w++;
        }
    }
}
