class Solution {
    public int findMin(int[] nums) {
        int s = 0, e = nums.length - 1, result = nums[0];
        while (s <= e) {

            if (nums[s] < nums[e]) {
                result = Math.min(result, nums[s]);
                break;
            }

            int m = s + (e-s)/2;

            result = Math.min(result,nums[m]);

            if (nums[m] >= nums[s]) {
                s = m + 1;
            } else {
                e = m - 1;
            }
        }

        return result;
    }
}
