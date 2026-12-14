class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int res=0;
        Map<Character,Integer> freq=new HashMap<>();
        for(int j=0;j<s.length();j++)
        {
            freq.put(s.charAt(j),freq.getOrDefault(s.charAt(j),0)+1);
            if(freq.get(s.charAt(j))>1)
            {
                while(true)
                {
                    freq.put(s.charAt(i),freq.get(s.charAt(i))-1);
                    i++;
                    if(freq.get(s.charAt(j))==1)
                    break;
                }
            }
            res=Math.max(res,j-i+1);
        }
        return res;
    }
}
