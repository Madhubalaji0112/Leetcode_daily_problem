// class Solution {
//     public int longestOnes(int[] nums, int k) {
//         int left =0,zc = 0;
//         for(int right=0;right<nums.length;right++){
//             if(nums[right] == 0){
//                 zc++;
//             }
//             if(zc >k){
//                 if(nums[left]==0){
//                     zc--;
//                 }
//                 left++;
//             }
//         }
//         return nums.length-left;
//     }
// }

class Solution {
    public int longestOnes(int[] nums, int k) {
        int left =0,maxlen=0,zc = 0,right=0;
        while(right<nums.length){
            if(nums[right] == 0){
                zc++;
            }
            while(zc>k){
                if(nums[left] == 0) zc--;
                left++;
            }
            if(zc<=k){
                int len = right-left+1;
                maxlen = Math.max(len,maxlen);
            }
            right++;
        }
        return maxlen;
    }
}