class Solution {
    public int maxArea(int[] height) {
        int res=0;
        int left=0,right=height.length-1;
        while(left<right)
        {
            int min=Math.min(height[left],height[right]);
            int width=right-left;
            int area=width*min;
            res=Math.max(area,res);
            if(height[left]==min)left++;
            else right--;
        }
        return res;
    }
}