class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> deque = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();

        for (int l = 0, r = 0; r < nums.length; r++) {

            // Remove smaller elements from back
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] < nums[r]) {
                deque.pollLast();
            }

            // Add current index
            deque.offerLast(r);

            // Remove elements outside the window
            if (deque.peekFirst() < l) {
                deque.pollFirst();
            }

            // Window size reached k
            if (r - l + 1 == k) {

                result.add(nums[deque.peekFirst()]);

                l++;
            }
        }

        // Convert ArrayList to int[]
        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }
}