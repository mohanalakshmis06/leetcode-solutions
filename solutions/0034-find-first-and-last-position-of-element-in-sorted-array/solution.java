class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr=new int[2];
        int n=nums.length;
        arr[0]=-1;
        arr[1]=-1;
        if (n==0)
        return arr;
        for(int i=0;i<n;i++)
        {
            if (nums[i]==target)
            {
                arr[0]=i;
                break;
            }
        }
        for(int i=n-1;i>=0;i--)
        {
            if (nums[i]==target)
            {
                arr[1]=i;
                break;
            }
        }
        return arr;
    }
}
