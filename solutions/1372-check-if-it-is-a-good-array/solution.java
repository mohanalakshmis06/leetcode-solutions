class Solution {
    public int gcd(int a,int b)
    {
        if (b==0)
        return a;
        else
        return gcd(b,a%b);
    }
    public boolean isGoodArray(int[] nums) {
        int x=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            x=gcd(x,nums[i]);
            if(x==1)
                return true;
        }
        if(nums.length==1)
        {
            if(nums[0]==1)
                return true;
        }
        return false;
    }
}
