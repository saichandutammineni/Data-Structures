class Solution {
    private int find(int[][] arr,  int target){
        int l=0, r=arr.length-1, ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(target<=arr[mid][0]){
                r=mid-1;
                ans=mid;
            }
            else{
                l=mid+1;
            }
        }
        return ans==-1 ? ans : arr[ans][1];
    }
    public int[] findRightInterval(int[][] intervals) {
        int n=intervals.length;
        int[][] arr=new int[n][2];
        for(int i=0;i<n;i++){
            arr[i][0]=intervals[i][0];
            arr[i][1]=i;
        }

        Arrays.sort(arr, (a,b)->Integer.compare(a[0], b[0]));
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            
            int idx=find(arr, intervals[i][1]);
            res[i]=idx;
            
        }
        return res;
    }
}