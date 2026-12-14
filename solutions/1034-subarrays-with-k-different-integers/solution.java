class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atmost(nums,k)-atmost(nums,k-1);
    }
    public int atmost(int[] nums,int k)
    {
        int i=0;//shrink from i
        int res=0;
        Map<Integer,Integer> count=new HashMap<>();
        for(int j=0;j<nums.length;++j)//expand j
        {
            if(count.getOrDefault(nums[j],0)==0)
            {
                k--;//encountered a distinct element
            }
            count.put(nums[j],count.getOrDefault(nums[j],0)+1);
            while(k<0)
            {
                count.put(nums[i],count.getOrDefault(nums[i],0)-1);
                if(count.get(nums[i])==0)
                {
                    k++;
                }
                i++;
            }
            res+=j-i+1;
        }
        return res;
    }
}
