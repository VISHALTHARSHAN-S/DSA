class Solution {
    public char findTheDifference(String s, String t) {
        int s1=0,s2=0;
        for(char c:s.toCharArray())
         s1+=c;
        for(char c1:t.toCharArray())
         s2+=c1;
        return (char)(s2-s1);
    }
}