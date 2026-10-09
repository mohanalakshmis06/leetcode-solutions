class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        List<List<Integer>> lists=new ArrayList<>();
        int count=0;
        for(int i=0;i<nums.size();i++)
        {
            List<Integer> row=nums.get(i);
            for(int j=0;j<row.size();j++)
            {
                int idx=i+j;// FIX: Check against idx + 1 to prevent IndexOutOfBoundsException
                if(lists.size()<idx+1)
                {
                    lists.add(new ArrayList<>());
                }
                lists.get(idx).add(row.get(j));
                count++;
            }
        }
        int[] res=new int[count];
        int index=0;
        for(List<Integer> list:lists)
        {
            for(int i=list.size()-1;i>=0;i--)
            {
                res[index++]=list.get(i);
            }
        }
    return res;
    }
}
