class Solution {
    public int totalFruit(int[] fruits) {
        int start =0;
        int end=0;
        int maxlen=0;
        int n=fruits.length;
        Map<Integer,Integer> freq=new HashMap<>();
        while(end<n)
        {
            freq.put(fruits[end],freq.getOrDefault(fruits[end],0)+1);
            while(freq.size()>=3)
            {
                freq.put(fruits[start],freq.get(fruits[start])-1);
                if(freq.get(fruits[start])==0)
                {
                freq.remove(fruits[start]);
                }
                start++;
            }
            int currlen=end-start+1;
            maxlen=Math.max(maxlen,currlen);
            end++;
        }
        return maxlen;
    }
}
