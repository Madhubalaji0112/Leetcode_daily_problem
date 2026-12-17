class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        // left[i]: length of longest arithmetic subarray ending at i
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]: length of longest arithmetic subarray starting at i
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 3;

        for (int i = 0; i < n; i++) {
            // Case 1: Extend left subarray by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Case 2: Extend right subarray by replacing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Case 3: Bridge left and right by replacing nums[i]
            if (i > 0 && i < n - 1) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long d = diff / 2;
                    int lLen = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                    int rLen = (i <= n - 3 && (long) nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    ans = Math.max(ans, lLen + 1 + rLen);
                }
            }
        }

        return ans;
    }
}