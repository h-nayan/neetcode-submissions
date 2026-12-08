class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int i = 1, j = max(piles), res = j;

        while(i <= j) {

            int k = i + (j-i)/2;

            long hours = 0;

            for (int pile : piles) {
                hours += Math.ceil((double)pile/k);
            }

            if (hours <= h) {
                res = k;
                j = k - 1;
            } else {
                i = k + 1;
            }
        }

        return res;
    }

    public int max(int[] nums) {
        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        return max;
    }
}