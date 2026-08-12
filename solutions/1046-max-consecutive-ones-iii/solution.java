class Solution {
    public int longestOnes(int[] nums, int k) {
        int start=0;
        int end=0;
        int maxlen=0;
        int n=nums.length;
        Map<Integer,Integer> freq=new HashMap<>();
        while(end<n)
        {
            freq.put(nums[end],freq.getOrDefault(nums[end],0)+1);
            while(freq.getOrDefault(0,0)>k)
            {
                freq.put(nums[start],freq.get(nums[start])-1);
                if(freq.get(nums[start])==0)
                {freq.remove(nums[start]);}
                start++;
            }
            int currlen=end-start+1;
            maxlen=Math.max(currlen,maxlen);
            end++;
        }
        return maxlen;
    }
}
