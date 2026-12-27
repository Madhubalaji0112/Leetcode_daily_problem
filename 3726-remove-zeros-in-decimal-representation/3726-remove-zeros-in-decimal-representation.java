class Solution {
    public long removeZeros(long n) {
        long revres=0;
        long res = 0;
        while(n>0){
            if(n%10 != 0) revres = revres*10+(n%10);
            n /= 10;
        }
        while(revres>0){
            res = res*10+(revres%10);
            revres /= 10;
        }
        return res;
    }
}