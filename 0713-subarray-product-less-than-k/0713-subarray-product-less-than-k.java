
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int res = 0,l=0,pro=1;
        if(k<=1) return 0;
        for(int r =0;r<nums.length;r++){
            pro *= nums[r];
            while(pro>= k){
                pro /= nums[l];
                l++;
            }
            res += r-l+1;
        }
        return res;
    }
}
// class Solution {
//     public int numSubarrayProductLessThanK(int[] nums, int k) {
//         int res = 0;
//         if(k<=1) return 0;
//         for(int i=0;i<nums.length;i++){
//             int pro = 1;
//             for(int j=i;j<nums.length;j++){
//                 pro *= nums[j];
//                 if(pro<k){
//                     res++;
//                 }else{
//                     break;
//                 }
//             }
//         }
//         return res;
//     }
// }
// class Solution {
//     public int numSubarrayProductLessThanK(int[] nums, int k) {
//         int res = 0,pro = 1,left=0;
//         for(int right =0;right<nums.length;right++){
//             pro *= nums[right];
//             if(pro<k) res++;
//             if(pro >= k){
//                 right = left;
//                 left++;
//                 pro =1;
//             }
//             if(right == nums.length-1){
//                 right=left;
//                 left++;
//                 pro=1;
//             }
//         }
//         return res;
//     }
// }