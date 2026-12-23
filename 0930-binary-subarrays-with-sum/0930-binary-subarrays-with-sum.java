class Solution {
    public int subarraysum(int []nums,int goal)
    {
        int right=0,left=0,sum=0,count=0;
        if(goal<0) return 0;
        int n=nums.length;
        while(right<n)
        {
            sum+=nums[right];
            while(sum>goal)
            {
                sum-=nums[left];
                left++;
            }
            count+=right-left+1;
            right++;
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        int target=subarraysum(nums,goal);
        int target1=subarraysum(nums,goal-1);
        return target-target1;
    }
}