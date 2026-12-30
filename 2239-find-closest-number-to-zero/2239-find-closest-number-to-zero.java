class Solution {
    public int findClosestNumber(int[] nums) {
        int mindist = Integer.MAX_VALUE;
        int dist = 0;
        int res=0;
        for(int i=0;i<nums.length;i++){
            dist = Math.abs(nums[i]);
            if(dist<mindist){
                mindist = dist;
                res=nums[i];
            }
            if(dist == mindist){
                res = Math.max(res,nums[i]);
            }
        }
        return res;
    }
}