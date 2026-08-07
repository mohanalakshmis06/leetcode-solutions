class Solution {
    public void reverse(char[] arr,int l,int r)
    {
        while(l<r&&l<arr.length&&r<arr.length)
        {
            char temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
    }
    public String reverseStr(String s, int k) {
        char[] arr=s.toCharArray();
        int l=0;
        int r=0;
        for(int i=0;i<arr.length;i+=2*k)
        {
            l=i;
            r=Math.min(i + k - 1, arr.length - 1);
            reverse(arr,l,r);
        }
        return new String(arr);
    }
}
