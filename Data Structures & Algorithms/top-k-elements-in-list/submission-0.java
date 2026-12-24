class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] bucket = new ArrayList[nums.length + 1];
        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            bucket[freq].add(num);
        }

        int[] ans = new int[k];
        int idx = 0;
        for (int freq = bucket.length - 1; freq >= 1 && idx < k; freq--) {
            for (int num : bucket[freq]) {
                ans[idx++] = num;
                if (idx == k) {
                    break;
                }
            }
        }

        return ans;
    }
}