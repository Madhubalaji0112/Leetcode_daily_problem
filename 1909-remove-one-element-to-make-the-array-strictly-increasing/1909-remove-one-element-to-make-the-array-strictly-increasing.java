class Solution {
    public boolean canBeIncreasing(int[] nums) {

        int p = 0, skip = -1;

        // Find the element to skip
        for (int i = 1; i < nums.length; i++) {

            if (nums[i - 1] >= nums[i]) {

                p++;

                if (p > 1) return false;

                if (i == 1 || nums[i - 2] < nums[i]) {
                    skip = i - 1;
                } else {
                    skip = i;
                }
            }
        }

        // Check whether the remaining array is increasing
        int prev = -1;

        for (int i = 0; i < nums.length; i++) {

            if (i == skip) continue;

            if (prev != -1 && nums[prev] >= nums[i]) {
                return false;
            }

            prev = i;
        }

        return true;
    }
}