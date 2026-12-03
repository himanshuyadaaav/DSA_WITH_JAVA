class Solution {
    int[] parent;
    int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        int[][] freq = new int[n][26];

        for (int i = 0; i < n; i++) {
            int root = find(i);
            freq[root][s.charAt(i) - 'a']++;
        }

        int[] next = new int[n];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            while (freq[root][next[root]] == 0) {
                next[root]++;
            }

            result.append((char) ('a' + next[root]));
            freq[root][next[root]]--;
        }

        return result.toString();
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}