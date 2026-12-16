class Solution {
    public int smallestRangeII(int[] nums, int k) {
        int n=nums.length;
        if(n<2){
            return 0;
        }
        Arrays.sort(nums);

        int res=nums[n-1]-nums[0];
        int max=0, min=0;

        for(int i=0;i<n-1;i++){
            max=Math.max(nums[n-1]-k, nums[i]+k);
            min=Math.min(nums[0]+k, nums[i+1]-k);
            res=Math.min(res, max-min);
        }
        return res;
    }
}