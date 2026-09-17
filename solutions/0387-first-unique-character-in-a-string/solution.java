class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Integer> freq=new HashMap<>();
        char[] str=s.toCharArray();
        for(char c:str)
        {
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        for(int i=0;i<str.length;i++)
        {
            if(freq.get(str[i])==1)
            return i;
        }
        return -1;
    }
}
