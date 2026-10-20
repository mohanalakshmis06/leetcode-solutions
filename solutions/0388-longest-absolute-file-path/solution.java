class Solution {
    public int lengthLongestPath(String input) {
        String[] arr=input.split("\n");
        int[] stack=new int[arr.length +1];
        int maxlen=0;
        for(String s:arr)
        {
            int lev=s.lastIndexOf("\t")+1;
            int curlen=stack[lev+1]=stack[lev]+s.length()-lev+1;
            if(s.contains("."))
                maxlen=Math.max(maxlen,curlen-1);
        }
        return maxlen;
    }
}
