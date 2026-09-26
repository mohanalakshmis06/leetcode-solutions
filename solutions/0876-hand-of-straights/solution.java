class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer,Integer> avail=new HashMap<>();
        Map<Integer,Integer> want=new HashMap<>();
        for(int i=0;i<hand.length;i++)
        {
            avail.put(hand[i],avail.getOrDefault(hand[i],0)+1);
        }
        int count=0;
        Arrays.sort(hand);
        for(int i=0;i<hand.length;i++)
        {
            if(avail.getOrDefault(hand[i],0)<=0)
            {
                continue;
            }
            else if(want.getOrDefault(hand[i],0)>=1)
            {
                count++;
                want.put(hand[i],want.getOrDefault(hand[i],0)-1);
                avail.put(hand[i],avail.getOrDefault(hand[i],0)-1);
                if(count<groupSize)
                {
                    want.put(hand[i]+1,want.getOrDefault(hand[i],0)+1);
                }
                else
                {
                    count=0;
                    continue;
                }
            }
            else
            {
                int j=0;
                for(j=0;j<groupSize;j++)
                {
                    if(avail.getOrDefault(hand[i]+j,0)<=0)
                    {
                        break;
                    }
                }
                if(j==groupSize)
                {
                     for(int k=0;k<groupSize;k++)
                    {
                        avail.put(hand[i]+k,avail.getOrDefault(hand[i]+k,0)-1);
                    }
                }
                else
                return false;
            }

        }
        return true;
    }
}
