class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        if (maxCost==1) return 0;
        int cost=0,right=0,left=0,len=0;
        while(right<s.length())
        {
            cost+=Math.abs(s.charAt(right)-t.charAt(right));
            if(cost>maxCost && left<right){
             cost-=Math.abs(s.charAt(left)-t.charAt(left));
             left++;}
            len=Math.max(right-left+1,len);
            right++;
        }
        return len;
    }
}