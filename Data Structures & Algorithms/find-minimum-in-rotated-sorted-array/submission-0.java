class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;

        while (l<r) {
            if (nums[l] < nums[r]) {
                r--;
            } else {
                l++;
            }
        }

        return nums[l];
    }
}
