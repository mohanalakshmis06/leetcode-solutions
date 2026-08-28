class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int ns1=s1.length();
        int ns2=s2.length();
        if(ns2<ns1)
        return false;
        Map<Character,Integer> s1map=new HashMap<>();
        Map<Character,Integer> s2map=new HashMap<>();
        for(int i=0;i<ns1;i++)
        {
            s1map.put(s1.charAt(i),s1map.getOrDefault(s1.charAt(i),0)+1);
            s2map.put(s2.charAt(i),s2map.getOrDefault(s2.charAt(i),0)+1);
        }
        if(s1map.equals(s2map))
        return true;
        for(int i=ns1;i<ns2;i++)
        {
            char left=s2.charAt(i-ns1);
            if(s2map.get(left)==1)
            {
                s2map.remove(left);
            }
            else
            {
                s2map.put(left,s2map.get(left)-1);
            }
            s2map.put(s2.charAt(i),s2map.getOrDefault(s2.charAt(i),0)+1);
            if(s1map.equals(s2map))
            return true;
        }
        return false;
    }
}
