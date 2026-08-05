class Solution {
    public int compress(char[] chars) {
       int i=0;
       int idx=0;
       int n=chars.length;
       while(i<n)
       {
        char curr=chars[i];
        int count=0;
        while(i<n&&chars[i]==curr)
        {
            count++;
            i++;
        }
        chars[idx]=curr;
        idx++;
        if(count>1)
        {
            String cnt=new String();
            cnt=Integer.toString(count);
            for(char c:cnt.toCharArray())
            {
                chars[idx]=c;
                idx++;
            }
        }
       }
       return idx;
    }
}
