class Solution {
    public int gcd(int a,int b)
    {
        if(b==0)
        return a;
        else
        return gcd(b,a%b);
    }
    public int minOperations(int[] nums, int[] numsDivide) {
        int n=numsDivide.length;
        int deletions=0;
        if(n==0)
        return 0;
        int res=numsDivide[0];
        if(n>1)
        {
        for(int i=1;i<n;i++)
        {
            res=gcd(res,numsDivide[i]);
        }
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            if(res%nums[i]==0)
            return deletions;//found it all
            else
            deletions++;
        }
        return -1;
    }
}
