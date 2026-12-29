class Solution {
    long ab=0, bc=0, ac=0, abc=0;
    private long gcd(long a, long b){
        return b==0 ? a: gcd(b, a%b);
    }
    private long lcm(long a, long b){
        return a*(b/gcd(a,b));
    }
    private long find(long a, long b, long c, long n){
        long t=n/a+n/b+n/c-n/ab-n/bc-n/ac+n/abc;
        return t;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l=1, r=Math.min(2000000001, Math.min(a, Math.min(b,c))*n);
        ab=lcm(a,b);
         bc=lcm(b,c);
          ac=lcm(a,c);
           abc=lcm(a, bc);

        while(l<=r){
            long mid=l+(r-l)/2;
            long curr=find((long)a,(long)b,(long)c, mid);
            // System.out.println(a+" "+b+" "+c+" "+mid+": "+curr+" l:"+l+" r:"+r);
            // if(n==curr){ // requires smallest possible n : so this check is wrong
            //     return (int)mid;
            // }
            if(curr<n){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return (int)l;
    }
}