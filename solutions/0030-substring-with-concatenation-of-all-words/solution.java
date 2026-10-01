class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans=new ArrayList<>();
        int n=s.length();
        int wordsize=words[0].length();
        int wordcnt=words.length;
        Map<String,Integer> originalcount=new HashMap<>();
        for(int i=0;i<wordcnt;i++)
        {
            originalcount.put(words[i],originalcount.getOrDefault(words[i],0)+1);
        }
        for(int offset=0;offset<wordsize;offset++)
        {
            Map<String,Integer> currentcount=new HashMap<>();
            int start=offset;
            int count=0;
            for(int end=offset;end+wordsize<=n;end+=wordsize)
            {
                String currword=s.substring(end,end+wordsize);
                if(originalcount.containsKey(currword))
                {
                    currentcount.put(currword,currentcount.getOrDefault(currword,0)+1);
                    count++;
                    while(currentcount.get(currword)>originalcount.get(currword))
                    {
                        String startword=s.substring(start,start+wordsize);
                        currentcount.put(startword,currentcount.getOrDefault(startword,0)-1);
                        count--;
                        start+=wordsize;
                    }
                    if(count==wordcnt)
                    {
                        ans.add(start);
                    }
                }
                else
                {
                    currentcount.clear();
                    start=end+wordsize;//until the current window is invalid, hence starting from the invalid wrong word is skipped
                    count=0;
                }
            }
        }
        return ans;
    }
}
