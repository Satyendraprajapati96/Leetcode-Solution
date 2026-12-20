class Solution {
    public int minFlips(String s) {
        int n = s.length();

        if (n <= 2) return 0;

        int ones = 0;
        int zeros = 0;

        for (char c : s.toCharArray()) {
            if (c == '1') {
                ones++;
            } else {
                zeros++;
            }
        }

        int ans = zeros;

        // Keep at most one '1'
        ans = Math.min(ans, Math.max(0, ones - 1));

        // Make string 100...001
        int flips = 0;

        if (s.charAt(0) == '0') flips++;
        if (s.charAt(n - 1) == '0') flips++;

        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == '1') {
                flips++;
            }
        }

        return Math.min(ans, flips);
    }
}