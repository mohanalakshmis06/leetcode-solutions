class Solution {
    public int evalRPN(String[] tokens) {
        int len=tokens.length;
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<len;i++)
        {
            if(tokens[i].equals("+")||tokens[i].equals("-")||tokens[i].equals("*")||tokens[i].equals("/"))
            {
                int b=stack.pop();
                int a=stack.pop();
                if(tokens[i].equals("+"))
                {
                    int c=a+b;
                    stack.push(c);
                }
                else if(tokens[i].equals("*"))
                {
                    int c=a*b;
                    stack.push(c);
                }
                else if(tokens[i].equals("-"))
                {
                    int c=a-b;
                    stack.push(c);
                }
                else if(tokens[i].equals("/"))
                {
                    int c=a/b;
                    stack.push(c);
                }
            }
            else
            {
            stack.push(Integer.parseInt(tokens[i]));
            }
        }
        return stack.pop();
    }
}
