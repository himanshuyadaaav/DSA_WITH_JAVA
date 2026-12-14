class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return count(grid, false) + count(grid, true);
    }

    private int count(int[][] grid, boolean inverse) {
        int m = grid.length;
        int n = grid[0].length;

        int[] prev = new int[n];
        int[] curr = new int[n];

        int start = inverse ? 0 : m - 1;
        int end = inverse ? m : -1;
        int step = inverse ? 1 : -1;

        for (int j = 0; j < n; j++) {
            prev[j] = grid[start][j];
        }

        int total = 0;

        for (int i = start + step; i != end; i += step) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    curr[j] = 0;
                    continue;
                }

                int left = j > 0 ? prev[j - 1] : 0;
                int middle = prev[j];
                int right = j < n - 1 ? prev[j + 1] : 0;

                curr[j] = 1 + Math.min(left,
                                Math.min(middle, right));

                total += curr[j] - 1;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return total;
    }
}