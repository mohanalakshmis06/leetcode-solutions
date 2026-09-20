class Solution {
    public int subarraySum(int[] nums, int k) {
       Map<Integer,Integer> freq=new HashMap<>();
       freq.put(0,1);//sum=0, once occur eppavum occur aagum
       int total=0;
       int count=0;
       for(int i=0;i<nums.length;i++)
       {
        total+=nums[i];
        if(freq.containsKey(total-k))
        {
            count+=freq.get(total-k);
        }
        freq.put(total,freq.getOrDefault(total,0)+1);
       }
       return count;
    }
}
