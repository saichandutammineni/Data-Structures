class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->Integer.compare(a[1], b[1]));
        List<Integer> res=new ArrayList<>();
        res.add(0);
        int count=0;
        for(int i=1;i<intervals.length;i++){
            if(intervals[res.get(res.size()-1)][1]<=intervals[i][0]){
                res.add(i);
                continue;
            }
            count++;
        }
        return count;
    }
}