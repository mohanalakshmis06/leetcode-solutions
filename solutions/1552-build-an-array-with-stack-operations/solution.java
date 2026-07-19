class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> res=new ArrayList<>();
        int t_len=target.length;
        int j=0;
        for(int i=1;i<=n;i++)
        {
            if(i==target[j])
            {
                res.add("Push");
                j++;
            }
            else
            {
                res.add("Push");
                res.add("Pop");
            }
            if(j==t_len)
            break;
        }
        return res;
    }
}
