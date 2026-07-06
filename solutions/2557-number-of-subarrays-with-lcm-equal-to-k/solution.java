class LCM_compute{
    public int gcd(int a,int b)
    { 
        if(b==0)
        return a;
        else
        return gcd(b,a%b);
    }
    public int lcm(int a,int b)
    {
        return (a/gcd(a,b))*b;
    }
}
class Solution {
    public int subarrayLCM(int[] nums, int k) {
        LCM_compute x=new LCM_compute();
        int n=nums.length;
        int l=0;
        int count=0;
        for(int i=0;i<n;i++)
        {
            l=nums[i];
            if (l==k)
            count++;
            for(int j=i+1;j<n;j++)
            {
                l=x.lcm(l,nums[j]);
                if(l==k)
                count++;
                else if(l>k)
                break;
            }
        }
        return count;
    }
}
