// class Solution {
//     public int countDigitOccurrences(int[] nums, int digit) {
//         int res = 0;
//         for(int i=0;i<nums.length;i++){
//             while(nums[i] >0){
//                 if(digit == nums[i]%10) res++;
//                 nums[i] /= 10;
//             }
//         }
//         return res;
//     }
// }

class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int res = 0;
        for(int i=0;i<nums.length;i++){
            res += count(nums[i],digit);
        }
        return res;
    }
    int count(int n,int d){
        int c =0;
        while(n>0){
            if(n%10 == d) c++;
            n /= 10;
        }
        return c;
    }
}