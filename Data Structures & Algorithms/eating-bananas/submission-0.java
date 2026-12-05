class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = maxValue(piles), result = r;

        while (l <= r) {

            int k = l + (r-l)/2;

            long time = 0;

            for (int pile : piles) {
                time += Math.ceil((double)pile/k);
            }

            if (time <= h) {
                result = k;
                r = k-1;
            } else {
                l = k + 1;
            }
        }

        return result;
    }

    public int maxValue(int[] nums) {
        int maxValue = 0;

        for (int num : nums) {
            maxValue = Math.max(maxValue,num);
        }

        return maxValue;
    }
}
