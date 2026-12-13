class Solution {
    public int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> hmap = new HashMap<>();

        int l = 0, len = 0;

        for (int r = 0; r < s.length(); r++) {

            hmap.merge(s.charAt(r), 1, Integer :: sum);

            while (hmap.get(s.charAt(r)) > 1) {

                hmap.merge(s.charAt(l), -1, Integer :: sum);
                l++;
            }

            len = Math.max(len,r - l + 1);
        }

        return len;
    }
}