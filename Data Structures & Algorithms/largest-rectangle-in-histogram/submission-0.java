class Solution {
    public int largestRectangleArea(int[] h) {
        Deque<Integer> st = new ArrayDeque<>(); // monotone stack storing indices
        int max = 0;
        int n   = h.length;
        for (int i = 0; i <= n; i++)
        {
            int cur = (i == n) ? 0 : h[i];  

            while (!st.isEmpty() && cur < h[st.peek()]) {
                int idx    = st.pop();           // index whose rectangle ends here
                int height = h[idx];
                int left   = st.isEmpty() ? -1 : st.peek();
                int width  = i - left - 1;       // number of bars that can use 'height'
                max = Math.max(max, height * width);
            }
            // push current position as potential future left boundary
            st.push(i);
        }

     return max;
    }
}
