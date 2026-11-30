class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0;
        int rl = matrix[0].length;
        int r = matrix.length * rl - 1;

        while (l <= r) {
            int mid = l + ((r - l) / 2);
            int num = matrix[mid / rl][mid % rl];
            if (num < target) {
                l = mid + 1;
            } else if (num > target) {
                r = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
