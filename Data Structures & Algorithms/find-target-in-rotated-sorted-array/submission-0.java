class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

         while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;                          // found
            }

            if (nums[left] <= nums[mid]) {           // left half is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;                 // target is in left half
                } else {
                    left = mid + 1;                  // target is in right half
                }
            } else {                                 // right half is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;                  // target is in right half
                } else {
                    right = mid - 1;                 // target is in left half
                }
            }
        }
        return -1;   
    }
}
