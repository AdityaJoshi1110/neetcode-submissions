class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxElement = piles[0];
        for(int i=0;i<piles.length;i++)
        {
            if(maxElement<piles[i])
            {
                maxElement=piles[i];
            }
        }
        int left = 1;
        int right = maxElement;
        Arrays.sort(piles);
        int min=0;
        while(left<right)
        {
            int mid=left+(right-left)/2;
            int hours=0;
            for(int i=0;i<piles.length;i++)
            {
                hours += (long) Math.ceil((double) piles[i] / mid);
            }
            if(hours<=h)
            {
                right=mid;
            }
            else if(hours>h)
            {
                left=mid+1;
            }
        }
        return left;
    }
}
