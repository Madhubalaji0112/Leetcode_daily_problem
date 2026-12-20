import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Add contributions where nums[mid] is the MAXIMUM
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] <= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total += (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(right);
        }

        stack.clear();

        // 2. Subtract contributions where nums[mid] is the MINIMUM
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] >= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total -= (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(right);
        }

        return total;
    }
}