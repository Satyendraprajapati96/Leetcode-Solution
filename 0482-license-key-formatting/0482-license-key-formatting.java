class Solution {
    public String licenseKeyFormatting(String s, int k) {
        String clean = s.replace("-", "").toUpperCase();

        if (clean.isEmpty()) {
            return "";
        }

        int first = clean.length() % k;

        if (first == 0) {
            first = k;
        }

        StringBuilder sb = new StringBuilder(clean.substring(0, first));

        for (int i = first; i < clean.length(); i += k) {
            sb.append('-');
            sb.append(clean, i, i + k);
        }

        return sb.toString();
    }
}