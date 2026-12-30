class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res=new ArrayList<>();
        char[][] grid=new char[n][n];
        for(char[] c:grid){
            Arrays.fill(c,'.');
        }
        int[] r=new int[n];
        int[] l=new int[2*n-1];
        int[] u=new int[2*n-1];
        solve(n,grid,0,r,l,u,res);
        return res;
    }
    public void solve(int n,char[][] grid,int col,int[] r,int[] l,
    int[] u,List<List<String>> res){
        if(col==n){
            res.add(f(grid));
            return;
        }
        for(int row=0;row<n;row++){
            if(r[row]==0 && l[row+col]==0 && u[n-1+col-row]==0){
                grid[row][col]='Q';
                r[row]=1;
                l[row+col]=1;
                u[n-1+col-row]=1;
                solve(n,grid,col+1,r,l,u,res);
                grid[row][col]='.';
                r[row]=0;
                l[row+col]=0;
                u[n-1+col-row]=0;
                

            }
        }
    }
    public List<String> f(char[][] grid){
        List<String> s=new ArrayList<>();
        for(char[] a:grid){
            s.add(new String(a));
        }
        return s;
    }
}