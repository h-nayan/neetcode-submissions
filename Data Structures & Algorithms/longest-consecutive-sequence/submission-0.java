class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> hs = new HashSet<>();

        for (int num : nums) {
            hs.add(num);
        }

        int longConsSeq = 0;

        for (int num : hs) {
            if (!hs.contains(num-1)) {
                int len = 1;

                while (hs.contains(num+len)) {
                    len++;
                }
                longConsSeq = Math.max(longConsSeq, len);
            }
        }

        return longConsSeq;
    }
}
