class Solution {
    public int numSquarefulPerms(int[] nums) {
        Arrays.sort(nums);
        return dfs(nums, new boolean[nums.length], -1, 0);
    }

    private int dfs(int[] nums, boolean[] used, int prev, int depth) {
        if (depth == nums.length) return 1;   // complete permutation found

        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue; // dedupe
            if (prev != -1 && !isPerfectSquare(prev + nums[i])) continue;

            used[i] = true;
            count += dfs(nums, used, nums[i], depth + 1);
            used[i] = false;
        }
        return count;
    }

    private boolean isPerfectSquare(int x) {
        int r = (int) Math.sqrt(x);
        return r * r == x;
    }
}