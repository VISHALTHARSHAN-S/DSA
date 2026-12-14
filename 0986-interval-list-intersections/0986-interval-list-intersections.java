class Solution {
    public int[][] intervalIntersection(int[][] a, int[][] b) {
       ArrayList<int[]> ans=new ArrayList<>();
        int i=0,j=0,k=0;
        while(i<a.length&&j<b.length)
        {
            if(a[i][0]<=b[j][1]&&a[i][1]>=b[j][0])
            {
                int temp=Math.max(a[i][0],b[j][0]);
                int temp1=Math.min(a[i][1],b[j][1]);
                ans.add(new int []{temp,temp1});
            }
            if(a[i][1]>=b[j][1])j++;
            else i++;
        }
        return ans.toArray(new int [ans.size()][]);
    }
}