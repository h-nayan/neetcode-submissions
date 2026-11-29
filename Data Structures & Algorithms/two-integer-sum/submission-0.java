class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i<nums.length; i++) {
            Integer j = hm.get(target - nums[i]);

            if (j != null) {
                return new int[] {j, i};
            }

            hm.put(nums[i], i);
        }

        return new int[] {-1, -1};
    }
}
