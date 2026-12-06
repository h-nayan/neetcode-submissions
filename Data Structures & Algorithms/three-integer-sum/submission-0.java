class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        List<List<Integer>> list = new ArrayList<>();

        Arrays.sort(nums);

        for (int a = 0; a < nums.length; a++) {

            if (nums[a] > 0) {
                break;
            }

            if (a > 0 && nums[a] == nums[a-1]) {
                continue;
            }

            int start = a + 1, end = nums.length - 1;

            while (start < end) {

                int sum = nums[a] + nums[start] + nums[end];

                if (sum > 0) {
                    end--;
                } else if (sum < 0) {
                    start++;
                } else {
                    list.add(Arrays.asList(nums[a], nums[start], nums[end]));
                    start++;
                    end--;

                    while (start < end && nums[start] == nums[start-1]) {
                start++;
            }
                }
            }
        }

        return list;
    }
}
