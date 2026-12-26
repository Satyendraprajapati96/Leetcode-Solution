class Solution {
    public String maximumOddBinaryNumber(String s) {
        int n = s.length();
        char[] result = new char[n];

        Arrays.fill(result, '0');

        int i = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '1') {
                if (result[n - 1] == '1') {
                    result[i] = '1';
                    i++;
                } else {
                    result[n - 1] = '1';
                }
            }
        }

        return new String(result);
    }
}