class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];

        for (char[] mapping : mappings) {
            allowed[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (original != target && !allowed[original][target]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}