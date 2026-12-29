class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;
        int full = size - 1;

        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int[] dp = new int[size];
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;
            int available = full ^ mask;

            while (available != 0) {
                int bit = available & -available;
                available -= bit;

                int v = Integer.numberOfTrailingZeros(bit);

                // All prerequisites must already be processed.
                if ((prerequisites[v] & mask) == prerequisites[v]) {
                    int nextMask = mask | bit;

                    int profit = dp[mask] + score[v] * position;

                    dp[nextMask] = Math.max(dp[nextMask], profit);
                }
            }
        }

        return dp[full];
    }
}