class Solution {
    public int totalDay(int i,int [] nums)
    {
        int load=0,day=1;
        for(int n:nums)
        {
            if(load+n<=i)
             load+=n;
            else{
                day++;
                load=n;
            }
        }
        return day;
    }
    public int shipWithinDays(int[] weights, int days) {
        int high=0,low=Integer.MIN_VALUE;
        for(int n:weights)
        {
            high+=n;
            low=Math.max(low,n);
        }
        while(low<=high)
        {
            int mid=low+((high-low)/2);
            int d=totalDay(mid,weights);
            if(d<=days) high=mid-1;
            else low=mid+1;
        }
        return low;

    }
}