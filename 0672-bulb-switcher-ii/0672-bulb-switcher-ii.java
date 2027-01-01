class Solution {
    private void find(HashSet<String> hs, boolean[][] dp, int n, int presses, int curr, int mask){
        if(presses==curr){
            boolean[] arr=new boolean[n+1];
            
            if((mask & 1)!=0){
                for(int i=1;i<=n;i++){
                    arr[i]=!arr[i];
                }
            }
            if((mask & 2)!=0){
                for(int i=2;i<=n;i+=2){
                    arr[i]=!arr[i];
                }
            }
            if((mask & 4)!=0){
                for(int i=1;i<=n;i+=2){
                    arr[i]=!arr[i];
                }
            }
            if((mask & 8)!=0){
                for(int i=1;i<=n;i+=3){
                    arr[i]=!arr[i];
                }
            }
            // StringBuilder sb=new StringBuilder();
            // for(int i=0;i<n;i++){
            //     sb.append(arr[i] ? 1: 0);
            // }
            hs.add(Arrays.toString(arr));
            // hs.add(sb.toString());
            return;
        }

        if(dp[curr][mask]){
            return;
        }

        for(int i=0;i<4;i++){
            find(hs,dp, n, presses, curr+1, mask^(1<<i));
        }
        dp[curr][mask]=true;
    }
    public int flipLights(int n, int presses) {
        HashSet<String> hs=new HashSet<>();
        boolean[][] dp=new boolean[presses][16];
        // for(int i=0;i<presses;i++)
        // Arrays.fill(dp[i], -1);
        find(hs, dp, n, presses, 0, 15);
        return hs.size();
    }
}