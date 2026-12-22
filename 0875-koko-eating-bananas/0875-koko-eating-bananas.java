class Solution {
    public int maxi(int[] piles)
    {
        int max=piles[0];
        for(int n:piles)
        {
            if(n>max) max=n;
        }
        return max;
    }
    public long totalhr(int i,int[]piles)
    {
        long total=0;
        for(int n:piles)
          total+=((n+(long)i-1)/i);
        return total;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low=1,high=maxi(piles);
        while(low<=high)
        {
            int mid=low+((high-low)/2);
            long total=totalhr(mid,piles);
            if(total<=h) high=mid-1;
            else low=mid+1;
        }
        return low;
    }
}