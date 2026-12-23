class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int right=0,left=0,sum=0;
        int maxlen=Integer.MAX_VALUE;
        while(right<nums.length)
        {
            sum+=nums[right];
            while(sum>=target)
            { 
                maxlen=Math.min(maxlen,(right-left+1));
                sum-=nums[left];
                left++;
            }
           
            right++;
        }
        return (maxlen!=Integer.MAX_VALUE)?maxlen:0;
    }
}