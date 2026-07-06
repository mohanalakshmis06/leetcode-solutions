class Reverse{
    public void reverse(int[] nums,int l,int r)
    {
        while (l<r)
        {
            int temp=nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
    }
}
class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        Reverse r=new Reverse();
        r.reverse(nums,0,n-1);
        r.reverse(nums,0,k%n-1);
        r.reverse(nums,k%n,n-1);
    }
}
