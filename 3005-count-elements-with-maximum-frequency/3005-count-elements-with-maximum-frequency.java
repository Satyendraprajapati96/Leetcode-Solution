class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] count = new int[101];
        int maxFreq = 0;
        int total = 0;

        for (int num : nums) {
            count[num]++;
            int freq = count[num];

            if (freq > maxFreq) {
                maxFreq = freq;
                total = maxFreq;
            } else if (freq == maxFreq) {
                total += maxFreq;
            }
        }

        return total;
    }
}