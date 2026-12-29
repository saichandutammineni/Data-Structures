class Solution {
    // private int findLower(int[] nums, int l, int r, int target){
    //     while(l<r){
    //         int mid=l+(r-l)/2;
    //         // if(nums[mid]>=target){
    //         //     r=mid;
    //         // }
    //         // else{
    //         //     l=mid+1;
    //         // }
    //         if(nums[mid]==target){
    //             return mid;
    //         }
    //         else if(nums[mid]<target){
    //             l=mid+1;
    //         }
    //         else{
    //             r=mid;
    //         }
    //     }
    //     return l-1;
    // }

    // private boolean fitUnder(int[] nums, int mid, int k){
    //     int l=0, r=nums.length, index=0;
    //     int prev=0;
    //     while(k>1){
    //         if(l>=nums.length){
    //             return false;
    //         }
    //          System.out.println(k+" "+ mid);
    //         index=findLower(nums, l, r, mid+prev);
    //         if(index>=0 && index<nums.length){
    //             k--;
    //             l=index+1;
    //             prev=nums[index];
    //         }
    //         else{
    //             return false;
    //         }
    //     }
    //      System.out.println("outer: "+k+" "+ mid);
    //     if(nums[nums.length-1]-nums[index]>mid){
    //         return false;
    //     }

    //     return true;
    // }

    private boolean fitUnder(int[] nums, int maxSum, int k){
        int sum=0, kcount=0;
        for(int i: nums){
            // if(i>maxSum){
            //     return false;
            // }
            if(sum+i>maxSum){
                kcount++;
                sum=i;

                if(kcount>k){
                    return false;
                }
            }
            else{
                sum+=i;
            }
        }
        if(sum>0) kcount++;
        if(sum>maxSum){
            return false;
        }
        return kcount<=k;
    }

    public int splitArray(int[] nums, int k) {
        int sum=0, max=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            max=Math.max(max, nums[i]);
            // nums[i]=sum;
        }

        int l=max, r=sum;
        int ans=sum;
        while(l<=r){
            int mid=l+(r-l)/2;
            boolean tempRes=fitUnder(nums, mid, k);
            System.out.println("main: "+tempRes+" "+ mid);
            if(tempRes){
                ans=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }

        return ans;
    }
}