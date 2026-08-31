class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> totalfreq=new HashMap<>();
        totalfreq.put(0,1);
        int total=0;
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            total+=nums[i];
            if(totalfreq.containsKey(total-k))
            {
                count+=totalfreq.get(total-k);
            }
            totalfreq.put(total,totalfreq.getOrDefault(total,0)+1);
        }
        return count;
    }
}
