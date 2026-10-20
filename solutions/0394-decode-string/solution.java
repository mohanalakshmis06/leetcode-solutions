class Solution {
    int i=0;
    public String decodeString(String s) {
        StringBuilder res=new StringBuilder();
        while(i<s.length() && s.charAt(i)!=']')
        {
            if(!Character.isDigit(s.charAt(i)))
            {
                res.append(s.charAt(i++));
            }
            else
            {
                int n=0;
                while(Character.isDigit(s.charAt(i)) && i<s.length())
                {
                    n=n*10+(s.charAt(i++)-'0');
                }
                i++;
                String t=decodeString(s);
                i++;
                while(n-- >0)
                {
                    res.append(t);
                }
            }
        }
        return res.toString();
    }
}
