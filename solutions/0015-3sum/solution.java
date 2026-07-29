class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1])//already I processed
            {
                continue; //avoid repetition like this [[-1,-1,2],[-1,0,1],[-1,0,1]]
            }
            int j=i+1;
            int k=nums.length-1;
            while(j<k)
            {
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0)
                {
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    res.add(temp);
                    j++;
                    while(nums[j]==nums[j-1] && j<k)
                    {
                    j++;
                    }
                }
                else if(sum>0)
                k--;
                else
                j++;
                
            }
        }
        return res;
    }
}
