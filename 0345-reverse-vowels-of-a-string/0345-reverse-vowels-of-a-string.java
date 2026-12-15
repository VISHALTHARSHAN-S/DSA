class Solution {
    public static boolean vowel(char ch)
    {
        ch=Character.toLowerCase(ch);
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') return true;
        else return false;
    }
    public String reverseVowels(String s) {
        char [] ch=s.toCharArray();
        int i=0,j=ch.length-1;
        while(i<j)
        {
            if(!vowel(ch[i])) i++;
            else if(!vowel(ch[j])) j--;
            else{
                char temp=ch[i];
                ch[i]=ch[j];
                ch[j]=temp;
                i++;j--;
            }
            
        }
       return new String(ch);
    }
}