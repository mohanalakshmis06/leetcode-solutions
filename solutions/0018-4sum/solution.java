class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        if(nums.length<4)
        {
            return res;
        }
        if(nums.length==4)
        {
            long sum=(long)nums[0]+nums[1]+nums[2]+nums[3];
            if(sum==target)
            {
                 List<Integer> temp=new ArrayList<>();
                    temp.add(nums[0]);
                    temp.add(nums[1]);
                    temp.add(nums[2]);
                    temp.add(nums[3]);
                    res.add(temp);
                    return res;
            }
            else
            return res;
        }
        for(int i=0;i<nums.length-1;i++)
        {
            if(i>0&&nums[i]==nums[i-1])
            {
                continue;
            }
            
            for(int j=i+1;j<nums.length-1;j++)
            {
            if(j>i+1&&nums[j]==nums[j-1])
            {
                continue;
            }
            int l=j+1;
            int m=nums.length-1;
            while(l<m)
            {
                long sum=(long)nums[i]+nums[j]+nums[l]+nums[m];
                if(sum==target)
                {
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[l]);
                    temp.add(nums[m]);
                    res.add(temp);
                    l++;
                    m--;
                    while(l<m && nums[l]==nums[l-1])
                    {
                        l++;
                    }
                     while(l<m && nums[m]==nums[m+1])
                    {
                        m--;
                    }
                }
                else if(sum<target)
                {
                    l++;
                }
                else
                m--;
            }
            }
        }
        return res;
    }
}
