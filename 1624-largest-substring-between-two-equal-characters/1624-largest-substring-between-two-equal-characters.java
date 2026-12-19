class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int[] firstIndex = new int[26];
        Arrays.fill(firstIndex, -2);  // -2 means not seen

        int max = -1;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            if (firstIndex[c] == -2) {
                firstIndex[c] = i;           // record first occurrence
            } else {
                max = Math.max(max, i - firstIndex[c] - 1);  // update max
            }
        }

        return max;
    }
}