class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> arr=new HashSet<>();//number and its longest sequence from it
        for(int i=0;i<nums.length;i++)
        {
            arr.add(nums[i]);
        }
        int max=0;
        for(int num : arr)
        {
            int length=0;
            if(!arr.contains(num-1))
            {
                length=1;
                 while(arr.contains(num+length))
                    length++;
            }
            max=Math.max(length,max);
        }
        return max;
    }
}
