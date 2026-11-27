class Solution {
    public int totalHammingDistance(int[] nums) {
        int total = 0;
        // Check each bit position (0 to 31 for 32-bit integers)
        for (int i = 0; i < 32; i++) {
            int countOnes = 0;
            // Count how many numbers have the i-th bit set
            for (int num : nums) {
                if ((num & (1 << i)) != 0) {
                    countOnes++;
                }
            }
            // Numbers with the i-th bit unset
            int countZeros = nums.length - countOnes;
            // Each pair of (one, zero) contributes 1 to the Hamming distance
            total += countOnes * countZeros;
        }
        return total;
    }
}