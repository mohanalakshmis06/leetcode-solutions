class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> res=new ArrayList<>();
        int i=0;
        while(i<nums.length)
        {
            int curr=nums[i]-1;
            if(nums[i]!=nums[curr])
            {
                int temp=nums[i];
                nums[i]=nums[curr];
                nums[curr]=temp;
            }
            else
            {
                i++;
            }
        }
        for(int idx=0;idx<nums.length;idx++)
        {
            if(nums[idx]!=idx+1)
            res.add(nums[idx]);
        }
        return res;
    }
}
