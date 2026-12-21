class Solution {
    public int minimumRecolors(String blocks, int k) {
        int min=Integer.MAX_VALUE,changes=0;
        int left=0,right=0;
        while(right<blocks.length())
        {
            char ch=blocks.charAt(right);
            if(ch=='W'){
                changes++;
            }
            
            if(right-left+1==k)
            {
                char ch1=blocks.charAt(left);
                min=Math.min(min,changes);
                if(ch1=='W'){
                    changes--;
                }
                left++;
            }
            right++;
        }
        return min;
    }
}