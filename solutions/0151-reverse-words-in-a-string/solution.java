class Solution {
    public void reverse(String[] arr,int l,int r)
    {
        while(l<r)
        {
            String temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
    }
    public String reverseWords(String s) {
        String[] arr=s.strip().split("\\s+");
        int n=arr.length;
        reverse(arr,0,n-1);
        String res=String.join(" ",arr);
        return res;
    }
}
