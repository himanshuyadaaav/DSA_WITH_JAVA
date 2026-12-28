class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Calculate coverage of existing bulbs.
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int extraUntil = -1;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Already illuminated.
            if (active > 0 || i <= extraUntil) {
                continue;
            }

            // Install a new bulb at i + 1 (or at n - 1).
            answer++;

            extraUntil = Math.min(n - 1, i + 2);
        }

        return answer;
    }
}