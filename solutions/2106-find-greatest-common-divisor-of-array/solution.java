class Solution {
    public int gcd(int x,int y)
    {
        if(y==0)
        return x;
        else
        return gcd(y,x%y);
    }
    public int findGCD(int[] nums) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int val: nums)
        {
            if(val>max)
            max=val;
            if(val<min)
            min=val;
        }
        return gcd(max,min);
    }
}
