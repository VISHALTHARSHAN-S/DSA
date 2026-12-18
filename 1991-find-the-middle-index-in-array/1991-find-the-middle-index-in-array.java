class Solution {
    public int findMiddleIndex(int[] nums) {
        int n=nums.length,total=0;
        for(int i=0;i<n;i++)
           total+=nums[i];
        int left=0;
        for(int i=0;i<n;i++)
        {
            int right=(i==n-1)?0:(total-nums[i]-left);
            if(left==right) return i;
            left+=nums[i];
        }
        return -1;
    }
}