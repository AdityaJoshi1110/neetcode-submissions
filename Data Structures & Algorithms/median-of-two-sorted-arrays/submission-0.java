class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int total = n1 + n2;
        double median = 0;

        if (n1 < n2)
            median = leftPartition(nums1, n1, nums2, n2);
        else
            median = leftPartition(nums2, n2, nums1, n1);

        return median;
    }

    double leftPartition(int[] small, int n1, int[] large, int n2) {
        int left = 0;
        int right = n1;                    // can take 0..n1 elements from small
        int half = (n1 + n2 + 1) / 2;      // size of the left half

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int leftPartitionSmall = mid;                 // count taken from small
            int leftPartitionLarge = half - mid;          // count taken from large

            int smallLeft  = (leftPartitionSmall == 0)  ? Integer.MIN_VALUE : small[leftPartitionSmall - 1];
            int smallRight = (leftPartitionSmall == n1) ? Integer.MAX_VALUE : small[leftPartitionSmall];
            int largeLeft  = (leftPartitionLarge == 0)  ? Integer.MIN_VALUE : large[leftPartitionLarge - 1];
            int largeRight = (leftPartitionLarge == n2) ? Integer.MAX_VALUE : large[leftPartitionLarge];

            if (smallLeft <= largeRight && largeLeft <= smallRight) {
                if ((n1 + n2) % 2 == 0)
                    return ((long) Math.max(smallLeft, largeLeft) + Math.min(smallRight, largeRight)) / 2.0;
                else
                    return Math.max(smallLeft, largeLeft);
            }
            else if (largeLeft > smallRight)
                left = mid + 1;     // take more from small
            else
                right = mid - 1;    // take fewer from small
        }

        return 0; // unreachable for valid sorted input
    }
}