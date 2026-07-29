class Solution {
    public int maxArea(int[] height) {
        int max=0;
        int l=0;
        int r=height.length-1;
        while(l<r)
        {
            int x;
            if(height[l]>=height[r])
            {
                x=height[r]*(r-l);
                r--;
            }
            else
            {
                x=height[l]*(r-l);
                l++;
            }
            if(max<x)
            {
                max=x;
            }
        }
        return max;
    }
}
