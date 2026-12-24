class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2 != 0 && i %2 ==0){
                for(int j=i+1;j<nums.length;j+= 2){
                    if(nums[j]%2 == 0 && j %2 != 0){
                        int temp = nums[i];
                        nums[i] = nums[j];
                        nums[j] = temp;
                    }
                }
            }else{
                for(int j=i+1;j<nums.length;j+= 2){
                    if(nums[j]%2 == 1 && j %2 ==0){
                        int temp = nums[i];
                        nums[i] = nums[j];
                        nums[j] = temp;
                    }
                }
            }
            
        }
        return nums;
    }
}