class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long INF = Long.MAX_VALUE / 4;

        long[] sumNums = new long[n + 1];
        long[] sumCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            sumNums[i + 1] = sumNums[i] + nums[i];
            sumCost[i + 1] = sumCost[i] + cost[i];
        }

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int t = 1; t <= n; t++) {
            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            long[] slope = new long[n + 1];
            long[] intercept = new long[n + 1];

            int head = 0;
            int tail = 0;

            for (int j = t; j <= n; j++) {

                int i = j - 1;

                if (prev[i] != INF) {
                    long m = -sumCost[i];
                    long b = prev[i];

                    while (tail - head >= 2) {
                        long m1 = slope[tail - 2];
                        long b1 = intercept[tail - 2];

                        long m2 = slope[tail - 1];
                        long b2 = intercept[tail - 1];

                        if ((b2 - b1) * (m2 - m) >=
                            (b - b2) * (m1 - m2)) {
                            tail--;
                        } else {
                            break;
                        }
                    }

                    slope[tail] = m;
                    intercept[tail] = b;
                    tail++;
                }

                long x = sumNums[j] + (long) k * t;

                while (tail - head >= 2) {
                    long v1 = slope[head] * x + intercept[head];
                    long v2 = slope[head + 1] * x + intercept[head + 1];

                    if (v2 <= v1) {
                        head++;
                    } else {
                        break;
                    }
                }

                if (tail > head) {
                    curr[j] = x * sumCost[j]
                            + slope[head] * x
                            + intercept[head];
                }
            }

            answer = Math.min(answer, curr[n]);
            prev = curr;
        }

        return answer;
    }
}