class Solution {
    public static int evenlen(String s,int l,int r)
    {
        while(l>=0 && l<s.length() && r>=0 && r<s.length())
        {
            if(s.charAt(l)==s.charAt(r))
            {
                l--;
                r++;
            }
            else
            break;
        }
        return r-l-1;
    }
    public static int oddlen(String s,int i)
    {
        int l=i-1;
        int r=i+1;
        while(l>=0 && l<s.length() && r>=0 && r<s.length())
        {
            if(s.charAt(l)==s.charAt(r))
            {
                l--;
                r++;
            }
            else
            break;
        }
        return r-l-1;
    }
    public String longestPalindrome(String s) {
        int max=0;
        int idx=0;
        for(int i=0;i<s.length();i++)
        {
            int x=oddlen(s,i);
            int y=evenlen(s,i,i+1);
            if(y>x)
            {
                x=y;
            }
            if(max<x)
            {
                max=x;
                idx=i;
            }
        }
        int sr=idx-(max-1)/2;
        int e=idx+(max/2);
        return s.substring(sr,e+1);
    }
}
