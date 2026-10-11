class Solution {
    public int sumOfSquares(int[] nums) {
        int sum=0;
        for(int i=1;i<nums.length+1;i++)//cannot divide by 0, hence start the loop from 1
        {
            if(nums.length%i==0)
            {
                sum+=(nums[i-1]*nums[i-1]);
            }
        }
        return sum;
    }
}
