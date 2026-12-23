class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1)return 0;
        int right=0,left=0,sum=1,count=0;
        int n=nums.length;
        while(right<n)
        {
            sum*=nums[right];
            while(sum>=k&&left<=right)
            {
                sum/=nums[left];
                left++;
            }
            count+=right-left+1;
            right++;
        }
        return count;

    }
}