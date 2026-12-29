class Solution {
    public int totalMoney(int n) {
        int total = 0;
        int j=1,i=1,money=1;
        while(i<=n){
            if(i>7*j){
                j++;
                money = j;
            }
            total += money;
            money++;
            i++;
        }
        return total;
    }
}