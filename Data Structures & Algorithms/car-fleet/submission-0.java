class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int [][] pair = new int [position.length][2];
        for(int i=0;i<position.length;i++)
        {
            pair[i][0] = position[i];
            pair[i][1] = speed[i];
        }
        Arrays.sort(pair,(a,b) -> Integer.compare(b[0],a[0]));
        Deque<Double> stack = new ArrayDeque<>();
        for(int [] p: pair)
        {
            double soloTime = ((double) (target - p[0])) / p[1];
            /*
             * If this car would arrive later than any fleet we have already seen,
             * it cannot catch up → it creates a new fleet → push its time.
             *
             * Otherwise (soloTime <= top of stack) it will merge with that fleet,
             * so we simply ignore it.
             */
            if (stack.isEmpty() || soloTime > stack.peek()) {
                stack.push(soloTime);  
            }
        }

        return stack.size();
    }
}
