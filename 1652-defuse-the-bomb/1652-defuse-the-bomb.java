class Solution {
    public int[] decrypt(int[] code, int k) {
        int [] ans=new int[code.length];
        if(k==0) return ans;
        int n=code.length;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            for(int j=1;j<=Math.abs(k);j++)
            {
                if(k>0) sum+=code[(i+j)%n];
                else sum+=code[(i-j+n)%n];
            }
            ans[i]=sum;
        }
        return ans;
    }
}