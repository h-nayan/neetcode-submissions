class Solution {
    public int findMin(int[] nums) {
       
       int l = 0, r = nums.length - 1, minVal = nums[l];

       while (l < r) {

        if (nums[l] < nums[r]) {

            minVal = nums[l];
            r--;
        } else {

            minVal = nums[r];
            l++;
        }
        
       }

       return minVal;
    }
}
