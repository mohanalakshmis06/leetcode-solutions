class Solution {
    public boolean isPossible(int[] nums) {
        Map<Integer,Integer> avail=new HashMap<>();
        Map<Integer,Integer> wanted=new HashMap<>();
        for(int num:nums)
        {
            avail.put(num,avail.getOrDefault(num,0)+1);
        }
        for(int num:nums)
        {
            if(avail.get(num)<=0)
            {
                continue;
            }
            else if(wanted.getOrDefault(num,0)>=1)
            {
                wanted.put(num,wanted.getOrDefault(num,0)-1);
                avail.put(num,avail.getOrDefault(num,0)-1);
                wanted.put(num+1,wanted.getOrDefault(num+1,0)+1);
            }
            else if(avail.getOrDefault(num,0)>0 && avail.getOrDefault(num+1,0)>0 && avail.getOrDefault(num+2,0)>0 )  
            {
                avail.put(num,avail.getOrDefault(num,0)-1);
                avail.put(num+1,avail.getOrDefault(num+1,0)-1);
                avail.put(num+2,avail.getOrDefault(num+2,0)-1);
                wanted.put(num+3,wanted.getOrDefault(num+3,0)+1);
            }
            else
            return false;
        }
        return true;
    }
}
