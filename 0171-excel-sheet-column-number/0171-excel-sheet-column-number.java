class Solution {
    public int titleToNumber(String columnTitle) {
        char[] arr = columnTitle.toCharArray();
        int n=arr.length;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += (arr[i]-'A'+1)*Math.pow(26,n-1-i);

        }
        return sum;
    }
}