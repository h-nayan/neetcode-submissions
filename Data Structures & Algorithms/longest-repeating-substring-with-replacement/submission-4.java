class Solution {
    public int characterReplacement(String s, int k) {

        Map<Character, Integer> hmap = new HashMap<>();

        int l = 0, maxFreq = 0, maxLen = 0;

        for (int r = 0; r < s.length(); r++) {

            hmap.merge(s.charAt(r), 1, Integer :: sum);

            maxFreq = Math.max(maxFreq, hmap.get(s.charAt(r)));

            while ((r - l + 1) - maxFreq > k) {

                hmap.merge(s.charAt(l), -1, Integer :: sum);
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }
}
