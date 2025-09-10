class Solution {
    public int reverse(int x) {
        long consmax=Integer.MAX_VALUE;
        long consmin=Integer.MIN_VALUE;
        int n;
        long r=0;
        int d;
        n=x;
        while(n!=0)
        {
         d=n%10;
         r=(r*10)+d;
        n=n/10;
        }
        if ((r<=consmax)&&(r>=consmin))
        {
            return (int)r ;
        }
        else
        return 0; 
    }
}
