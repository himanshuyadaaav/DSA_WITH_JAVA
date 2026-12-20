class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        long minSum = 0;
        long maxSum = 0;

        int top = -1;

        // Calculate contribution as minimum
        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] >= nums[i])) {
                int j = stack[top--];

                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                minSum += (long) nums[j] * (j - left) * (right - j);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        top = -1;

        // Calculate contribution as maximum
        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] <= nums[i])) {
                int j = stack[top--];

                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                maxSum += (long) nums[j] * (j - left) * (right - j);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return maxSum - minSum;
    }
}