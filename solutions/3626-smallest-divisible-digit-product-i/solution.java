class Solution {
    public int productofdigits(int n)
    {
        int prd=1;
        while(n>0)
        {
            prd*=(n%10);
            n/=10;
        }
        return prd;
    }
    public int smallestNumber(int n, int t) {
        while(productofdigits(n)%t!=0)
        {
            n++;
        }
        return n;
    }
}
