import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        Set<String> states = new HashSet<>();

        int len = Math.min(n, 6);

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            char[] bulbs = new char[len];
            Arrays.fill(bulbs, '1');

            for (int i = 0; i < len; i++) {
                int pos = i + 1;
                int flip = 0;

                if ((mask & 1) != 0) flip ^= 1;
                if ((mask & 2) != 0 && pos % 2 == 0) flip ^= 1;
                if ((mask & 4) != 0 && pos % 2 == 1) flip ^= 1;
                if ((mask & 8) != 0 && (pos - 1) % 3 == 0) flip ^= 1;

                if (flip == 1) {
                    bulbs[i] = '0';
                }
            }

            states.add(new String(bulbs));
        }

        return states.size();
    }
}