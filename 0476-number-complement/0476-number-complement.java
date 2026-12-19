class Solution {
    public int findComplement(int num) {
        int bits = 32 - Integer.numberOfLeadingZeros(num); // bit length
        return num == 0 ? 1 : num ^ ((1 << bits) - 1);
    }
}