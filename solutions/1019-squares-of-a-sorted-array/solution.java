class Solution {
    public int[] sortedSquares(int[] nums) {
        int l=0;
        int r=nums.length-1;
        int res[]=new int[nums.length];
        int n=nums.length;
        for(int p=n-1;p>=0;p--)
        {
            if(Math.abs(nums[l])>Math.abs(nums[r]))
            {
                res[p]=nums[l]*nums[l];
                l++;
            }
            else
            {
                res[p]=nums[r]*nums[r];
                r--;
            }
        }
        return res;
    }
}
