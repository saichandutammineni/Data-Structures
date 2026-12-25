class Solution {

    private boolean isSame(String s, int curr, int val, int len){
        for(int i=0;i<len;i++){
            if(s.charAt(curr+i)==s.charAt(val+i)){
                continue;
            }
            else{
                return false;
            }
        }
        return true;
    }
    private int foundMatch(String s, int len){
        long MOD=1_000_000_007;
        long power=1, hash=0, base=26;

        for(int i=0;i<len-1;i++){
            power=(power*base)%MOD;
        }

        for(int i=0;i<len;i++){
            hash=((hash* base)+ s.charAt(i)-'a')%MOD;
        }

        HashMap<Long, List<Integer>> map=new HashMap<>();
        map.put(hash, new ArrayList<>(Arrays.asList(0)));
        // sliding window
        for(int i=len;i<s.length();i++){
            int currStart=i-(len);
            hash=(hash-((s.charAt(currStart)-'a') * power) %MOD + MOD) % MOD;

            hash=((hash* base)+ s.charAt(i)-'a')%MOD;

            if(map.containsKey(hash)){
                for(int val: map.get(hash)){
                    if(isSame(s, currStart+1, val, len)){
                        return val;
                    }
                }
            }
            
            map.computeIfAbsent(hash, k->new ArrayList<>()).add(currStart+1);
            
        }
        return -1;
    }
    public String longestDupSubstring(String s) {

        int n=s.length(), l=1, r=n-1;
        String ans="";
        while(l<=r){
            int mid=l+(r-l)/2;
            int index=foundMatch(s, mid);
            if(index!=-1){
                ans=s.substring(index, index+mid);
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return ans;
    }
}