class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hs = new HashSet<>();

        for (int i =0; i < nums.length; i++) {
            if(!hs.add(nums[i])) {
                return true;
            }
        }

        return false;
    }
}