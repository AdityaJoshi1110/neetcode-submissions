class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];                 // default values are 0
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices

        for (int i = 0; i < n; i++) {
            int curTemp = temperatures[i];

            // Resolve all previous days that are colder than curTemp
            while (!stack.isEmpty() && curTemp > temperatures[stack.peek()]) {
                int idx = stack.pop();               // index of a colder day
                result[idx] = i - idx;               // distance to warmer day
            }

            // Current day may become a candidate for earlier days
            stack.push(i);
        }

        // Remaining indices in the stack already have result 0 (no warmer day)
        return result;
    }
}