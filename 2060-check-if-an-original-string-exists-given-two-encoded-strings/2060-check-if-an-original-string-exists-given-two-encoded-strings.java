import java.util.*;

class Solution {
    private String s1, s2;
    private int n, m;
    private Set<Long> failed;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        failed = new HashSet<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        long key = ((long) i * (m + 1) + j) * 200001L
                   + diff + 100000L;

        if (failed.contains(key)) {
            return false;
        }

        // Parse numbers from s1
        int value = 0;

        for (int p = i; p < n && p < i + 3; p++) {
            char c = s1.charAt(p);

            if (!Character.isDigit(c)) break;

            value = value * 10 + (c - '0');

            if (dfs(p + 1, j, diff + value)) {
                return true;
            }
        }

        // Parse numbers from s2
        value = 0;

        for (int p = j; p < m && p < j + 3; p++) {
            char c = s2.charAt(p);

            if (!Character.isDigit(c)) break;

            value = value * 10 + (c - '0');

            if (dfs(i, p + 1, diff - value)) {
                return true;
            }
        }

        // Extra characters from s1 must match characters from s2
        if (diff > 0 && j < m &&
            !Character.isDigit(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        // Extra characters from s2 must match characters from s1
        else if (diff < 0 && i < n &&
                 !Character.isDigit(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Match equal literal characters
        else if (diff == 0 && i < n && j < m &&
                 s1.charAt(i) == s2.charAt(j) &&
                 !Character.isDigit(s1.charAt(i))) {

            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        failed.add(key);
        return false;
    }
}