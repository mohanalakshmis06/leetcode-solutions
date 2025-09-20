class Solution {
public:
    int minimumNumbers(int num, int k) {
        int i=1;
        if (num==0)
        return 0;
        for(int i=1;i<=10;i++)
        {
            if((num-(i*k))>=0&&(num-(i*k))%10==0)
            return i;
        }
        return -1;
    }
};
