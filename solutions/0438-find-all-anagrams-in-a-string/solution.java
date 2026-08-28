class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res=new ArrayList<>();
        int ns=s.length();
        int np=p.length();
        if(ns<np)
        {
            return res;
        }
        Map<Character,Integer> smap=new HashMap<>();
        Map<Character,Integer> pmap=new HashMap<>();
        for(int i=0;i<np;i++)
        {
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
            pmap.put(p.charAt(i),pmap.getOrDefault(p.charAt(i),0)+1);
        }
        if(smap.equals(pmap))
        {
            res.add(0);
        }
        for(int i=np;i<ns;i++)
        {
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
            char leftchar=s.charAt(i-np);
            if(smap.get(leftchar)==1)
            {
                smap.remove(leftchar);
            }
            else
            {
                smap.put(leftchar,smap.get(leftchar)-1);
            }
            if(smap.equals(pmap))
            res.add(i-np+1);
        }
        return res;
    }
}
