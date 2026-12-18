class Solution {
    public int thirdMax(int[] nums) {
        Long first = null;
        Long second = null;
        Long third = null;
        
        for (int x : nums) {
            long val = x;
            
            if (first != null && val == first) continue;
            if (second != null && val == second) continue;
            if (third != null && val == third) continue;
            
            if (first == null || val > first) {
                third = second;
                second = first;
                first = val;
            } else if (second == null || val > second) {
                third = second;
                second = val;
            } else if (third == null || val > third) {
                third = val;
            }
        }
        
        return third != null ? third.intValue() : first.intValue();
    }
}