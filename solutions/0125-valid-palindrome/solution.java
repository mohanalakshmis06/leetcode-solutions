class Solution {
    public boolean isPalindrome(String s) {
        String r=s.replaceAll("[^A-Za-z0-9]","");
        r=r.toLowerCase();
        int i=0;
        int j=r.length()-1;
        while(i<j)
        {
            if(r.charAt(i)==r.charAt(j))
            {
                i++;
                j--;
            }
            else
            return false;
        }
        return true;
    }
}
