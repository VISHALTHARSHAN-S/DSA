class Solution {
    public boolean vowel(char ch)
    {
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') return true;
        return false;
    }
    public int maxVowels(String s, int k) {
        int count=0,max=0;
        for(int i=0;i<k;i++)
        {
            char ch=s.charAt(i);
            if(vowel(ch)) count++;
        }
        max=Math.max(max,count);
        for(int i=k;i<s.length();i++)
        {
            char ch=s.charAt(i);
            char ch1=s.charAt(i-k);
            if(vowel(ch))count+=1;
            if(vowel(ch1))count-=1;
            max=Math.max(max,count);
        }

        return max;
    }
}