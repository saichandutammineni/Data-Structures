class Solution {
    private int solve(int[] nums, int[][][] dp, int l, int r, int player){
        if(l==r){
            return nums[l];
        }

        if(dp[l][r][player]!=-1){
            return dp[l][r][player];
        }

        int temp=0;
        if(player==1){
            temp=Math.max(nums[l]+solve(nums, dp, l+1, r, 0), nums[r]+solve(nums,dp, l, r-1, 0));
        }
        else{
            temp=Math.min(-nums[l]+solve(nums,dp, l+1, r, 1), -nums[r]+solve(nums,dp, l, r-1, 1));
        }
        return dp[l][r][player]=temp;
    }
    public boolean predictTheWinner(int[] nums) {
        int n=nums.length;
        int[][][] dp=new int[n][n][2];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solve(nums,dp, 0, n-1, 1)>=0;
    }
}