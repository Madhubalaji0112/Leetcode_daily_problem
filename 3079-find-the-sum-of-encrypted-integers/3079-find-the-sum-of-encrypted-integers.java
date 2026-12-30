class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int res =0;
        
        for(int i=0;i<nums.length;i++){
            if(nums[i] < 10){
                res += nums[i];
                continue;
            }
            int max = Integer.MIN_VALUE;
            int len = 0;
            while(nums[i] > 0){
                max = Math.max(max,nums[i]%10);
                len++;
                nums[i] /= 10;
            }
            // int num = Integer.parseInt(String.valueOf(max).repeat(len));
            int num = 0;
            for(int j=0;j<len;j++){
                num = num*10+max;
            }
            res += num;
        }
        return res;
    }
}