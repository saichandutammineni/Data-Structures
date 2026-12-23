class Solution {
    

    private int solve(int[][] dp, int i, int j, char[][] mat){
        if(i==mat.length || j==mat[0].length || mat[i][j]=='0'){
            return 0;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int temp=0;
        if(mat[i][j]=='1'){
            temp=1+Math.min((Math.min(solve(dp, i+1, j, mat), solve(dp, i, j+1, mat))), solve(dp, i+1, j+1, mat));
        }

        return dp[i][j]=temp;
    }
    public int maximalSquare(char[][] matrix) {
        int m=matrix.length, n=matrix[0].length;
        int[][] dp=new int[m][n];
        for(int[] arr: dp){
            Arrays.fill(arr, -1);
        }
        int max=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]=='1'){
                    max=Math.max(max, solve(dp, i, j, matrix));
                }
                else{
                    dp[i][j]=0;
                }
            }
        }
        
        return max*max;
    }
}