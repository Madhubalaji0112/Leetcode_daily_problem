class Solution {
    public double minimumAverage(int[] nums) {
        double res = Double.MAX_VALUE;
        Arrays.sort(nums);
        int left =0;
        int right=nums.length-1;
        while(left<right){
            res = Math.min((nums[left]+nums[right])/2.0,res);
            left++;
            right--;
        }
        return res;

    }
}

// class Solution {
//     public double minimumAverage(int[] nums) {
//         double res = Double.MAX_VALUE;
//         ArrayList<Integer> list = new ArrayList<>();
//         for (int num : nums) {
//             list.add(num);
//         }
//         for(int i=0;i<nums.length/2;i++){
//             float min = Collections.min(list);
//             float max = Collections.max(list);
//             res = Math.min((max+min)/2.0,res);
//             list.remove(Collections.min(list));
//             list.remove(Collections.max(list));
//         }
//         return res;

//     }
// }



// class Solution {
//     public double minimumAverage(int[] nums) {
//         ArrayList<Integer> list = new ArrayList<>();
//         for(int n:nums){
//             list.add(n);
//         }
//         float avg = 0;
//         float[] res = new float[nums.length/2];
//         int i=0;
//         while(i<(nums.length/2)){
//             float max = Collections.max(list);     //  The very First Approach
//             float min = Collections.min(list);
//             avg = (max+min)/2;
//             res[i] = avg;
//             list.remove(Collections.max(list));
//             list.remove(Collections.min(list));
//             i++;
//         } float out =Float.MAX_VALUE;
//         for(float r:res){
//             out = Math.min(out,r);
//         }
//         return out;
//     }
// }