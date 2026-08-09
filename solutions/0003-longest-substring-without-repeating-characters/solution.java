class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlen=0;
        int l=0;
        Map<Character,Integer> freq=new HashMap<>();
        for(int r=0;r<s.length();r++)
        {
            char c=s.charAt(r);
            freq.put(c,freq.getOrDefault(c,0)+1);
            while(freq.get(c)>1)
            {
                char x=s.charAt(l);
                freq.put(x,freq.get(x)-1);
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
        }
        return maxlen;
    }
}
