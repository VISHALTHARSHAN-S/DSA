class Solution {
    public int trap(int[] height) {
        int[]lmax=new int [height.length];
        int[]rmax=new int [height.length];
        int res=0;
        for(int i=0;i<lmax.length;i++)
        {
            if(i==0)lmax[i]=height[i];
            else lmax[i]=Math.max(lmax[i-1],height[i]);
        }
        for(int i=rmax.length-1;i>=0;i--)
        {
            if(i==rmax.length-1)rmax[i]=height[i];
            else rmax[i]=Math.max(rmax[i+1],height[i]);
        }
        for(int i=0;i<height.length;i++)
        {
            res+=Math.min(rmax[i],lmax[i])-height[i];
        }
        return res;
    }
}