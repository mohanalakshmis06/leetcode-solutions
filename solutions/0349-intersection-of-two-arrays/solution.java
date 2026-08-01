class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer> res=new ArrayList<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i=0;
        int j=0;
        int idx=0;
        while(i<nums1.length&&j<nums2.length)
        {
            if(nums1[i]==nums2[j] && (res.isEmpty()||res.get(idx-1)!=nums1[i]))
            {
                res.add(nums1[i]);
                i++;
                j++;
                idx++;
            }
            else if(nums1[i]>nums2[j])
            {
                j++;
            }
            else
            i++;   
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
