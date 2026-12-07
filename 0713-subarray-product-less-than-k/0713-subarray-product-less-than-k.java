class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int res = 0,pro = 1,left=0;
        for(int right =0;right<nums.length;right++){
            pro *= nums[right];
            if(pro<k) res++;
            if(pro >= k){
                right = left;
                left++;
                pro =1;
            }
            if(right == nums.length-1){
                right=left;
                left++;
                pro=1;
            }
        }
        return res;
    }
}