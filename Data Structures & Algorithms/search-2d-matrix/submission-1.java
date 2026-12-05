class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix.length, c = matrix[0].length;

        //Binary Search on the last column to find the row containing the target.
        int start = 0, end = r - 1;
        while (start < end) {

            int mid = start + (end - start)/2;

            if (matrix[mid][c-1] < target) {
                start = mid + 1;
            } else if (matrix[mid][c-1] > target) {
                end = mid;
            } else {
                return true;
            }
        }

        //Now, start = end. So we Binary Search on the row which contains the target i.e., either start or end can be used.
        
        int idx = binarySearch(matrix[start], target);

        if (idx != -1) {
            return true;
        }

        return false;
    }

    public int binarySearch(int[] nums, int target) {
        int start = 0, end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start)/2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }
}
