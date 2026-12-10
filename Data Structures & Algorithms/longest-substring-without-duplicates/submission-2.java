class Solution {
    public int lengthOfLongestSubstring(String s) {

        if (s.length() == 0 || s.equals(null)) {
            return 0;
        }

        Map<Character,Integer> hmap = new HashMap<>();

        int l = 0, len = 0;

        for (int r = 0; r < s.length(); r++) {

            char c = s.charAt(r);
            hmap.merge(c, 1, Integer :: sum);

            while (hmap.get(c) > 1) {

                hmap.merge(s.charAt(l), -1, Integer :: sum);
                l++;
            }

            len = Math.max(len, r - l + 1);
        }

        return len;
    }
}
