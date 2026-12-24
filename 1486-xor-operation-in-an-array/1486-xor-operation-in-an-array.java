class Solution {
    public int xorOperation(int n, int start) {
        int result = 0;
        for (int i = 0; i < n; i++) {
            // Calculate the current element and XOR it with the result
            result ^= (start + 2 * i);
        }
        return result;
    }
}