class Solution {
    private void swap(int[] nums, int i, int j){
        if(i==j) return;
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    public int removeDuplicates(int[] nums) {
        int i=1, j=1;
        int cval=nums[0], count=1;
        for(i=1;i<nums.length;i++){
            if(count>=2 && cval==nums[i]){
                continue;
            }
            else{
                if(cval==nums[i]){
                    count++;
                    swap(nums, i, j);
                }
                else{
                    cval=nums[i];
                    count=1;
                    swap(nums, i, j);
                }
                j++;
            }
            // i++;
        }
        return j;
    }
}