class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;
        int maxcount=Integer.MIN_VALUE;
        Map<Character,Integer> freq=new HashMap<>();
        for(int right=0;right<s.length();right++)
        {
            char c=s.charAt(right);
            freq.put(c,freq.getOrDefault(c,0)+1);
            maxcount=Math.max(maxcount,freq.get(c));
            while(right-left+1-maxcount>k)
            {
                freq.put(s.charAt(left),freq.getOrDefault(s.charAt(left),0)-1);
                left++;
            }
        }
        return s.length()-left;
    }
}
