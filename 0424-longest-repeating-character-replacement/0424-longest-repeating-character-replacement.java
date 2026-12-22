class Solution {
    public int characterReplacement(String s, int k) {
        int right=0,left=0,maxfreq=0,maxlen=0;
        int [] freq=new int [26];
        while(right<s.length())
        {
            freq[s.charAt(right)-'A']++;
            maxfreq=Math.max(maxfreq,freq[s.charAt(right)-'A']);
            if((right-left+1)-maxfreq>k)
            {
                freq[s.charAt(left)-'A']--;
                left++;
            }
            else maxlen=Math.max(maxlen,(right-left+1));
            right++;
        }
        return maxlen;
    }
}