class Solution {
    public int evenlen(String s,int l,int r)
    {
        int count=0;
        while(l>=0 && l<s.length() && r>=0 && r<s.length())
        {
            if(s.charAt(l)==s.charAt(r))
            {
                count++;
                l--;
                r++;
            }
            else
            break;
        }
        return count;
    }
    public int countSubstrings(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            int x=evenlen(s,i,i);
            int y=evenlen(s,i,i+1);
            sum+=(x+y);
        }
        return sum;
    }
}
