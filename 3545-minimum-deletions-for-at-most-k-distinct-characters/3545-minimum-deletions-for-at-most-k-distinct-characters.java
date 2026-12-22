class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] counts = new int[distinct];
        int idx = 0;

        for (int f : freq) {
            if (f > 0) {
                counts[idx++] = f;
            }
        }

        Arrays.sort(counts);

        int deletions = 0;

        for (int i = 0; i < distinct - k; i++) {
            deletions += counts[i];
        }

        return deletions;
    }
}