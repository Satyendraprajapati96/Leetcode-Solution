import java.util.Arrays;

class Solution {
    public int longestBalanced(String s) {
        int n = s.length();
        int ans = 0;

        // Case 1: One distinct character
        int run = 0;

        for (int i = 0; i < n; i++) {
            if (i > 0 && s.charAt(i) == s.charAt(i - 1)) {
                run++;
            } else {
                run = 1;
            }
            ans = Math.max(ans, run);
        }

        // Case 2: Exactly two distinct characters
        char[][] pairs = {
            {'a', 'b'},
            {'a', 'c'},
            {'b', 'c'}
        };

        int offset = n;

        for (char[] pair : pairs) {
            int[] seen = new int[2 * n + 1];
            int[] first = new int[2 * n + 1];

            int segment = 1;
            int diff = 0;

            seen[offset] = segment;
            first[offset] = -1;

            for (int i = 0; i < n; i++) {
                char ch = s.charAt(i);

                if (ch != pair[0] && ch != pair[1]) {
                    segment++;
                    diff = 0;

                    seen[offset] = segment;
                    first[offset] = i;
                    continue;
                }

                diff += (ch == pair[0]) ? 1 : -1;

                int index = diff + offset;

                if (seen[index] == segment) {
                    ans = Math.max(ans, i - first[index]);
                } else {
                    seen[index] = segment;
                    first[index] = i;
                }
            }
        }

        // Case 3: All three distinct characters
        int size = 1;
        while (size < 4 * (n + 1)) {
            size <<= 1;
        }

        long[] keys = new long[size];
        int[] positions = new int[size];
        boolean[] used = new boolean[size];

        int mask = size - 1;

        used[0] = true;
        keys[0] = 0;
        positions[0] = -1;

        int a = 0, b = 0, c = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == 'a') a++;
            else if (ch == 'b') b++;
            else c++;

            long x = a - b;
            long y = a - c;

            long key = (x << 32) | (y & 0xffffffffL);

            long h = key;
            h ^= h >>> 33;
            h *= 0xff51afd7ed558ccdL;
            h ^= h >>> 33;
            h *= 0xc4ceb9fe1a85ec53L;
            h ^= h >>> 33;

            int index = (int) h & mask;

            while (used[index] && keys[index] != key) {
                index = (index + 1) & mask;
            }

            if (used[index]) {
                ans = Math.max(ans, i - positions[index]);
            } else {
                used[index] = true;
                keys[index] = key;
                positions[index] = i;
            }
        }

        return ans;
    }
}