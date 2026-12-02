class Solution {
    public static int countSegments(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            // A segment starts when:
            // 1. The character is not a space, AND
            // 2. Either it's the first character OR the previous character was a space
            if (s.charAt(i) != ' ' && (i == 0 || s.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSegments("Hello, my name is John")); // 5
        System.out.println(countSegments("Hello"));                    // 1
        System.out.println(countSegments("   "));                      // 0
        System.out.println(countSegments(""));                         // 0
        System.out.println(countSegments("a a"));                      // 2
    }
}