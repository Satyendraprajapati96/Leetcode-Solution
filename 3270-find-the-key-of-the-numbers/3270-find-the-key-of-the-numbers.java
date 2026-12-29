class Solution {
    public int generateKey(int num1, int num2, int num3) {
        int key = 0;

        int[] factors = {1, 10, 100, 1000};

        for (int factor : factors) {
            int d1 = (num1 / factor) % 10;
            int d2 = (num2 / factor) % 10;
            int d3 = (num3 / factor) % 10;

            int minDigit = Math.min(d1, Math.min(d2, d3));

            key += minDigit * factor;
        }

        return key;
    }
}