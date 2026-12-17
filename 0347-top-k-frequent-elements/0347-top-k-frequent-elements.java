class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.merge(num, 1, Integer::sum);
        }

        // Index = frequency, value = all elements with that frequency.
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int freq = entry.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(entry.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int freq = nums.length; freq > 0 && idx < k; freq--) {
            if (buckets[freq] == null) continue;
            for (int num : buckets[freq]) {
                result[idx++] = num;
                if (idx == k) return result;
            }
        }

        return result;
    }
}