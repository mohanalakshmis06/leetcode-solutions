class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result=new ArrayList<>();
        if(n==0||k==0||k>n)
        {
            return result;
        }
        List<Integer> currentlist=new ArrayList<>();
        backtrack(currentlist,result,k,1,n);
        return result;
    }
    public void backtrack(List<Integer> currentlist,List<List<Integer>> result,int k,int start,int n)
    {
        if(currentlist.size()==k)
        {
            result.add(new ArrayList<>(currentlist));
            return;
        }
        for(int i=start;i<=n;i++)
        {
            currentlist.add(i);
            backtrack(currentlist,result,k,i+1,n);
            currentlist.remove(currentlist.size()-1);
        }
    }

}
