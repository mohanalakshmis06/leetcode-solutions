class Solution {
    public int sum(int n)
    {
        int sum=0,d;
        while(n>0)
        {
            d=n%10;
            sum+=d;
            n=n/10;
        }
        return sum;
    }
    public int multiply(int n)
    {
        int prd=1;
        int d;
        while(n>0)
        {
            d=n%10;
            prd*=d;
            n=n/10;
        }
        return prd;
    }
    public boolean checkDivisibility(int n) {
        int x=sum(n);
        int y=multiply(n);
        if(n%(x+y)==0)
        return true;
        else
        return false;
    }
}
