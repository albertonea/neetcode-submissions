class Solution {
    public int search(int[] nums, int target) {
        if (nums.length == 0) return -1;
        if (nums.length == 1) {
            return nums[0] == target ? 0 : -1;
        } 
        int l = 0;
        int r = nums.length - 1;

        // binary to find split
        while (l < r) {
            int m = l + ((r - l) / 2);
            if (nums[m] < nums[r]) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        // binary to find number
        if (l == 0) {
            r = nums.length - 1;
        } else {
            int s = nums[0];
            int ml = nums[l - 1];
            int mg = nums[l];
            int e = nums[nums.length - 1];

            if (target == ml) return l - 1;
            if (target == mg) return l;
            if (target == s) return 0;
            if (target == e) return nums.length - 1;
            if (s < target && target < ml) {
                r = l - 1;
                l = 0;
            } else {
                r = nums.length - 1;
            }
        }

        System.out.println(l);
        System.out.println(r);
        
        while (l <= r) {
            int m = l + ((r - l) / 2);
            if (nums[m] < target) {
                l = m + 1;
            } else if (nums[m] > target){
                r = m - 1;
            } else {
                return m;
            }
        }

        return -1;
    }
}
