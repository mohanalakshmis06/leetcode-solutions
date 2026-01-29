class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int pref[]=new int[n];
        int suff[]=new int[n];
        pref[0]=nums[0];
        suff[0]=nums[n-1];
        int psum=0;
        int ssum=0;
        for(int i=0;i<n;i++)
        {
            psum+=nums[i];
            pref[i]=psum;
        }
        for(int i=n-1;i>=0;i--)
        {
            ssum+=nums[i];
            suff[i]=ssum;
        }
        int i;
        for(i=0;i<n;i++)
        {
            if(pref[i]==suff[i])
            {
                return i;
            }
        }
        return -1;
    }
}
