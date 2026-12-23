class Solution {
    private void solve(int[][] land, boolean[][] vis, int i, int j, int[] curr){
        if(i==land.length || j==land[0].length){
            return;
        }

        if(vis[i][j]){
            return;
        }

        vis[i][j]=true;
        if(i<land.length-1 && land[i+1][j]==1){
            solve(land, vis, i+1, j, curr);
        }
        if(j<land[0].length-1 && land[i][j+1]==1){
            solve(land, vis, i, j+1, curr);
        }
        if(i<land.length-1 && j<land[0].length-1 && land[i+1][j]==1 && land[i][j+1]==1 && land[i+1][j+1]==1){
            solve(land, vis, i+1, j+1, curr);
        }

        
        curr[2]=Math.max(i, curr[2]);
        curr[3]=Math.max(j, curr[3]);
        

        return;


    }
    public int[][] findFarmland(int[][] land) {
        int m=land.length, n=land[0].length;
        boolean[][] vis=new boolean[m][n];
        List<int[]> ans=new ArrayList<>();

        // for(int[] arr: vis)
        // Arrays.fill(arr, -1);
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    if(!vis[i][j]){
                        int[] curr=new int[4];
                        curr[0]=i;
                        curr[1]=j;
                        curr[3]=-1;

                        solve(land, vis, i, j, curr);
                        ans.add(curr);
                    }
                }
                else{
                    vis[i][j]=true;
                }
            }
        }

        return ans.toArray(new int[0][]);
    }
}