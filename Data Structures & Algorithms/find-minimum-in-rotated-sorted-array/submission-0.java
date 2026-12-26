class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;   // minimum is to the right of mid
            } else {
                right = mid;      // minimum is mid or to its left
            }
        }
        return nums[left];        // left == right → the minimum
    }
}