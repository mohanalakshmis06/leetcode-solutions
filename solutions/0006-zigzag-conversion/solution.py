class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if numRows==1 or numRows>=len(s):
            return s
        updown=False
        cr=0
        l=[[] for i in range(numRows)] #Empty string can be used insted of nested list, so one join can be avoided
        for i in range(len(s)):
            l[cr].append(str(s[i]))
            if (cr==0 or cr==numRows-1):
                updown=not(updown)
            if updown:
                cr+=1
            else:
                cr-=1
        for i in range(numRows):
            l[i]=''.join(l[i])
        res=''.join(l)
        return res
