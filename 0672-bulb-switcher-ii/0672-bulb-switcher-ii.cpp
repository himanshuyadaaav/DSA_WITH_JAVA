class Solution {
public:
    int flipLights(int n, int presses) {
        set<string> states;

        int len = min(n, 6);

        for (int mask = 0; mask < 16; mask++) {
            int used = __builtin_popcount(mask);

            if (used > presses || (presses - used) % 2 != 0)
                continue;

            string bulbs(len, '1');

            for (int i = 0; i < len; i++) {
                int pos = i + 1;

                if (mask & 1)
                    bulbs[i] ^= 1;

                if ((mask & 2) && pos % 2 == 0)
                    bulbs[i] ^= 1;

                if ((mask & 4) && pos % 2 == 1)
                    bulbs[i] ^= 1;

                if ((mask & 8) && (pos - 1) % 3 == 0)
                    bulbs[i] ^= 1;
            }

            states.insert(bulbs);
        }

        return states.size();
    }
};