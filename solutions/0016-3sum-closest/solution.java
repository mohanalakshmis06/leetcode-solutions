class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int res=0;
        int min=Integer.MAX_VALUE;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            int l=i+1;
            int r=nums.length-1;
            while(l<r)
            {
                int sum=nums[i]+nums[l]+nums[r];
                int diff=Math.abs(target-sum);
                if(min>diff)
                {
                    min=diff;
                    res=sum;
                }
                if(sum==target)
                {
                    return target;
                }
                if(sum<target)
                l++;
                else
                r--;
            }
        }
        return res;
    }
}
