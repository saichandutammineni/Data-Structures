class Solution {
    static TreeSet<Long> eve=new TreeSet<>(Arrays.asList(2L,4L,6L,8L));
       static TreeSet<Long> od=new TreeSet<>(Arrays.asList(1L,3L,5L,7L,9L));
    static List<Long> even;
    static List<Long> odd;

    private static void getPals(String num, TreeSet<Long> eve, TreeSet<Long> od){
        StringBuilder sb=new StringBuilder(num);

        
        String s1=num+sb.reverse().toString();
        long n1=Long.valueOf(s1);
        if(n1%2==0) eve.add(n1);
        else od.add(n1);

        if(num.length()>1){
            sb=new StringBuilder(num);
            s1=num+sb.reverse().substring(1).toString();
            n1=Long.valueOf(s1);
            if(n1%2==0) eve.add(n1);
            else od.add(n1);
        }
    }

    private int binarySearch(List<Long> eve, long target){
        int l=0, r=eve.size();
        while(l<r){
            int mid=l+(r-l)/2;
            if(eve.get(mid)>=target){
                r=mid;
            }
            else{
                l=mid+1;
            }
        }

        return l;
    }
    
    static{
        for(int i=1;i<=99999;i++){
            // String full=i+"";
            // int len=(full.length()+1)/2;

            getPals(i+"", eve, od);
        }

        even=new ArrayList<>(eve);
        odd=new ArrayList<>(od);
    }
    public long minOperations(int[] nums) {
        // int max=nums[0];
        // for(int i:nums){
        //     max=Math.max(max, i);
        // }
        
        // List<Long> eve=new ArrayList<>(Arrays.asList(2L,4L,6L,8L));
        // List<Long> od=new ArrayList<>(Arrays.asList(1L,3L,5L,7L,9L));
        
        

        // Collections.sort(eve);
        // Collections.sort(od);
        

        long count=0;
        for(int t:nums){
            if(t<10) continue;

            int index=0;
            long temp=Long.MAX_VALUE;
            long i=(long)t;
            if(i%2==0){
                index=binarySearch(even, i);
                if(index>0){
                    temp=Math.min(Math.abs(even.get(index-1)-i)/2, temp);
                }
                if(index<even.size()){
                    temp=Math.min(Math.abs(even.get(index)-i)/2, temp);
                }
                // temp=Math.min(Math.abs(even.get(index)-i)/2, Math.abs(even.get(index-1)-i)/2);
                count+=temp;
            }
            else{
                index=binarySearch(odd, i);
                if(index>0){
                    temp=Math.min(Math.abs(odd.get(index-1)-i)/2, temp);
                }
                if(index<odd.size()){
                    temp=Math.min(Math.abs(odd.get(index)-i)/2, temp);
                }
                // temp=Math.min(Math.abs(odd.get(index)-i)/2, Math.abs(odd.get(index-1)-i)/2);
                count+=temp;
            }


        }

        return count;
    }
}