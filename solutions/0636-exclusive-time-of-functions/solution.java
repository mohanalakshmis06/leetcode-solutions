class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] res=new int[n];
        Stack<Integer> s=new Stack<>();
        int prevtime=0;
        for(String log:logs)
        {
            String[] parts=log.split(":");
            int id=Integer.parseInt(parts[0]);
            String type=parts[1];
            int timestamp=Integer.parseInt(parts[2]);
            if(type.equals("start"))
            {
                if(!s.isEmpty())
                {
                    res[s.peek()]+=timestamp-prevtime;
                }
                s.push(id);
                prevtime=timestamp;
            }
            else
            {
                res[s.peek()]+=timestamp-prevtime+1;
                s.pop();
                prevtime=timestamp+1;
            }
        }
        return res;
    }
}
