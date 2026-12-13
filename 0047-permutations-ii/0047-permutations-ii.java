import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null || nums.length == 0) return res;
        
        Arrays.sort(nums); // Sort so duplicates are adjacent
        
        boolean[] used = new boolean[nums.length];
        List<Integer> temp = new ArrayList<>();
        
        backtrack(nums, used, temp, res);
        return res;
    }
    
    private void backtrack(int[] nums, boolean[] used, List<Integer> temp, List<List<Integer>> res) {
        // Base case: complete permutation
        if (temp.size() == nums.length) {
            res.add(new ArrayList<>(temp));
            return;
        }
        
        for (int i = 0; i < nums.length; i++) {
            // Skip already-used elements
            if (used[i]) continue;
            
            // Skip duplicates: only use the leftmost unused copy
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            
            // Choose
            used[i] = true;
            temp.add(nums[i]);
            
            // Explore
            backtrack(nums, used, temp, res);
            
            // Un-choose (backtrack)
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}