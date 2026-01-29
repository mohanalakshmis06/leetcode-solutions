import java.util.HashMap;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> arr=new HashMap<>();
        int res[]=new int[2];
        for(int i=0;i<nums.length;i++)
        {
            int x=target-nums[i];
            if(arr.containsKey(x))
            {
                res[0]=i;
                res[1]=arr.get(x);
            }
            arr.put(nums[i],i);
        }
        return res;
    }
}
