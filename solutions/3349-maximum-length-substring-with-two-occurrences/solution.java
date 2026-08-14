class Solution {
    public int maximumLengthSubstring(String s) {
        int start=0;
        int end=0;
        int maxlen=0;
        Map<Character,Integer> freq=new HashMap<>();
        for(end=0;end<s.length();end++)
        {
            freq.put(s.charAt(end),freq.getOrDefault(s.charAt(end),0)+1);
            while(freq.getOrDefault(s.charAt(end),0)>2)
            {
                freq.put(s.charAt(start),freq.get(s.charAt(start))-1);
                if(freq.getOrDefault(s.charAt(start),0)==0)
                    freq.remove(s.charAt(start));
                start++;
            }
            int currlen=end-start+1;
            maxlen=Math.max(currlen,maxlen);
        }
        return maxlen;
    }
}
