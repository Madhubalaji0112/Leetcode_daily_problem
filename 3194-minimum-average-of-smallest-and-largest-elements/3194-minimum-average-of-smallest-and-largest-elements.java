class Solution {
    public double minimumAverage(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int n:nums){
            list.add(n);
        }
        float avg = 0;
        float[] res = new float[nums.length/2];
        int i=0;
        while(i<(nums.length/2)){
            float max = Collections.max(list);
            float min = Collections.min(list);
            avg = (max+min)/2;
            res[i] = avg;
            list.remove(Collections.max(list));
            list.remove(Collections.min(list));
            i++;
        } float out =Float.MAX_VALUE;
        for(float r:res){
            out = Math.min(out,r);
        }
        return out;
    }
}