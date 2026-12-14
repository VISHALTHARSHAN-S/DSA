class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int low=0,high=tokens.length-1;
        int max=0,score=0;
        while(low<=high)
        {
            if(power>=tokens[low])
            {
                score+=1;
                power-=tokens[low];
                max=Math.max(max,score);
                low++;
            }
            else if(score>0)
            {
                power+=tokens[high];
                score-=1;
                high--;
            }
            else
             break;
        }
        return max;
    }
}