class Solution {
    public int longestOnes(int[] nums, int k) {
        int left =0,zc = 0;
        for(int right=0;right<nums.length;right++){
            if(nums[right] == 0){
                zc++;
            }
            if(zc >k){
                if(nums[left]==0){
                    zc--;
                }
                left++;
            }
        }
        return nums.length-left;
    }
}