class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums1)
         map.put(n,map.getOrDefault(n,0)+1);
        for(int n:nums2)
        {
            if(map.containsKey(n))
            {
                ans.add(n);
                map.put(n,map.get(n)-1);
                if(map.get(n)==0) map.remove(n);
            }
        }
        int [] res=new int[ans.size()];
        for(int i=0;i<res.length;i++)
         res[i]=ans.get(i);
        return res;
    }
}