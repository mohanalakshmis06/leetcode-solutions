class Solution {
    private static final String[] keypad={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> result=new ArrayList<>();
        if(digits==null||digits.length()==0)
        return result;
        StringBuilder currentpath=new StringBuilder();
        backtrack(digits,0,currentpath,result);
        return result;
    }
    public void backtrack(String digits,int index,StringBuilder currentpath,List<String> result)
    {
        if(currentpath.length()==digits.length())
        {
            result.add(currentpath.toString());
            return;
        }
        char digit=digits.charAt(index);
        int keypadindex=digit-'0';
        String letters=keypad[keypadindex];
        for(int i=0;i<letters.length();i++)
        {
            char letter=letters.charAt(i);
            currentpath.append(letter);
            backtrack(digits,index+1,currentpath,result);
            currentpath.deleteCharAt(currentpath.length()-1);
        }
    }
}
