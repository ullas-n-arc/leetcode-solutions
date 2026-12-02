class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        int count=0;
        Arrays.sort(intervals,(a,b)->(a[1]-b[1]));
        int curEnd=intervals[0][1];
        for(int i=1;i<n;i++){
            if(intervals[i][0]<curEnd){
                count++;
            }else{
                curEnd=intervals[i][1];
            }
        }
        return count;
    }
}