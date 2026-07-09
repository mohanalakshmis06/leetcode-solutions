class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result=new ArrayList<>();
        if(n==0)
        return result;
        StringBuilder currentpath=new StringBuilder();
        backtrack(0,0,n,currentpath,result);
        return result;
    }
    public void backtrack(int open,int close,int n,StringBuilder currentpath,List<String> result)
    {
        if(currentpath.length()==n*2)
        {
            result.add(currentpath.toString());
            return;
        }
        if(open<n)
        {
            currentpath.append('(');
            backtrack(open+1,close,n,currentpath,result);
            currentpath.deleteCharAt(currentpath.length()-1);
        }
        if(close<open)
        {
            currentpath.append(')');
            backtrack(open,close+1,n,currentpath,result);
            currentpath.deleteCharAt(currentpath.length()-1);
        }
    }
}
