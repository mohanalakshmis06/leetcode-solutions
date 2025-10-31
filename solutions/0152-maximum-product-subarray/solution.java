class Solution {
    public int maxProduct(int[] a) {
        int currmax=a[0];
        int currmin=a[0];
        int finalmax=a[0];
        int n=a.length;
        for(int i=1;i<n;i++)
        {
            int x=Math.max(a[i],currmin*a[i]);
            int temp=Math.max(x,currmax*a[i]);
            int y=Math.min(a[i],currmin*a[i]);
            currmin=Math.min(y,currmax*a[i]);
            currmax=temp;
            if(currmax>finalmax)
            {
                finalmax=currmax;
            }
        }
        return finalmax;
    }
}
