class Solution {
    public int winnerpos(int n,int k)
    {
        if (n==1)
        return 0;
        else 
        return (winnerpos(n-1,k)+k)%n;
    }
    public int findTheWinner(int n, int k) {
        return winnerpos(n,k)+1;
    }
}
