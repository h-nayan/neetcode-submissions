class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0, zeros = 0, len = 0;

        for (int r = 0; r < nums.length; r++) {

            if (nums[r] == 0) {
                zeros++;
            }

            while (zeros > k) {

                if (nums[l] == 0) {
                    zeros--;
                }
                l++;
            }

            len = Math.max(len, r - l +1);
        }

        return len;
    }
}