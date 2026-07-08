class Solution {
    public int bin(int[] nums,int target,int low,int high)
    {
        while(low<=high)
        {
        int mid=low+(high-low)/2;
        if(nums[mid]==target)
        return mid;
        else if(nums[low]<=nums[mid])
        {
            if(nums[low]<=target&&nums[mid]>=target)
            {
                high=mid-1;
            }
            else
            low=mid+1;
        }
        else
        {
            if(nums[mid]<=target&&nums[high]>=target)
            {
                low=mid+1;
            }
            else
            high=mid-1;
        }
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        return bin(nums,target,0,nums.length-1);
    }
}
