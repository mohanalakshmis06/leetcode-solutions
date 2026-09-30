class Solution {
    public int longestWPI(int[] hours) {
        int longestinterval=0;
        int score=0;
        Map<Integer,Integer> map=new HashMap<>();//score, index
        map.put(0,-1);//start the score with 0 at index -1
        for(int i=0;i<hours.length;i++)
        {
            score+=(hours[i]>8)?1:-1;
            if(score>0)
            {
                longestinterval=i+1;
            }
            else if(map.containsKey(score-1))
            {
                longestinterval=Math.max(longestinterval,i-map.get(score-1));
            }
            //even though longest interval updated , the current new score should be moved to map
            if (!map.containsKey(score))
            {
                map.put(score,i);
            }
        }  
        return longestinterval;      
    }
}
