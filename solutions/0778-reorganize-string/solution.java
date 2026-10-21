/*
No Sort O(N):

count letter appearance and store in hash[i]
find the letter with largest occurence.
put the letter into even index numbe (0, 2, 4 ...) char array
put the rest into the array
*/

class Solution {
    public String reorganizeString(String s) {
        int[] hash=new int[26];
        for(char c:s.toCharArray())
        {
            hash[c-'a']++;
        }
        int max=0;
        int letter=0;
        for(int i=0;i<hash.length;i++)
        {
            if(hash[i]>max)
            {
                max=hash[i];
                letter=i;
            }
        }
        if(max>(s.length()+1)/2)
            return "";

        char[] res=new char[s.length()];//result string
        int idx=0;
        while(hash[letter]>0)
        {
            res[idx]=(char) (letter+'a');
            idx+=2;
            hash[letter]--;
        }
        for(int i=0;i<hash.length;i++)
        {
            while(hash[i]>0)//This forces the code to completely exhaust all occurrences of the current letter across alternating indices before moving to the next character.
            {
                if(idx>=s.length())
                {
                    idx=1;
                }
                res[idx]=(char) (i+'a');
                idx+=2;
                hash[i]--;
            }
        }
        return String.valueOf(res);
    }
}
