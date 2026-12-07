class Solution {

    int max=1;

    private int dfs(int[][] matrix, int[][] dp, int i, int j){
        if(i<0 || i==matrix.length || j<0 || j==matrix[0].length){
            return 0;
        }

        if(dp[i][j]!=0) return dp[i][j];

        int[][] sides={{0,1}, {1,0}, {-1,0}, {0, -1}};
        int temp=1;
        for(int k=0;k<sides.length;k++){
            int newi=i+sides[k][0], newj=j+sides[k][1];
            if(newi<0 || newi==matrix.length || newj<0 || newj==matrix[0].length || matrix[i][j]>=matrix[newi][newj]){
                continue;
            }
            temp=Math.max(temp, 1+dfs(matrix, dp, newi, newj) );
        }

        max=Math.max(temp, max);
        return dp[i][j]=temp;
    }
    public int longestIncreasingPath(int[][] matrix) {
        int m=matrix.length, n=matrix[0].length;
        int[][] dp=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(dp[i][j]==0){
                    dfs(matrix, dp, i, j);
                }
            }
        }

        return max;
    }
}