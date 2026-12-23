class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long result = 0;
        long current = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            current += i - last[c];
            result += current;

            last[c] = i;
        }

        return result;
    }
}