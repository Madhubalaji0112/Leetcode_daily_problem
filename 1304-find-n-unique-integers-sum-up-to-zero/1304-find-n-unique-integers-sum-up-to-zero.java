class Solution {
    public int[] sumZero(int n) {
        int[] res = new int[n];
        int x = 1;
        for(int i=0;i<n/2;i++){
             res[i] = x;
             res[i+(n/2)] = -x;
             x++;
        }
        return res;
    }
}