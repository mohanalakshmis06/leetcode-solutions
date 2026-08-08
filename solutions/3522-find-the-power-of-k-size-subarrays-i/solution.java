class Solution {
    public int[] resultsArray(int[] nums, int k) {
        if (k==1)
        return nums;
        List<Integer> res=new ArrayList<>();
        int l=0;
        int r=1;
        while(r<nums.length)
        {
            boolean isnotConsecutive=nums[r]-nums[r-1]!=1;
            if(isnotConsecutive)
            {
                while(l<r&&l+k-1<nums.length)
                {
                    res.add(-1);
                    l++;
                }
                l=r;
            }
            else if(r-l==k-1)
            {
                res.add(nums[r]);
                l++;
            }
            r++;
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
