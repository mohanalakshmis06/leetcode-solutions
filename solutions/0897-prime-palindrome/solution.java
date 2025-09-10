class Solution {
    boolean is_prime(int n)
    {
        if(n<2)
        {
            return false;
        }
        for(int i=2;i<(int)Math.sqrt(n)+1;i++)
        {
            if(n%i==0)
            {
                return false;
            }
        }
        return true;
    }
    boolean is_palindrome(int n)
    {
        int num=0;
        int x=n;
        while(x!=0)
        {
            num=(num*10)+(x%10);
            x=x/10;
        }
        return num==n;
    }
    public int primePalindrome(int n) {
        while(true)
        {
            if(n>10000000&&n<100000000)
            {
                n=100000000;
            }
            else if(n>100000&&n<1000000)
            {
                n=1000000;
            }
            else if(n>1000&&n<10000)
            {
                n=10000;
            }
            if(is_palindrome(n)&&is_prime(n))
            {
                return n;
            }
            n+=1;
        }
    }
}
