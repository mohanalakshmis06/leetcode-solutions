class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int count=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int k=0;k<nums3.length;k++)
        {
            for(int l=0;l<nums4.length;l++)
            {
                map.put(nums3[k]+nums4[l],map.getOrDefault(nums3[k]+nums4[l],0)+1);
            }
        }     
        for(int i=0;i<nums1.length;i++)
        {
            for(int j=0;j<nums2.length;j++)
            {
                count+=map.getOrDefault(-(nums1[i]+nums2[j]),0);
            }
        }
        return count;
    }
}
