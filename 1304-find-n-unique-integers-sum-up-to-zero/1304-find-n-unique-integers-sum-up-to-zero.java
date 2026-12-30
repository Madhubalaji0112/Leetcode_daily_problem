class Solution {
    public int[] sumZero(int n) {
        int[] res = new int[n];
        int skip = 0;
        int x = 1;
        if(n%2 == 1)skip=(n/2)+1;
        for(int i=0;i<n/2;i++){
             if(i == skip && skip!=0)continue;
             res[i] = x;
             res[i+(n/2)] = -x;
             x++;
        }
        return res;
    }
}