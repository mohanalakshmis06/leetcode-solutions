class Solution {
    public int longestValidParentheses(String s) {
        int n=s.length();
        int max=0;
        int res=0;
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='(')
            {
                stack.push(i);
            }
            else
            {
                if(!(stack.empty()))
                {
                    if(s.charAt(stack.peek())=='(')
                    {
                        stack.pop();
                        if(!(stack.empty()))
                        res=i-stack.peek();
                        else
                        res=i+1;
                        if(res>max)
                        max=res;
                    }
                    else
                    stack.push(i);
                }
                else
                stack.push(i);
            }
        }
        return max;
    }
}
