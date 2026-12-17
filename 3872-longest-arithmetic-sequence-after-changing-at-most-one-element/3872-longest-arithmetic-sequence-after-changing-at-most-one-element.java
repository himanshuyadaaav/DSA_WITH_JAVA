class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[][] pre = new int[n][2];
        int[][] suf = new int[n][2];

        // pre[i]: longest arithmetic subarray ending at i
        // pre[i][0] = length, pre[i][1] = common difference
        pre[0][0] = 1;
        pre[0][1] = 0;

        int ans = 1;

        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == d) {
                pre[i][0] = pre[i - 1][0] + 1;
            } else {
                pre[i][0] = 2;
            }

            pre[i][1] = d;
            ans = Math.max(ans, pre[i][0]);
        }

        if (ans == n) return n;

        ans++;

        // suf[i]: longest arithmetic subarray starting at i
        suf[n - 1][0] = 1;
        suf[n - 1][1] = 0;

        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == d) {
                suf[i][0] = suf[i + 1][0] + 1;
            } else {
                suf[i][0] = 2;
            }

            suf[i][1] = d;
        }

        // Try replacing each middle element
        for (int i = 1; i < n - 1; i++) {
            int d = nums[i + 1] - nums[i - 1];

            if (d % 2 != 0) continue;

            int diff = d / 2;

            if (pre[i - 1][1] == diff) {
                ans = Math.max(ans, pre[i - 1][0] + 2);
            }

            if (suf[i + 1][1] == diff) {
                ans = Math.max(ans, suf[i + 1][0] + 2);
            }

            if (pre[i - 1][1] == diff &&
                suf[i + 1][1] == diff) {

                ans = Math.max(ans,
                    pre[i - 1][0] + suf[i + 1][0] + 1);
            }
        }

        return ans;
    }
}