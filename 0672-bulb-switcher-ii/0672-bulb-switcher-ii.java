
class Solution {
    public int flipLights(int n, int presses) {
        HashSet<Integer> set = new HashSet<>();

        n = Math.min(n, 3);

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 1; i <= n; i++) {
                int on = 1;

                if ((mask & 1) != 0) on ^= 1;
                if ((mask & 2) != 0 && i % 2 == 0) on ^= 1;
                if ((mask & 4) != 0 && i % 2 == 1) on ^= 1;
                if ((mask & 8) != 0 && i % 3 == 1) on ^= 1;

                if (on == 1) {
                    state |= (1 << (i - 1));
                }
            }

            set.add(state);
        }

        return set.size();
    }
}
