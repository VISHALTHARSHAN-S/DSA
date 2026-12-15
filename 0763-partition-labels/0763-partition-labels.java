class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            map.put(ch,i);
        }
        //System.out.println(map);
        int size=0,end=0;
        for(int j=0;j<s.length();j++)
        {
            char ch=s.charAt(j);
            end=Math.max(end,map.get(ch));
            size++;
            if(end==j)
            {
                ans.add(size);
                size=0;
            }
        }
        return ans;
    }
}