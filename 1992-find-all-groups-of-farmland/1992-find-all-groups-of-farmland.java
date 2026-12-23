class Solution {
    private void solve(int[][] land, int i, int j, int[] curr){
        if(i==land.length || j==land[0].length){
            return;
        }

        if(land[i][j]==0){
            return;
        }

        land[i][j]=0;
        if(i<land.length-1 && land[i+1][j]==1){
            solve(land, i+1, j, curr);
        }
        if(j<land[0].length-1 && land[i][j+1]==1){
            solve(land, i, j+1, curr);
        }
        // if(i<land.length-1 && j<land[0].length-1 && land[i+1][j]==1 && land[i][j+1]==1 && land[i+1][j+1]==1){
        //     solve(land, vis, i+1, j+1, curr);
        // }

        curr[2]=Math.max(i, curr[2]);
        curr[3]=Math.max(j, curr[3]);
        

        return;


    }
    public int[][] findFarmland(int[][] land) {
        int m=land.length, n=land[0].length;
        List<int[]> ans=new ArrayList<>();

        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                        int[] curr=new int[4];
                        curr[0]=i;
                        curr[1]=j;
                        curr[3]=-1;

                        solve(land, i, j, curr);
                        ans.add(curr);
                }
            }
        }

        return ans.toArray(new int[0][]);
    }
}