class Solution {
    public boolean isvowel(char c)
    {
        if(c=='a'||c=='A'||c=='e'||c=='E'||c=='i'||c=='I'||c=='o'||c=='O'||c=='u'||c=='U')
        return true;
        else
        return false;
    }
    public String reverseVowels(String st) {
        char[] s=st.toCharArray();
        int l=0;
        int r=s.length-1;
        while(l<r)
        {
            char ch_l=s[l];
            char ch_r=s[r];
            if(isvowel(ch_l)&&isvowel(ch_r))
            {
                char temp=s[l];
                s[l]=s[r];
                s[r]=temp;
                l++;
                r--;
            }
            else if(!isvowel(ch_l))
            l++;
            else if(!isvowel(ch_r))
            r--;
        }
        return new String(s);
    }
}
