class Solution {
    public int findNonMinOrMax(int[] nums) {
        if (nums.length < 3) return -1;

        int x = nums[0], y = nums[1], z = nums[2];

        int min = Math.min(Math.min(x, y), z);
        int max = Math.max(Math.max(x, y), z);

        if (x != min && x != max) return x;
        if (y != min && y != max) return y;
        return z;
    }
}