class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> hmap = new HashMap<>();

        for (int i= 0; i < nums.length; i++) {
            hmap.merge(nums[i], 1, Integer :: sum);
        }

        List<Integer>[] buckArr = new List[nums.length+1];

        for (int i = 0; i < buckArr.length; i++) {
            buckArr[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer, Integer> e : hmap.entrySet()) {
            buckArr[e.getValue()].add(e.getKey());
        }

        int[] result = new int[k];
        int idx = 0;

        for (int i = buckArr.length - 1; i > 0 && idx < k; i--) {
            for (int num : buckArr[i]) {
                result[idx] = num;
                idx++;
                if (idx == k) {
                return result;
                }
            }
        }
        return result;
    }
}
