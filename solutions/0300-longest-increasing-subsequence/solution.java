class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[] length=new int[n];
        int maxlen=0;
        for(int i=0;i<n;i++)
        {
            length[i]=1;
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(nums[j]<nums[i])
                {
                if(length[j]+1>length[i])
                {
                    length[i]=length[j]+1;
                }
                }
            }
            maxlen=Math.max(maxlen,length[i]);
        }
        return maxlen;
    }
}
