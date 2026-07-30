class Solution {
    public int[] plusOne(int[] digits) {
        for(int i=digits.length-1;i>=0;i--)
        {
            if(digits[i]==9)
            {
                digits[i]=0;
            }
            else
            {
                digits[i]++;
                return digits;
            }           
        }
        digits=new int[digits.length+1];//new array will be created with the length one more than it, with all zeros, the previous array values will never be copied & it is unnecessary here
        digits[0]=1;
        return digits;
    }
}
