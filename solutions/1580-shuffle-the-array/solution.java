class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] newnums=new int[2*n];
        int index=0;
        for(int i=0;i<n;i++)
        {
            newnums[index++]=nums[i];
            newnums[index++]=nums[i+n];
        }
        return newnums;
    }
}
