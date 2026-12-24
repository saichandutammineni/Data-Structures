class Solution {
    public int minDifference(int[] nums) {
        int n=nums.length;
        if(n<5){
            return 0;
        }
        Arrays.sort(nums);

        int a=Integer.MAX_VALUE;

        a=Math.min(a, nums[n-2]-nums[2]);
        a=Math.min(a, nums[n-1]-nums[3]);
        a=Math.min(a, nums[n-3]-nums[1]);
        a=Math.min(a, nums[n-2]-nums[2]);
        a=Math.min(a, nums[n-4]-nums[0]);

        return a;
    }
}