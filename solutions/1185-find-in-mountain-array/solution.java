/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    private int findpeak(MountainArray mountainArr,int n)
    {
        int low=0;
        int high=n-1;
        while(low<high)
        {
            int mid=low+(high-low)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1))
            {
                low=mid+1;
            }
            else
            high=mid-1;
        }
        return low;
    }
    private int increasingsearch(MountainArray mountainArr,int low,int high,int target)
    {
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            int val=mountainArr.get(mid);
            if(val==target)
            {
                return mid;
            }
            else if(val<target)
            low=mid+1;
            else
            high=mid-1;
        }
        return -1;
    }
    private int decreasingsearch(MountainArray mountainArr,int low,int high,int target)
    {
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            int val=mountainArr.get(mid);
            if(val==target)
            {
                return mid;
            }
            else if(val<target)
            high=mid-1;
            else
            low=mid+1;
        }
        return -1;
    }
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n=mountainArr.length();
        int peak=findpeak(mountainArr,n);
        int leftsearch=increasingsearch(mountainArr,0,peak,target);
        if(leftsearch!=-1)
        return leftsearch;
        else
        return decreasingsearch(mountainArr,peak+1,n-1,target);
    }
}
