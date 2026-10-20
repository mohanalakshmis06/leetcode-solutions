class Solution {
    public char findTheDifference(String s, String t) {
        Map<Character,Integer> freq=new HashMap<>();//whose frequency is odd is the character added extra
        for(char c:s.toCharArray())
        {
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        for(char c:t.toCharArray())
        {
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        for(char c:t.toCharArray())
        {
            if(freq.get(c)%2!=0)
            return c;
        }
        return '\0';
    }
}
