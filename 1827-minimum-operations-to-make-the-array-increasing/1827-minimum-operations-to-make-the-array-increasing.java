class Solution {
    public int minOperations(int[] nums) {
        int res = 0;
        if(nums.length <= 1) return 0;
        for(int i=1;i<nums.length;i++){
            while(nums[i] <= nums[i-1]){
                res++;
                nums[i] += 1;
            }
        }
        return res;
    }
}