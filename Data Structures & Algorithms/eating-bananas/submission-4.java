class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int s = 1, e = max(piles), rate = e;

        while (s <= e) {

            int m = s + (e-s)/2;

            long time = 0;

            for (int pile : piles) {

                time += (pile + m - 1)/m;
            }

            if (time <= h) {
                rate = m;
                e = m - 1;
            } else {
                 s = m + 1;
            }
        }

        return rate;
    }

    public int max(int[] nums) {
        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        return max;
    }
}