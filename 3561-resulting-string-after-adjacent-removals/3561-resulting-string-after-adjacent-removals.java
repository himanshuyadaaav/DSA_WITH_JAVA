class Solution {
    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int top = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (top > 0) {
                int diff = Math.abs(stack[top - 1] - c);

                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }

            stack[top++] = c;
        }

        return new String(stack, 0, top);
    }
}