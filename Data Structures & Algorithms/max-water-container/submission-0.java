class Solution {
    public int maxArea(int[] heights) {

        int maxArea = 0;

        int l = 0, r = heights.length - 1;

        while (l < r) {

            int newArea = Math.min(heights[l], heights[r]) * (r - l);

            maxArea = Math.max(newArea, maxArea);

            if (heights[l] > heights[r]) {
                r--;
            } else {
                l++;
            }
        }

        return maxArea;
    }
}
