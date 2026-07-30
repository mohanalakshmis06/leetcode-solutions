class Solution {
    public boolean isPalindrome(int x) {
         String text=Integer.toString(x);
        int l=0;
        int r=text.length()-1;
        while(l<r)
        {
            if(text.charAt(l)==text.charAt(r))
            {
                l++;
                r--;
            }
            else
            return false;
        }
        return true;
    }
}
