class Solution {
    public int[] findXSum(int[] nums, int k, int x) {
        int n=nums.length;
        int[] res=new int[n-k+1];
        for(int i=0;i<=n-k;i++)
        {
            Map<Integer,Integer> freq=new HashMap<>();
            for(int j=i;j<i+k;j++)
            {
                freq.put(nums[j],freq.getOrDefault(nums[j],0)+1);
            }
            List<Integer> elements=new ArrayList<>(freq.keySet());
            Collections.sort(elements,(a,b)->{
                int freqA=freq.get(a);
                int freqB=freq.get(b);
                if(freqA!=freqB)
                {
                    return Integer.compare(freqB,freqA);
                }
                return Integer.compare(b,a);
            });
            int count=0;
            int currentsum=0;
            for(int num:elements)
            {
                if(count==x)
                {
                    break;
                }
                int frequency=freq.get(num);
                currentsum+=(num*frequency);
                count++;
            }
            res[i]=currentsum;
        }
    return res;   
    }
}
